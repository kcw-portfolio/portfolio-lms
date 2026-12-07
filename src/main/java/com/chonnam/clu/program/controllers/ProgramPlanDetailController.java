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
import com.chonnam.clu.program.dto.ProgramPlanBudgetDto;
import com.chonnam.clu.program.dto.ProgramPlanDetailDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramPlanBudget;
import com.chonnam.clu.program.models.ProgramPlanDetail;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.program.services.ProgramPlanDetailService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/programplandetails")
public class ProgramPlanDetailController {

	private final Logger LOG = LogManager.getLogger(ProgramPlanDetailController.class);

	@Autowired
	ProgramPlanDetailService programPlanDetailService;

	@Autowired
	ProgramRepository programRepository;
	
	// 프로그램 계획 - 세부프로그램 목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null);
			t = programPlanDetailService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	//프로그램 계획 세부프로그램 조회 -프로그램별
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/programs/{programSeq}")
	public  List<ProgramPlanDetailDto> getListByProgram(@PathVariable Long programSeq) {
		return programPlanDetailService.getListByProgram(programSeq);
	}
		
	// 프로그램 계획 세부프로그램 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	public  ProgramPlanDetailDto getOneBySeq(@PathVariable Long seq) {
		return programPlanDetailService.getOneBySeq(seq);
	}
	
	
	// 프로그램 계획 세부프로그램 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/ids/{id}")
	public ProgramPlanDetailDto getOneById(@PathVariable String id) {
		return programPlanDetailService.getOneById(id);
	}
	
	// 프로그램 계획 세부프로그램 입력- 다중입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public List<ProgramPlanDetailDto> insertMultiByStudent(HttpServletRequest req, @RequestBody List<ProgramPlanDetail> programPlanDetails) {
		
		for (ProgramPlanDetail programPlanDetail : programPlanDetails) {
			String clientIp=  NetWorkUtils.getClientIp(req);
			programPlanDetail.setInsertedIp(clientIp);
		}
		return programPlanDetailService.insertMulti(programPlanDetails);
	}
		
	// 프로그램 계획 세부프로그램 입력-다중입력-프로그램별
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/programs/{programSeq}")
	public List<ProgramPlanDetailDto> insertMulti(HttpServletRequest req,@PathVariable Long programSeq,  @RequestBody List<ProgramPlanDetail> programPlanDetails) {
		
		Program program = programRepository.findBySeq(programSeq);
		
		for (ProgramPlanDetail programPlanDetail : programPlanDetails) {
			if(program != null ) programPlanDetail.setProgram(program);			
			String clientIp=  NetWorkUtils.getClientIp(req);
			programPlanDetail.setInsertedIp(clientIp);
		}
		return programPlanDetailService.insertMulti(programPlanDetails);
	}
			
	
	// 프로그램 계획 세부프로그램 입력-단일입력
	/*
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public ProgramPlanDetailDto insert(HttpServletRequest req,@RequestBody ProgramPlanDetail programPlanDetail) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		programPlanDetail.setInsertedIp(clientIp);
		return programPlanDetailService.insert(programPlanDetail);
	}
	*/
	
	// 프로그램 계획 세부프로그램 입력-단일입력
	/*
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/programs/{programSeq}")
	public ProgramPlanDetailDto insert(HttpServletRequest req,@PathVariable Long programSeq, @RequestBody ProgramPlanDetail programPlanDetail) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		programPlanDetail.setInsertedIp(clientIp);
		if(programPlanDetail.getProgram() == null) {
			Program program = programRepository.findBySeq(programSeq);
			if(program != null ) programPlanDetail.setProgram(program);			
		}
		return programPlanDetailService.insert(programPlanDetail);
	}
	*/
	
	// 프로그램 계획 세부프로그램  개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public ProgramPlanDetailDto update(HttpServletRequest req,@RequestBody ProgramPlanDetail programPlanDetail) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		programPlanDetail.setUpdatedIp(clientIp);
		return programPlanDetailService.update(programPlanDetail);
	}
	
	// 프로그램 계획 세부프로그램 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/programs/{programSeq}")
	public ProgramPlanDetailDto update(HttpServletRequest req,@PathVariable Long programSeq, @RequestBody ProgramPlanDetail programPlanDetail) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		programPlanDetail.setUpdatedIp(clientIp);
		if(programPlanDetail.getProgram() == null) {
			Program program = programRepository.findBySeq(programSeq);
			if(program != null ) programPlanDetail.setProgram(program);			
		}
		return programPlanDetailService.update(programPlanDetail);
	}
	
	//프로그램 계획 세부프로그램 삭제 -프로그램별	
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/programs/{programSeq}")
	public void deleteByProgram(@PathVariable Long programSeq) {
		programPlanDetailService.deleteByProgram(programSeq);
	}
	
	//  프로그램 계획 세부프로그램 개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		programPlanDetailService.delete(seqList);
	}
}
