package com.chonnam.clu.program.controllers;

import com.chonnam.clu.config.ServiceModeProperties;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.CourseDto;
import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.CommonSpec;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.program.repositories.CourseRepository;
import com.chonnam.clu.program.repositories.StaffRepository;
import com.chonnam.clu.program.services.CourseService;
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

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static java.util.Objects.nonNull;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

	private final Logger LOG = LogManager.getLogger(CourseController.class);

	@Autowired
	CourseService courseService;

	@Autowired
	CourseRepository courseRepository;
	
	@Autowired
	StaffRepository staffRepository;
	
	@Autowired
	ServiceModeProperties serviceModeProperties;
	
	// 트랙 목록 조회-사용자 로그인 정보 체크
	@GetMapping()
	public <T> ResponseEntity<?> findAll(HttpServletRequest req,@RequestParam Map<String, String> parameters, Pageable pageable) {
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
			
			searchParam = searchParameterSet.setParams(parameters, null, Course.DEFAULT_ORDER_STRING);
			t = courseService.findAll(searchParam, parameters, staff);

			return new ResponseEntity<Object>(t, HttpStatus.OK);
		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
		//return t;
	}
	
	// 트랙 목록 조회-사용자 로그인 정보 체크 안함
	@GetMapping("/nosession")
	public <T> ResponseEntity<?> findAllNoSession(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;				
		try {
			
			searchParam = searchParameterSet.setParams(parameters, null,Course.DEFAULT_ORDER_STRING);
			t = courseService.findAll(searchParam, parameters, null);

			return new ResponseEntity<Object>(t, HttpStatus.OK);
		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
		//return t;
	}
	
	// 트랙 목록 조회-사용자 로그인 정보 체크
	@GetMapping("/student")
	public <T> ResponseEntity<?> findAllForStudent(HttpServletRequest req,@RequestParam Map<String, String> parameters, Pageable pageable) {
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
			parameters.put("student", "1");		//학생시스템용 사용 여부
			searchParam = searchParameterSet.setParams(parameters, null, Course.DEFAULT_ORDER_STRING);
			t = courseService.findAll(searchParam, parameters, staff);

			return new ResponseEntity<Object>(t, HttpStatus.OK);
		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
		//return t;
	}
	
	// 트랙 목록 조회-사용자 로그인 정보 체크 안함
	@GetMapping("/student/nosession")
	public <T> ResponseEntity<?> findAllNoSessionForStudent(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;				
		try {
			
			parameters.put("student", "1");		//학생시스템용 사용 여부
			searchParam = searchParameterSet.setParams(parameters, null,Course.DEFAULT_ORDER_STRING);
			t = courseService.findAll(searchParam, parameters, null);

			return new ResponseEntity<Object>(t, HttpStatus.OK);
		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
		//return t;
	}
	
	// 과정 개별 조회
	@GetMapping("/{seq}")
	public CourseDto getOneBySeq(@PathVariable Long seq) {
		return courseService.getOneBySeq(seq);
	}
	
	//학부/학과별 전공 조회
	@GetMapping("/departments/{departmentSeq}")
	public  CourseDto getListByUniversity(@PathVariable Long departmentSeq) {
		return courseService.getListByDepartment(departmentSeq);
	}
	
	
	// 과정 개별 조회
	@GetMapping("/ids/{id}")
	public CourseDto getOneById(@PathVariable String id) {
		return courseService.getOneById(id);
	}

	@PostMapping("/codecheck")
	public Boolean chkId (@RequestBody Course course) {
		LOG.info("code duple : " + courseService.chkId(course));
		return courseService.chkId(course);	//	0(false) 이면 중복
	}

	@PostMapping("/namecheck")
	public Boolean chkName (@RequestBody Course course) {
		LOG.info("name duple : " + courseService.chkName(course));
		return courseService.chkName(course);	//	0(false) 이면 중복
	}

	// 과정 입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public CourseDto insert(HttpServletRequest req, @RequestBody Course course) {
		Boolean isName, isCode;

		isName = courseService.chkName(course);	//	중복이면 TRUE
		isCode = courseService.chkId(course);	//	중복이면 TRUE

		if (!isName && !isCode) {
			String clientIp = NetWorkUtils.getClientIp(req);
			course.setInsertedIp(clientIp);
			return courseService.insert(course);
		} else
			return null;
	}


	// 과정 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public CourseDto update(HttpServletRequest req, @RequestBody Course course) {
		Boolean isName, isCode;

		isName = courseService.chkName(course);	//	중복이면 TRUE
		isCode = courseService.chkId(course);	//	중복이면 TRUE

		if (!isName && !isCode) {
			String clientIp = NetWorkUtils.getClientIp(req);
			course.setUpdatedIp(clientIp);
			return courseService.update(course);
		} else
			return null;
	}
	
	// 과정 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/ids/{id}")
	public  CourseDto update(HttpServletRequest req, @PathVariable String id, @RequestBody Course course) {
		Boolean isName, isCode;

		isName = courseService.chkName(course);	//	중복이면 TRUE
		isCode = courseService.chkId(course);	//	중복이면 TRUE

		if (!isName && !isCode) {
			String clientIp = NetWorkUtils.getClientIp(req);
			course.setUpdatedIp(clientIp);
			return courseService.update(id, course);
		} else
			return null;
	}

	// 과정 개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		courseService.delete(seqList);
	}

	@GetMapping("/search")
	public Map<String, Object> searchCourse (@RequestParam  Map<String, String> params, Pageable pageable) {
		Integer pageNum;
		pageNum = pageable.getPageNumber();
		LOG.info("pageNum : " + pageNum);
		if(pageNum > 0)
			pageNum--;

		if (nonNull(params.get("name")))
			LOG.info("name : " + params.get("name"));

		if (nonNull(params.get("id")))
			LOG.info("id : " + params.get("id"));

		if (nonNull(params.get("useClass")))
			LOG.info("useclass : " + params.get("useClass"));

		pageable = PageRequest.of(pageNum, pageable.getPageSize(), Sort.by("seq").ascending());
		Specification<Course> courseSpecification = CommonSpec.findCourseByFilter(params);

		return courseService.findByIdOrNameOrUseClass(courseSpecification, pageable);
	}
}
