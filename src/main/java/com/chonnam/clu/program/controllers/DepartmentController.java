package com.chonnam.clu.program.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import com.chonnam.clu.program.models.CommonSpec;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Notice;
import com.chonnam.clu.program.repositories.DepartmentRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.DepartmentDto;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.services.DepartmentService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

	private final Logger LOG = LogManager.getLogger(DepartmentController.class);

	@Autowired
	DepartmentService departmentService;

	@Autowired
	DepartmentRepository departmentRepository;

	// 학부/학과 목록 조회
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, Department.DEFAULT_ORDER_STRING);
			t = departmentService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}

		return t;
	}
	
	//대학Seq 별 학부/학과 조회
	@GetMapping("/universities/{universitySeq}")
	public  List<DepartmentDto> getListByUniversitySeq(@PathVariable Long universitySeq) {
		return departmentService.getListByUniversitySeq(universitySeq);
	}	
	
	//대학Id 별 학부/학과 조회
	@GetMapping("/universities/ids/{universityId}")
	public  List<DepartmentDto> getListByUniversityId(@PathVariable String universityId) {
		return departmentService.getListByUniversityId(universityId);
	}

	//대학Seq별 학부/학과 구분별  학부/학과 조회
	@GetMapping("/universities/{universitySeq}/kinds/{kind}")
	public  List<DepartmentDto> getListByUniversitySeqKind(@PathVariable Long universitySeq, @PathVariable int kind) {
		return departmentService.getListByUniversitySeqAndKind(universitySeq, kind);
	}
	
	//대학Seq별 학부/학과 구분별  학부/학과 조회
	@GetMapping("/universities/ids/{universityId}/kinds/{kind}")
	public  List<DepartmentDto> getListByUniversityIdKind(@PathVariable String universityId, @PathVariable int kind) {
		return departmentService.getListByUniversityIdAndKind(universityId, kind);
	}
	
	//트랙Seq별 학부/학과 조회
	@GetMapping("/courses/{courseSeq}")
	public  List<DepartmentDto> getListByCourseSeq(@PathVariable Long courseSeq) {
		return departmentService.getListByCourseSeq(courseSeq);
	}
	
	//트랙Id별 학부/학과 조회
	@GetMapping("/courses/ids/{courseId}")
	public  List<DepartmentDto> getListByCourseId(@PathVariable String courseId) {
		return departmentService.getListByCourseId(courseId);
	}
		
	
	//대학Seq 별 학부/학과 조회
	@GetMapping("/universities/{universitySeq}/courses/{courseSeq}")
	public  List<DepartmentDto> getListByUniversitySeqAndCourseSeq(@PathVariable Long universitySeq, @PathVariable Long courseSeq) {
		return departmentService.getListByUniversitySeqAndCourseSeq(universitySeq, courseSeq);
	}
		
	//대학Seq 별 학부/학과 조회
	@GetMapping("/universities/ids/{universityId}/courses/ids/{courseId}")
	public  List<DepartmentDto> getListByUniversityIdAndCourseId(@PathVariable String universityId, @PathVariable String courseId) {
		return departmentService.getListByUniversityIdAndCourseId(universityId,courseId);
	}
		
	// 학부/학과 개별 조회
	@GetMapping("/{seq}")
	public  DepartmentDto getOneBySeq(@PathVariable Long seq) {
		return departmentService.getOneBySeq(seq);
	}
	
	
	// 학부/학과 개별 조회
	@GetMapping("/ids/{id}")
	public DepartmentDto getOneById(@PathVariable String id) {
		return departmentService.getOneById(id);
	}

	@PostMapping("/namecheck")
	public Boolean chkName (@RequestBody Department department) {
		LOG.info("name duple : " + departmentService.chkName(department));
		return departmentService.chkName(department);	//	0(false) 이면 중복
	}

	// 학부/학과 입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public DepartmentDto insert(HttpServletRequest req, @RequestBody Department department) {
		Boolean isName;

		isName = departmentService.chkName(department);	//	중복이면 TRUE

		if (!isName) {
			String clientIp = NetWorkUtils.getClientIp(req);
			department.setInsertedIp(clientIp);
			return departmentService.insert(department);
		} else
			return null;
	}

	// 학부/학과 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public DepartmentDto update(HttpServletRequest req, @RequestBody Department department) {
		Boolean isName;

		isName = departmentService.chkName(department);	//	중복이면 TRUE

		if (!isName) {
			String clientIp = NetWorkUtils.getClientIp(req);
			department.setUpdatedIp(clientIp);
			return departmentService.update(department);
		} else
			return null;
	}
	
	// 학부/학과 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/ids/{id}")
	public DepartmentDto update(HttpServletRequest req, @PathVariable String id, @RequestBody Department department) {
		Boolean isName;

		isName = departmentService.chkName(department);	//	중복이면 TRUE

		if (!isName) {
			String clientIp = NetWorkUtils.getClientIp(req);
			department.setUpdatedIp(clientIp);
			return departmentService.update(id, department);
		} else
			return null;
	}

	// 학부/학과 개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		departmentService.delete(seqList);
	}

	@GetMapping("/search")
	public Map<String, Object> searchDepartment(@RequestParam Map<String, String> params, Pageable pageable) {
		LOG.info("pageNum : " + pageable.getPageNumber());
		Integer pageNum;
		pageNum = pageable.getPageNumber();
		if (pageNum > 0)
			pageNum--;
		pageable = PageRequest.of(pageNum, pageable.getPageSize(), Sort.by("name").ascending());
		Specification<Department> departmentSpecification = CommonSpec.findDepartmentByFilter(params);
		return departmentService.findByUniversitySeqOrCourseSeqOrNameOrUseClassOrKind(departmentSpecification,pageable);
	}
}
