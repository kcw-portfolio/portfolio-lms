package com.chonnam.clu.program.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.CommonCodeDto;
import com.chonnam.clu.program.dto.ProgramApplyHopeProgramDto;
import com.chonnam.clu.program.models.ProgramApplyHopeProgram;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.services.ProgramApplyHopeProgramService;
import com.chonnam.clu.utils.JsonUtil;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/programapplyhopeprograms")
public class ProgramApplyHopeProgramController {

	private final Logger LOG = LogManager.getLogger(ProgramApplyHopeProgramController.class);
	
	public static String FILTER1 = "seq,name,childs[seq,name,value]";

	@Autowired
	ProgramApplyHopeProgramService programApplyHopeProgramService;

	
	// 학생 참여 희망 프로그램  목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null);
			t = programApplyHopeProgramService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	// 학생 자격 및 면허 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	public ProgramApplyHopeProgramDto getOneBySeq(@PathVariable Long seq) {
		return programApplyHopeProgramService.getOneBySeq(seq);
	}
	
	// 학생 참여 희망 프로그램 학생별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/programapplies/{programApplySeq}", produces = "application/json")
	public <T> ResponseEntity<?> findAllByProgramApplySeq(@PathVariable Long programApplySeq) {
		
		int paging = 0;
		String filter = null;
		List<CommonCodeDto> list = programApplyHopeProgramService.findAllByProgramApplySeq(programApplySeq);
		//return new ResponseEntity<Object>(list, HttpStatus.OK);
		String filterJsonString = JsonUtil.getFilterJsonString(list,filter==null ? FILTER1 : filter, paging);
		return new ResponseEntity<Object>(filterJsonString, HttpStatus.OK);
	}
	
	// 학생 참여 희망 프로그램 학생별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/programapplies/ori/{programApplySeq}")
	public <T> ResponseEntity<?> findAllByProgramApplySeqOri(@PathVariable Long programApplySeq) {
		
		int paging = 0;
		String filter = null;
		List<ProgramApplyHopeProgramDto> list = programApplyHopeProgramService.findAllByProgramApplySeqOri(programApplySeq);
		return new ResponseEntity<Object>(list, HttpStatus.OK);
		//String filterJsonString = JsonUtil.getFilterJsonString(list,filter==null ? ProgramApplyHopeProgram.DEFAULT_FILTER : filter, paging);
		//return new ResponseEntity<Object>(filterJsonString, HttpStatus.OK);
	}
	
	// 학생 참여 희망 프로그램 입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public ProgramApplyHopeProgramDto insert(HttpServletRequest req, @RequestBody ProgramApplyHopeProgram programApplyHopeProgram) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		//programApplyHopeProgram.setInsertedIp(clientIp);
		return programApplyHopeProgramService.insert(programApplyHopeProgram);
	}
	
	// 학생 참여 희망 프로그램 입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/programapplies/{programApplySeq}")
	public List<ProgramApplyHopeProgramDto> insertMultiByProgramApply(HttpServletRequest req, @PathVariable Long programApplySeq, @RequestBody List<ProgramApplyHopeProgram> programApplyHopePrograms) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		
		for (ProgramApplyHopeProgram programApplyHopeProgram : programApplyHopePrograms) {				
			programApplyHopeProgram.setInsertedIp(clientIp);
		}
		return programApplyHopeProgramService.insertMultiByProgramApply(programApplySeq, programApplyHopePrograms);
	}


	// 학생 참여 희망 프로그램  개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public ProgramApplyHopeProgramDto update(HttpServletRequest req, @RequestBody ProgramApplyHopeProgram programApplyHopeProgram) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		//programApplyHopeProgram.setUpdatedIp(clientIp);
		return programApplyHopeProgramService.update(programApplyHopeProgram);
	}

}
