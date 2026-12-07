
package com.chonnam.clu.program.services.Impl;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.repositories.StaffRepository;
import com.chonnam.clu.program.services.StaffService;
import com.chonnam.clu.sms.service.SMSSerivce;
import com.chonnam.clu.utils.BCryptHelper;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class StaffServiceImpl implements StaffService {
	
	private final Logger LOG = LogManager.getLogger(StaffServiceImpl.class);

	@Autowired
	private StaffRepository staffRepository;

	@Autowired
	private SMSSerivce smsSerivce;

	private BCryptHelper bCryptHelper = new BCryptHelper();

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = staffRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public StaffDto getOneById(String id) {
		Staff staff =  staffRepository.findById(id);
		StaffDto dto = new StaffDto(staff.getSeq(), staff.getId(), staff.getPassword(), staff.getName(),
				staff.getNameEn(), staff.getEmployeeNo(), staff.getPhone(), staff.getEmail(),
				staff.getLevel(), staff.getNote(),
				staff.getUseClass(), staff.getInserted(), staff.getInsertedId(), staff.getInsertedIp(),
				staff.getUpdated(), staff.getUpdatedId(), staff.getUpdatedIp(),staff.getImageSign(),
				staff.getDepartment(),staff.getPositionName(),staff.getPositionCode(),staff.getInsertedPosition(),staff.getUniversity(),staff.getCourse());
		return dto;
	}
	

	@Override
	public StaffDto getOneBySeq(Long seq) {
		Staff staff =  staffRepository.getOne(seq);
		StaffDto dto = null;
		
		if(staff!=null) {
			dto = new StaffDto(staff.getSeq(), staff.getId(), staff.getPassword(), staff.getName(),
					staff.getNameEn(), staff.getEmployeeNo(), staff.getPhone(), staff.getEmail(),
					staff.getLevel(), staff.getNote(),
					staff.getUseClass(), staff.getInserted(), staff.getInsertedId(), staff.getInsertedIp(),
					staff.getUpdated(), staff.getUpdatedId(), staff.getUpdatedIp(),staff.getImageSign(),
					staff.getDepartment(),staff.getPositionName(),staff.getPositionCode(),staff.getInsertedPosition(),staff.getUniversity(),staff.getCourse());
		}
		
		return dto;
	}

	
	@Override
	public Boolean checkLogin(String id, String password) {
		boolean pass = false;
		Staff staff = staffRepository.findById(id);
		if (staff != null) {
			pass = bCryptHelper.isMatch(password, staff.getPassword());			
		} else {
		}
		return pass;

	}
	@Override
	public Boolean existsIfEmail(String email) {
		 Boolean value = staffRepository.existsByEmail(email);
		 LOG.info("existsByEmail: "+value);
		 return value;
	}
	
	@Override
	public StaffDto insert(Staff staff) {
		staff.setUseClass(1);
		staff.setInserted(new Date());


		bCryptHelper.SetStaffPW(staff);


		staff = staffRepository.save(staff);
		staffRepository.refresh(staff);
		
		//등록자 업데이트 처리 작업-----------------------------------
		Staff resultStaff = staffRepository.findById(staff.getId());
		staff.setInsertedId(resultStaff.getSeq());
		staff = staffRepository.save(staff);
		staffRepository.refresh(staff);
		//---------------------------------------------------
				
		StaffDto dto = new StaffDto(staff.getSeq(), staff.getId(), staff.getPassword(), staff.getName(),
				staff.getNameEn(), staff.getEmployeeNo(), staff.getPhone(), staff.getEmail(),
				staff.getLevel(), staff.getNote(),
				staff.getUseClass(), staff.getInserted(), staff.getInsertedId(), staff.getInsertedIp(),
				staff.getUpdated(), staff.getUpdatedId(), staff.getUpdatedIp(),staff.getImageSign(),
				staff.getDepartment(),staff.getPositionName(),staff.getPositionCode(),staff.getInsertedPosition(),staff.getUniversity(),staff.getCourse());
		return dto;
	}

	
	@Override
	public StaffDto update(Staff staff) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start

		Staff existing = staffRepository.getOne(staff.getSeq());
		existing.setUpdated(new Date());
		if(staff.getPassword()!=null) bCryptHelper.SetStaffPW(existing);
		updateUtil.copyNonNullProperties(staff, existing);

//			if (nonNull(staff.getUniversity())) {
//				existing.setDepartment(null);
//				LOG.info("department set null");
//			} else {
//				existing.setUniversity(null);
//				LOG.info("university set null");
//			}

			if(isNull(staff.getDepartment())){
					existing.setDepartment(null);
			}


			if(nonNull(staff.getPositionCode())){
				if(staff.getPositionCode().equals("22")){
					existing.setInsertedPosition(staff.getInsertedPosition());
				}else{
					existing.setInsertedPosition(null);
				}
			}

		// dynamic update end
		staff =  staffRepository.save(existing);
		staffRepository.refresh(staff);
		StaffDto dto = new StaffDto(staff.getSeq(), staff.getId(), staff.getPassword(), staff.getName(),
				staff.getNameEn(), staff.getEmployeeNo(), staff.getPhone(), staff.getEmail(),
				staff.getLevel(), staff.getNote(),
				staff.getUseClass(), staff.getInserted(), staff.getInsertedId(), staff.getInsertedIp(),
				staff.getUpdated(), staff.getUpdatedId(), staff.getUpdatedIp(),staff.getImageSign(),
				staff.getDepartment(),staff.getPositionName(),staff.getPositionCode(),staff.getInsertedPosition(),staff.getUniversity(),staff.getCourse());
		return dto;
	}
	
	@Override
	public StaffDto update(String id, Staff staff) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		Staff existing = staffRepository.findById(id);
		existing.setUpdated(new Date());
		if(staff.getPassword()!=null) bCryptHelper.SetStaffPW(existing);
		updateUtil.copyNonNullProperties(staff, existing);
		// dynamic update end
		staff =  staffRepository.save(existing);
		staffRepository.refresh(staff);
		StaffDto dto = new StaffDto(staff.getSeq(), staff.getId(), staff.getPassword(), staff.getName(),
				staff.getNameEn(), staff.getEmployeeNo(), staff.getPhone(), staff.getEmail(),
				staff.getLevel(), staff.getNote(),
				staff.getUseClass(), staff.getInserted(), staff.getInsertedId(), staff.getInsertedIp(),
				staff.getUpdated(), staff.getUpdatedId(), staff.getUpdatedIp(),staff.getImageSign(),
				staff.getDepartment(),staff.getPositionName(),staff.getPositionCode(),staff.getInsertedPosition(),staff.getUniversity(),staff.getCourse());
		return dto;
	}

	@Override
	public void delete(List<Long> seqList) {
		staffRepository.delete(seqList);
	}


	@Override
	public boolean existsById(String id) {
		return staffRepository.existsById(id);
	}

	@Override
	public List<Staff> getStaffListBySeq(List<Long> seqList) {
		return staffRepository.findAllById(seqList);
	}

	@Override
	public void changeStatus(List<Staff> staffList) {

	}

	@Override
	public List<Staff> saveList(List<Staff> staffList) {
		return staffRepository.saveAll(staffList);
	}

	@Override
	public Staff findByIdAndPasswordAndPhone(Map<String, String> userInfo) {
		String id = userInfo.get("id");
		String password = userInfo.get("password");
		String phone = userInfo.get("phone");

		Staff staff =  staffRepository.findByIdAndPasswordAndPhone(id,password,phone);

		return staff;
	}

	@Override
	public Map<String,Object> findStaffByFilter(Specification<Staff> specification, Pageable pageable) {
		Map<String,Object> response = new HashMap<>();

		Page<Staff> staffList = staffRepository.findAll(specification,pageable);
		List<StaffDto> dtoList = new ArrayList<>();
		StaffDto staffDto;
		for(Staff staff:staffList){
			staffDto = new StaffDto(staff.getSeq(), staff.getId(), staff.getPassword(), staff.getName(),
					staff.getNameEn(), staff.getEmployeeNo(), staff.getPhone(), staff.getEmail(),
					staff.getLevel(), staff.getNote(),
					staff.getUseClass(), staff.getInserted(), staff.getInsertedId(), staff.getInsertedIp(),
					staff.getUpdated(), staff.getUpdatedId(), staff.getUpdatedIp(),staff.getImageSign(),
					staff.getDepartment(),staff.getPositionName(),staff.getPositionCode(),staff.getInsertedPosition(),staff.getUniversity(),staff.getCourse());
			 dtoList.add(staffDto);
		}
		response.put("total",staffList.getTotalElements());
		response.put("data",dtoList);
		return response;
	}

	/**
	* @text
	* @author cjy
	* @since 2020-07-07 오전 9:08
	* @comments 동일 이메일 존재 = true 없을 시 = false
	*
	**/
	@Override
	public boolean exsistsEmail(String email) {
		return staffRepository.existsByEmail(email);
	}


	@Override
	public StaffDto updateLevel(Staff staff) {

		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start

		Staff existing = staffRepository.getOne(staff.getSeq());
		existing.setUpdated(new Date());
		if(staff.getPassword()!=null) bCryptHelper.SetStaffPW(existing);
		updateUtil.copyNonNullProperties(staff, existing);

		// dynamic update end
		staff =  staffRepository.save(existing);
		staffRepository.refresh(staff);
		StaffDto dto = new StaffDto(staff.getSeq(), staff.getId(), staff.getPassword(), staff.getName(),
				staff.getNameEn(), staff.getEmployeeNo(), staff.getPhone(), staff.getEmail(),
				staff.getLevel(), staff.getNote(),
				staff.getUseClass(), staff.getInserted(), staff.getInsertedId(), staff.getInsertedIp(),
				staff.getUpdated(), staff.getUpdatedId(), staff.getUpdatedIp(),staff.getImageSign(),
				staff.getDepartment(),staff.getPositionName(),staff.getPositionCode(),staff.getInsertedPosition(),staff.getUniversity(),staff.getCourse());
		return dto;


	}

	@Override
	public boolean checkUseClass(String id) {
		boolean result = false;
		Staff staff = staffRepository.findById(id);
		if(staff != null && staff.getId().equals("supervisor")) {
			return true;
		}
		if(staff != null && staff.getUseClass() == 1) {
			result = true;
		} else if(staff != null && staff.getUseClass() == 0) {
			result = false;
		} 
		return result;
	}
}
