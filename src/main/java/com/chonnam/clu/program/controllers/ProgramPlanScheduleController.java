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
import com.chonnam.clu.program.dto.ProgramPlanDetailDto;
import com.chonnam.clu.program.dto.ProgramPlanScheduleDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramPlanDetail;
import com.chonnam.clu.program.models.ProgramPlanSchedule;
import com.chonnam.clu.program.repositories.ProgramPlanDetailRepository;
import com.chonnam.clu.program.services.ProgramPlanScheduleService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/programplanschedules")
public class ProgramPlanScheduleController {

	private final Logger LOG = LogManager.getLogger(ProgramPlanScheduleController.class);

	@Autowired
	ProgramPlanScheduleService programPlanScheduleService;

	@Autowired
	ProgramPlanDetailRepository programPlanDetailRepository;
	
	// 프로그램 계획 세부프로그램 - 일정  목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null);
			t = programPlanScheduleService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	//프로그램 계획 세부프로그램 - 일정 조회 -프로그램별
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/programplandetails/{programPlanDetailSeq}")
	public  List<ProgramPlanScheduleDto> getListByUniversity(@PathVariable Long programPlanDetailSeq) {
		return programPlanScheduleService.getListByProgram(programPlanDetailSeq);
	}
		
	// 프로그램 계획 세부프로그램 - 일정 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	public  ProgramPlanScheduleDto getOneBySeq(@PathVariable Long seq) {
		return programPlanScheduleService.getOneBySeq(seq);
	}
	
	
	// 프로그램 계획 세부프로그램 - 일정 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/ids/{id}")
	public ProgramPlanScheduleDto getOneById(@PathVariable String id) {
		return programPlanScheduleService.getOneById(id);
	}
	
	// 프로그램 계획 세부프로그램 입력- 다중입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public List<ProgramPlanScheduleDto> insertMultiByStudent(HttpServletRequest req,  @RequestBody List<ProgramPlanSchedule> programPlanSchedules) {
		
		for (ProgramPlanSchedule programPlanSchedule : programPlanSchedules) {
			String clientIp=  NetWorkUtils.getClientIp(req);
			programPlanSchedule.setInsertedIp(clientIp);
		}
		return programPlanScheduleService.insertMulti(programPlanSchedules);
	}
		
	// 프로그램 계획 세부프로그램 입력-다중입력-프로그램별
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/programplandetails/{programPlanDetailSeq}")
	public List<ProgramPlanScheduleDto> insertMulti(HttpServletRequest req,@PathVariable Long programPlanDetailSeq,  @RequestBody List<ProgramPlanSchedule> programPlanSchedules) {
		
		ProgramPlanDetail programPlanDetail = programPlanDetailRepository.findBySeq(programPlanDetailSeq);
		
		for (ProgramPlanSchedule programPlanSchedule : programPlanSchedules) {
			if(programPlanDetail != null ) programPlanSchedule.setProgramPlanDetail(programPlanDetail);			
			String clientIp=  NetWorkUtils.getClientIp(req);
			programPlanDetail.setInsertedIp(clientIp);
		}
		return programPlanScheduleService.insertMulti(programPlanSchedules);
	}
		
	// 프로그램 계획 세부프로그램 - 일정 입력 - 단일 등록
	/*
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public ProgramPlanScheduleDto insert(HttpServletRequest req,@RequestBody ProgramPlanSchedule programPlanSchedule) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		programPlanSchedule.setInsertedIp(clientIp);
		return programPlanScheduleService.insert(programPlanSchedule);
	}
	*/
	// 프로그램 계획 세부프로그램 - 일정 입력 -단일등록
	/*
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/programplandetails/{programPlanDetailSeq}")
	public ProgramPlanScheduleDto insert(HttpServletRequest req,@PathVariable Long programPlanDetailSeq, @RequestBody ProgramPlanSchedule programPlanSchedule) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		programPlanSchedule.setInsertedIp(clientIp);
		if(programPlanSchedule.getProgramPlanDetail() == null) {
			ProgramPlanDetail programPlanDetail = programPlanDetailRepository.findBySeq(programPlanDetailSeq);
			if(programPlanDetail != null ) programPlanSchedule.setProgramPlanDetail(programPlanDetail);			
		}
		return programPlanScheduleService.insert(programPlanSchedule);
	}
	*/
	
	// 프로그램 계획 세부프로그램 - 일정 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public ProgramPlanScheduleDto update(HttpServletRequest req,@RequestBody ProgramPlanSchedule programPlanSchedule) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		programPlanSchedule.setUpdatedIp(clientIp);
		return programPlanScheduleService.update(programPlanSchedule);
	}
	
	// 프로그램 계획 세부프로그램 - 일정 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/programplandetails/{programPlanDetailSeq}")
	public ProgramPlanScheduleDto update(HttpServletRequest req,@PathVariable Long programPlanDetailSeq, @RequestBody ProgramPlanSchedule programPlanSchedule) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		programPlanSchedule.setUpdatedIp(clientIp);
		if(programPlanSchedule.getProgramPlanDetail() == null) {
			ProgramPlanDetail programPlanDetail = programPlanDetailRepository.findBySeq(programPlanDetailSeq);
			if(programPlanDetail != null ) programPlanSchedule.setProgramPlanDetail(programPlanDetail);			
		}
		return programPlanScheduleService.update(programPlanSchedule);
	}
	
	//프로그램 계획 세부프로그램 - 일정 삭제 -프로그램별	
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/programplandetails/{programPlanDetailSeq}")
	public void deleteByProgramPlanDetailSeq(@PathVariable Long programPlanDetailSeq) {
		programPlanScheduleService.deleteByProgramPlanDetailSeq(programPlanDetailSeq);
	}
	
	// 프로그램 계획 세부프로그램 - 일정 개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		programPlanScheduleService.delete(seqList);
	}
}
