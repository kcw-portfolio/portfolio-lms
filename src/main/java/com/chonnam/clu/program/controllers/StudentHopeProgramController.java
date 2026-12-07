package com.chonnam.clu.program.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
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
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.dto.StudentHopeProgramDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.StudentHopeProgram;
import com.chonnam.clu.program.services.StudentHopeProgramService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/studenthopeprograms")
public class StudentHopeProgramController {

	private final Logger LOG = LogManager.getLogger(StudentHopeProgramController.class);

	@Autowired
	StudentHopeProgramService studentHopeProgramService;

	
	// 학생 참여 희망 프로그램  목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null);
			t = studentHopeProgramService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	// 학생 자격 및 면허 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	public StudentHopeProgramDto getOneBySeq(@PathVariable Long seq) {
		return studentHopeProgramService.getOneBySeq(seq);
	}
	
	// 학생 참여 희망 프로그램 학생별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/students/{studentSeq}")
	public List<StudentHopeProgramDto> findAllByStudentSeq(@PathVariable Long studentSeq) {
		return studentHopeProgramService.findAllByStudentSeq(studentSeq);
	}
	
	// 학생 참여 희망 프로그램 입력
	@PostMapping()
	public StudentHopeProgramDto insert(HttpServletRequest req, @RequestBody StudentHopeProgram studentHopeProgram) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		//studentHopeProgram.setInsertedIp(clientIp);
		return studentHopeProgramService.insert(studentHopeProgram);
	}
	
	// 학생 참여 희망 프로그램 입력	
	@PostMapping("/students/{studentSeq}")
	public List<StudentHopeProgramDto> insertMultiByStudent(HttpServletRequest req, @PathVariable Long studentSeq, @RequestBody List<StudentHopeProgram> studentHopePrograms) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		
		for (StudentHopeProgram studentHopeProgram : studentHopePrograms) {				
			//studentHopeProgram.setInsertedIp(clientIp);
		}
		return studentHopeProgramService.insertMultiByStudent(studentSeq, studentHopePrograms);
	}


	// 학생 참여 희망 프로그램  개별 수정
	@PutMapping()
	public StudentHopeProgramDto update(HttpServletRequest req, @RequestBody StudentHopeProgram studentHopeProgram) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		//studentHopeProgram.setUpdatedIp(clientIp);
		return studentHopeProgramService.update(studentHopeProgram);
	}

}
