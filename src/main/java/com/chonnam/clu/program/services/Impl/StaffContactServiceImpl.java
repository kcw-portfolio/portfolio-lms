package com.chonnam.clu.program.services.Impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.StaffContactDto;
import com.chonnam.clu.program.models.StaffContact;
import com.chonnam.clu.program.repositories.StaffContactRepository;
import com.chonnam.clu.program.services.StaffContactService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;

@Service
public class StaffContactServiceImpl implements StaffContactService {

	private final Logger LOG = LogManager.getLogger(StudentServiceImpl.class);

	@Autowired
	private StaffContactRepository staffContactRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		// TODO Auto-generated method stub
		T t = staffContactRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public StaffContactDto getOneBySeq(Long seq) {
		StaffContact staffContact = staffContactRepository.getOne(seq);
		StaffContactDto dto = null;

		dto = new StaffContactDto(staffContact.getSeq(), staffContact.getId(), staffContact.getName(), staffContact.getNameEn(), staffContact.getPhone(), staffContact.getMobile(), staffContact.getEmail(), staffContact.getAffiliationId(), staffContact.getAffiliationName(), staffContact.getJobTitleId(), staffContact.getJobTitleName(), staffContact.getDepartmentName(), staffContact.getUniversity(), staffContact.getDepartment(), staffContact.getNote(), staffContact.getUseClass(),
				staffContact.getInserted(), staffContact.getInsertedId(), staffContact.getInsertedIp(), staffContact.getUpdated(), staffContact.getUpdatedId(), staffContact.getUpdatedIp());

		// TODO Auto-generated method stub
		return dto;
	}

	@Override
	public StaffContactDto getOneById(String id) {
		StaffContact staffContact = staffContactRepository.findById(id);
		StaffContactDto dto = null;

		dto = new StaffContactDto(staffContact.getSeq(), staffContact.getId(), staffContact.getName(), staffContact.getNameEn(), staffContact.getPhone(), staffContact.getMobile(), staffContact.getEmail(), staffContact.getAffiliationId(), staffContact.getAffiliationName(), staffContact.getJobTitleId(), staffContact.getJobTitleName(), staffContact.getDepartmentName(), staffContact.getUniversity(), staffContact.getDepartment(), staffContact.getNote(), staffContact.getUseClass(),
				staffContact.getInserted(), staffContact.getInsertedId(), staffContact.getInsertedIp(), staffContact.getUpdated(), staffContact.getUpdatedId(), staffContact.getUpdatedIp());
		// TODO Auto-generated method stub
		return dto;
	}

	@Override
	public StaffContactDto insert(StaffContact staffContact) {
		staffContact = staffContactRepository.save(staffContact);
		staffContactRepository.refresh(staffContact);

		StaffContactDto dto = new StaffContactDto(staffContact.getSeq(), staffContact.getId(), staffContact.getName(), staffContact.getNameEn(), staffContact.getPhone(), staffContact.getMobile(), staffContact.getEmail(), staffContact.getAffiliationId(), staffContact.getAffiliationName(), staffContact.getJobTitleId(), staffContact.getJobTitleName(), staffContact.getDepartmentName(), staffContact.getUniversity(), staffContact.getDepartment(), staffContact.getNote(), staffContact.getUseClass(),
				staffContact.getInserted(), staffContact.getInsertedId(), staffContact.getInsertedIp(), staffContact.getUpdated(), staffContact.getUpdatedId(), staffContact.getUpdatedIp());
		// TODO Auto-generated method stub
		return dto;
	}

//	@Override
//	public StaffContactDto checkStaffContactInfo(String name, String phone, String email) {
//
//		StaffContact staffContact = staffContactRepository.checkStaffContactInfo(name, phone, email);
//		StaffContactDto dto = null;
//
//		dto = new StaffContactDto(staffContact.getSeq(), staffContact.getId(), staffContact.getName(), staffContact.getNameEn(), staffContact.getPhone(), staffContact.getMobile(), staffContact.getEmail(), staffContact.getAffiliationId(), staffContact.getAffiliationName(), staffContact.getJobTitleId(), staffContact.getJobTitleName(), staffContact.getDepartmentName(), staffContact.getUniversity(), staffContact.getDepartment(), staffContact.getNote(), staffContact.getUseClass(),
//				staffContact.getInserted(), staffContact.getInsertedId(), staffContact.getInsertedIp(), staffContact.getUpdated(), staffContact.getUpdatedId(), staffContact.getUpdatedIp());
//
//		// TODO Auto-generated method stub
//		return dto;
//	}

	@Override
	public Boolean existsIfId(String id) {
		Boolean value = staffContactRepository.existIfId(id);

		// TODO Auto-generated method stub
		return value;
	}

	@Override
	public StaffContactDto update(StaffContact staffContact) {
		UpdateUtil updateUtil = new UpdateUtil();

		StaffContact existing = staffContactRepository.findBySeq(staffContact.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(staffContact, existing);
		staffContact = staffContactRepository.save(existing);
		staffContactRepository.refresh(staffContact);

		StaffContactDto dto = new StaffContactDto(staffContact.getSeq(), staffContact.getId(), staffContact.getName(), staffContact.getNameEn(), staffContact.getPhone(), staffContact.getMobile(), staffContact.getEmail(), staffContact.getAffiliationId(), staffContact.getAffiliationName(), staffContact.getJobTitleId(), staffContact.getJobTitleName(), staffContact.getDepartmentName(), staffContact.getUniversity(), staffContact.getDepartment(), staffContact.getNote(), staffContact.getUseClass(),
				staffContact.getInserted(), staffContact.getInsertedId(), staffContact.getInsertedIp(), staffContact.getUpdated(), staffContact.getUpdatedId(), staffContact.getUpdatedIp());

		// TODO Auto-generated method stub
		return dto;
	}

	@Override
	public StaffContactDto update(Long seq, StaffContact staffContact) {
		UpdateUtil updateUtil = new UpdateUtil();

		StaffContact existing = staffContactRepository.findBySeq(seq);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(staffContact, existing);
		staffContact = staffContactRepository.save(existing);
		staffContactRepository.refresh(staffContact);

		StaffContactDto dto = new StaffContactDto(staffContact.getSeq(), staffContact.getId(), staffContact.getName(), staffContact.getNameEn(), staffContact.getPhone(), staffContact.getMobile(), staffContact.getEmail(), staffContact.getAffiliationId(), staffContact.getAffiliationName(), staffContact.getJobTitleId(), staffContact.getJobTitleName(), staffContact.getDepartmentName(), staffContact.getUniversity(), staffContact.getDepartment(), staffContact.getNote(), staffContact.getUseClass(),
				staffContact.getInserted(), staffContact.getInsertedId(), staffContact.getInsertedIp(), staffContact.getUpdated(), staffContact.getUpdatedId(), staffContact.getUpdatedIp());

		// TODO Auto-generated method stub
		return dto;
	}

	@Override
	public void delete(List<Long> seqList) {
		staffContactRepository.delete(seqList);
		// TODO Auto-generated method stub

	}

}
