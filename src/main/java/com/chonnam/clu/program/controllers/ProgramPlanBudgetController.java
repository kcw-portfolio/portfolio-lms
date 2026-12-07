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
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramPlanBudget;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.program.services.ProgramPlanBudgetService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/programplanpudgets")
public class ProgramPlanBudgetController {

	private final Logger LOG = LogManager.getLogger(ProgramPlanBudgetController.class);

	@Autowired
	ProgramPlanBudgetService programPlanBudgetService;

	@Autowired
	ProgramRepository programRepository;
	
	// 프로그램 계획 소요 예산 목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null);
			t = programPlanBudgetService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	//프로그램 계획 소요 예산 조회 -프로그램별	
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/programs/{programSeq}")
	public  List<ProgramPlanBudgetDto> getListByUniversity(@PathVariable Long programSeq) {
		return programPlanBudgetService.getListByProgram(programSeq);
	}
		
	// 프로그램 계획 소요 예산 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	public  ProgramPlanBudgetDto getOneBySeq(@PathVariable Long seq) {
		return programPlanBudgetService.getOneBySeq(seq);
	}
	
	
	// 프로그램 계획 소요 예산 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/ids/{id}")
	public ProgramPlanBudgetDto getOneById(@PathVariable String id) {
		return programPlanBudgetService.getOneById(id);
	}
	
	// 프로그램 계획 소요 예산 입력 다중입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public List<ProgramPlanBudgetDto> insertMulti(HttpServletRequest req, @RequestBody List<ProgramPlanBudget> programPlanBudgets) {
		
		for (ProgramPlanBudget programPlanBudget : programPlanBudgets) {
			String clientIp=  NetWorkUtils.getClientIp(req);
			programPlanBudget.setInsertedIp(clientIp);
		}
		return programPlanBudgetService.insertMulti(programPlanBudgets);
	}
		
	// 프로그램 계획 소요 예산 입력 다중입력-프로그램별
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/programs/{programSeq}")
	public List<ProgramPlanBudgetDto> insertMulti(HttpServletRequest req,@PathVariable Long programSeq,  @RequestBody List<ProgramPlanBudget> programPlanBudgets) {
		
		Program program = programRepository.findBySeq(programSeq);
		
		for (ProgramPlanBudget programPlanBudget : programPlanBudgets) {
			if(program != null ) programPlanBudget.setProgram(program);	
			String clientIp=  NetWorkUtils.getClientIp(req);
			programPlanBudget.setInsertedIp(clientIp);
		}		
		return programPlanBudgetService.insertMulti(programPlanBudgets);
	}
		
	// 프로그램 계획 소요 예산 입력-단일등록
	/*
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public ProgramPlanBudgetDto insert(HttpServletRequest req,@RequestBody ProgramPlanBudget programPlanBudget) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		programPlanBudget.setInsertedIp(clientIp);
		return programPlanBudgetService.insert(programPlanBudget);
	}
	*/
	
	// 프로그램 계획 소요 예산 입력-단일등록
	/*
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/programs/{programSeq}")
	public ProgramPlanBudgetDto insert(HttpServletRequest req,@PathVariable Long programSeq, @RequestBody ProgramPlanBudget programPlanBudget) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		programPlanBudget.setInsertedIp(clientIp);
		if(programPlanBudget.getProgram() == null) {
			Program program = programRepository.findBySeq(programSeq);
			if(program != null ) programPlanBudget.setProgram(program);			
		}
		return programPlanBudgetService.insert(programPlanBudget);
	}
	*/
	// 프로그램 계획 소요 예산 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public ProgramPlanBudgetDto update(HttpServletRequest req,@RequestBody ProgramPlanBudget programPlanBudget) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		programPlanBudget.setUpdatedIp(clientIp);
		return programPlanBudgetService.update(programPlanBudget);
	}
	
	// 프로그램 계획 소요 예산 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/programs/{programSeq}")
	public ProgramPlanBudgetDto update(HttpServletRequest req,@PathVariable Long programSeq, @RequestBody ProgramPlanBudget programPlanBudget) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		programPlanBudget.setUpdatedIp(clientIp);
		if(programPlanBudget.getProgram() == null) {
			Program program = programRepository.findBySeq(programSeq);
			if(program != null ) programPlanBudget.setProgram(program);			
		}
		return programPlanBudgetService.update(programPlanBudget);
	}
	
	//프로그램 계획 소요 예산 삭제 -프로그램별	
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/programs/{programSeq}")
	public void deleteByProgram(@PathVariable Long programSeq) {
		programPlanBudgetService.deleteByProgram(programSeq);
	}
	
	//  프로그램 계획 소요 예산 개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		programPlanBudgetService.delete(seqList);
	}
}
