package com.chonnam.clu.program.controllers;

import com.chonnam.clu.config.ServiceModeProperties;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.dto.UniversityDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.CommonSpec;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.program.repositories.StaffRepository;
import com.chonnam.clu.program.repositories.UniversityRepository;
import com.chonnam.clu.program.services.UniversityService;
import com.chonnam.clu.utils.JsonUtil;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;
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

import javax.persistence.criteria.Order;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/universities")
public class UniversityController {

	private final Logger LOG = LogManager.getLogger(UniversityController.class);

	@Autowired
	UniversityService universityService;

	@Autowired
	UniversityRepository universityRepository;

	@Autowired
	StaffRepository staffRepository;
	
	@Autowired
	ServiceModeProperties serviceModeProperties;
		
	// 대학 목록 조회-사용자 로그인 정보 체크
	@GetMapping()
	public <T> ResponseEntity<?> findAll(HttpServletRequest req, @RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		HttpSession session = req.getSession(false);
		
		StaffDto staffDto = null;
		Staff staff = null;	
		
		try {
			
			//dev 모드가 아닌경우 로그인 체크 
			if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {			
				staffDto = (StaffDto) session.getAttribute("LOGIN");
				if(staffDto == null) {
					return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
				}
				LOG.debug("staffDto seq : " + staffDto.getSeq() + ", id : " + staffDto.getId());
				staff= staffRepository.findById(staffDto.getId());
			} else {
				//dev 모드인 경우 admin으로 셋팅
				staff= staffRepository.findById("admin");
			}
			
			searchParam = searchParameterSet.setParams(parameters, null, University.DEFAULT_ORDER_STRING);
			t = universityService.findAll(searchParam, parameters, staff);			
			
			return new ResponseEntity<Object>(t, HttpStatus.OK);
			
		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
		//return t;
		
	}
	
	// 대학 목록 조회-사용자 로그인 정보 체크 안함
	@GetMapping("/nosession")
	public <T> ResponseEntity<?> findAllNoSession(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
			
		try {
			
			searchParam = searchParameterSet.setParams(parameters, null, University.DEFAULT_ORDER_STRING);
			t = universityService.findAll(searchParam, parameters, null);			
			
			return new ResponseEntity<Object>(t, HttpStatus.OK);
			
		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
		//return t;
		
	}
	
	// 대학 개별 조회
	@GetMapping("/{seq}")
	public UniversityDto getOneBySeq(@PathVariable Long seq) {
		return universityService.getOneBySeq(seq);
	}
	
	
	// 대학 개별 조회
	@GetMapping("/ids/{id}")
	public  UniversityDto getOneById(@PathVariable String id) {
		return universityService.getOneById(id);
	}

	@PostMapping("/codecheck")
	public Boolean checkId (@RequestBody University university) {
//		LOG.info("code duple : " + universityService.chkId(university));
		return universityService.chkId(university);
	}

	@PostMapping("/namecheck")
	public Boolean checkName (@RequestBody University university) {
//		LOG.info("name duple : " + universityService.chkName(university));
		return universityService.chkName(university);
	}

	// 대학 입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public UniversityDto insert(HttpServletRequest req, @RequestBody University university) {
		Boolean isName, isCode;

		isName = universityService.chkName(university);	//	중복이면 TRUE
		isCode = universityService.chkId(university);	//	중복이면 TRUE

		if (!isName && !isCode) {
			String clientIp = NetWorkUtils.getClientIp(req);
			university.setInsertedIp(clientIp);
			return universityService.insert(university);
		} else
			return null;
	}

	// 대학 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public UniversityDto update(HttpServletRequest req, @RequestBody University university) {
		Boolean isName, isCode;

		isName = universityService.chkName(university);	//	중복이면 TRUE
		isCode = universityService.chkId(university);	//	중복이면 TRUE

		if (!isCode && !isName) {
			String clientIp = NetWorkUtils.getClientIp(req);
			university.setUpdatedIp(clientIp);
			return universityService.update(university);
		} else
			return null;
	}
	
	// 대학 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/ids/{id}")
	public UniversityDto update(HttpServletRequest req, @PathVariable String id, @RequestBody University university) {
		Boolean isName, isCode;

		isName = universityService.chkName(university);	//	중복이면 TRUE
		isCode = universityService.chkId(university);	//	중복이면 TRUE

		if ((!isCode && !isName) || (!isCode && isName) || (isCode && !isName)) {
			String clientIp = NetWorkUtils.getClientIp(req);
			university.setUpdatedIp(clientIp);
			return universityService.update(id, university);
		} else
			return null;
	}

	// 대학 개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		universityService.delete(seqList);
	}

	@GetMapping(path="/simple",produces = "application/json")
	public <T> ResponseEntity<?> findAllSimple(HttpServletRequest req, @RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		HttpSession session = req.getSession(false);
		
		StaffDto staffDto = null;
		Staff staff = null;	
		
		try {

			//dev 모드가 아닌경우 로그인 체크 
			if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {			
				staffDto = (StaffDto) session.getAttribute("LOGIN");
				if(staffDto == null) {
					return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
				}
				LOG.debug("staffDto seq : " + staffDto.getSeq() + ", id : " + staffDto.getId());
				staff= staffRepository.findById(staffDto.getId());
			} else {
				//dev 모드인 경우 admin으로 셋팅
				staff= staffRepository.findById("admin");
			}
			
			searchParam = searchParameterSet.setParams(parameters, null);
			t = universityService.findAll(searchParam, parameters, staff);

			int paging = 0;
			if (searchParam != null && searchParam.getLimit() != null && !"".equals(searchParam.getLimit())) {
				paging = 1;
			}

			String filter = null;
			if (searchParam != null && searchParam.getFilter() != null && !"".equals(searchParam.getFilter())) {
				filter = searchParam.getFilter();
			}
			String filterJsonString = JsonUtil.getFilterJsonString(t,filter==null ? University.DEFAULT_FILTER : filter, paging);

			return new ResponseEntity<Object>(filterJsonString, HttpStatus.OK);

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/search")
	public Map<String, Object> searchUniversity(@RequestParam Map<String, String> params,Pageable pageable) {
		//pageable = PageRequest.of(pageable.getPageSize(),pageable.getPageNumber()-1);
		LOG.info("pageNum : " + pageable.getPageNumber());
		Integer pageNum;
		pageNum = pageable.getPageNumber();
		if (pageNum > 0)
			pageNum--;
		pageable = PageRequest.of(pageNum, pageable.getPageSize(), Sort.by("name").ascending());
		Specification<University> noticeSpecification = CommonSpec.findUniversityByFilter(params);
		return universityService.findByIdOrNameOrUseClass(noticeSpecification,pageable);
	}

	/**
	* @text
	* @author cjy
	* @since 2020-07-08 오후 3:11
	* @comments 가입용 대학 임시작성
	*
	**/
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/all")
	public List<University> findAllUniversity(){
		return universityService.findAllUniversity();
	}

}
