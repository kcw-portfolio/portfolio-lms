package com.chonnam.clu.program.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import com.chonnam.clu.config.ServiceModeProperties;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.AuthLevelDto;
import com.chonnam.clu.program.models.AuthLevel;
import com.chonnam.clu.program.models.CommonSpec;
import com.chonnam.clu.program.services.AuthLevelService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.dto.SystemDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.System;
import com.chonnam.clu.program.repositories.SystemRepository;
import com.chonnam.clu.program.services.StaffService;
import com.chonnam.clu.program.services.SystemService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

@RestController
@RequestMapping("/api/staffs")
public class StaffController {

	private final Logger LOG = LogManager.getLogger(StaffController.class);

	@Autowired
	StaffService staffService;

	@Autowired
	ServiceModeProperties serviceModeProperties;

	@Autowired
	AuthLevelService authLevelService;
	

	@Autowired
	SystemRepository systemRepository;


	// 직원 목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null,  Staff.DEFAULT_ORDER_STRING);
			t = staffService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}

	@GetMapping("/spec")
	public Map<String,Object> findStaffByFilter(Pageable pageable,@RequestParam Map<String,String> filter){

		Integer pageNum;
		pageNum = pageable.getPageNumber();

		if(pageNum > 0)
			pageNum--;

		pageable = PageRequest.of(pageNum, pageable.getPageSize(), Sort.by("seq").descending());
		Specification<Staff> staffSpec = CommonSpec.getStaffSpecByFilter(filter);
		return staffService.findStaffByFilter(staffSpec,pageable);

	}


	// 직원 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	public StaffDto getOneBySeq(@PathVariable Long seq) {
		return staffService.getOneBySeq(seq);
	}
	

	// 직원 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/ids/{id}")
	public StaffDto getOneById(@PathVariable String id) {
		return staffService.getOneById(id);
	}

	// 직원 입력
	@PostMapping()
	public StaffDto insert(HttpServletRequest req,@RequestBody Staff staff) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		staff.setInsertedIp(clientIp);

		AuthLevel notAuthLevel = authLevelService.findById(201L);
		staff.setLevel(notAuthLevel);
		return staffService.insert(staff);
	}	
	
	// 학생 이메일 등록 여부 체크
	@PostMapping("/emails/exists")
	public Boolean existsIfEmail(@RequestBody Map<String, String> param) {
		
		String email = (String) param.get("email");
	    return staffService.existsIfEmail(email);
	    
	}

	// 직원 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public StaffDto update(HttpServletRequest req,@RequestBody Staff staff) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		staff.setUpdatedIp(clientIp);
		return staffService.update(staff);
	}

	// 직원 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/ids{id}")
	public StaffDto update(HttpServletRequest req,@PathVariable String id, @RequestBody Staff staff) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		staff.setUpdatedIp(clientIp);
		return staffService.update(id, staff);
	}


	// 직원 개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable("seqs") String seqs) {

		LOG.info("seqs: "+seqs);
		List<Long> seqList = new ArrayList<Long>();
		if(seqs.contains(",")) {
			String[] arr = seqs.split(",");
			for (String s : arr) {
				seqList.add(Long.parseLong(s));
			}
		}else{
			seqList.add(Long.parseLong(seqs));
		}
		staffService.delete(seqList);
	}


	//직원 아이디 중복 확인
	@PostMapping("/id/exists")
	public boolean existsById(@RequestBody Map<String,String> param){

		String id="";
			if(nonNull(param.get("id"))){
				id = param.get("id");
			}

		return staffService.existsById(id);
	}

	//인증번호 체크 -1 : 인증실패, 1 : 관리자 인증 성공, 2 : 총괄관리자 인증 성공 
	@PostMapping("/keys/check")
	public Integer checkByKey(@RequestBody Map<String,String> param){

		Integer rtnCheckKey = -1;
		String key="";
		String staffKey ="";
		String staffSuperKey ="";
		if(nonNull(param.get("key"))){
			key = param.get("key");
		} else {
			return -1;
		}
		System system =  systemRepository.getOne(1L);
		staffKey = system.getKey();
		staffSuperKey = system.getSuperKey();
		List<String> keys =  new ArrayList<String>();
		keys.add(staffKey);
		keys.add(staffSuperKey);
		if(system != null) {
			rtnCheckKey = keys.indexOf(key)+1;		//+1 증가하여 반환			
		}		
		return rtnCheckKey;		
	}

	/**
	* @text
	* @author cjy
	* @since 2020-06-30 오후 7:17
	* @comments 관리자->관리자 목록-->관리자 인증 처리
	*
	**/
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/certification")
	public ResponseEntity<?> updateCertification(HttpServletRequest req, @RequestBody List<Long> seqList) {
		HttpSession session = req.getSession(false);

		StaffDto staffDto = null;
		Staff staff = null;


		staffDto = (StaffDto) session.getAttribute("LOGIN");
		if (staffDto == null) {
			return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
		}
		LOG.debug("staffDto seq : " + staffDto.getSeq() + ", id : " + staffDto.getId());

		if (staffDto.getLevel().getId() < 990) {
			return new ResponseEntity<>("Permission Error", HttpStatus.BAD_REQUEST);
		}
		List<Staff> staffList = staffService.getStaffListBySeq(seqList);
		staffService.changeStatus(staffList);
		staffService.saveList(staffList);
		return new ResponseEntity<>("change Success",HttpStatus.OK);
	};


	/**
	* @text
	* @author cjy
	* @since 2020-06-30 오후 7:19
	* @comments 최고 관리자 혹은 시스템 관리자 등급 이상 메소드
	*
	**/
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/level/check")
	public ResponseEntity<?> compareLevel(HttpSession session){

		if(isNull(session.getAttribute("LOGIN"))){
			return new ResponseEntity<>("please login",HttpStatus.BAD_REQUEST);
		}

		StaffDto staffDto =(StaffDto) session.getAttribute("LOGIN");

		if(staffDto.getLevel().getId()>=900){
			return new ResponseEntity<>(true,HttpStatus.OK);
		}
		return new ResponseEntity<>(false,HttpStatus.OK);
	}

	/**
	* @text
	* @author cjy
	* @since 2020-07-07 오전 9:05
	* @comments 관리자 이메일 중복 여부
	*
	**/
	@PostMapping("/email/exists")
	public ResponseEntity<?> exsistsEmail(@RequestBody Map<String,String> params){

		String email =" ";
		if(nonNull(params.get("email"))){
			email = params.get("email");
		}

		if(email.equals("")){
			return new ResponseEntity<>("No param",HttpStatus.OK);
		}

		LOG.info("email: "+email);
		return new ResponseEntity<>(staffService.exsistsEmail(email),HttpStatus.OK);

	}

	/**
	* @text
	* @author cjy
	* @since 2020-07-15 오후 4:34
	* @comments 권한 정보 업데이트
	*
	**/
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/levels")
	public StaffDto updateLevel(HttpServletRequest req,@RequestBody Staff staff){

		String clientIp=  NetWorkUtils.getClientIp(req);
		staff.setUpdatedIp(clientIp);
		return staffService.updateLevel(staff);

	}



}
