package com.chonnam.clu.budget.controllers;

import java.util.ArrayList;
import java.util.Date;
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

import com.chonnam.clu.budget.dto.BudgetPlanDto;
import com.chonnam.clu.budget.models.BudgetPlan;
import com.chonnam.clu.budget.services.BudgetPlanService;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.repositories.AnnualRepository;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/budgetplans")
public class BudgetPlanController {

	private final Logger LOG = LogManager.getLogger(BudgetPlanController.class);

	@Autowired
	BudgetPlanService budgetPlanService;
	
	
	@Autowired
	private AnnualRepository annualRepository;

	// 총사업비 지급 신청 목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, BudgetPlan.DEFAULT_ORDER_STRING);
			t = budgetPlanService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}

	// 총사업비 지급 신청 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	public  BudgetPlanDto getOneBySeq(@PathVariable Long seq) {
		return budgetPlanService.getOneBySeq(seq);
	}

	// 총사업비 지급 신청 입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public <T> ResponseEntity<?> insert(HttpServletRequest req,@RequestBody BudgetPlan budgetPlan) {
		Long annualSeq = null;
		Long universitySeq = null;
		Long courseSeq = null;
		Date currentDate = new Date();
		Annual annual = null;
		T t = null;
		try {
			String clientIp=  NetWorkUtils.getClientIp(req);
			budgetPlan.setInsertedIp(clientIp);
			
			if(budgetPlan.getAnnual() != null) {			
				annualSeq =budgetPlan.getAnnual().getSeq();
			} else {
				annual  = annualRepository.findByCurrentDate(currentDate);		
				annualSeq = annual.getSeq();
			}
			
			if(budgetPlan.getUniversity() == null) {
				return new ResponseEntity<Object>("대학교 정보를 입력 하십시오.!!!", HttpStatus.BAD_REQUEST);
			}		
			universitySeq=budgetPlan.getUniversity().getSeq();
			if(budgetPlan.getCourse() == null) {
				return new ResponseEntity<Object>("트랙 정보를 입력 하십시오.!!!", HttpStatus.BAD_REQUEST);
			}	
			courseSeq=budgetPlan.getCourse().getSeq();
			
			Boolean checkExistsBudgetPlan = budgetPlanService.existsBudgetPlan(null, annualSeq, universitySeq,courseSeq);	
			if( checkExistsBudgetPlan) {
				return new ResponseEntity<Object>("동일한 연차/대학교/트랙에 대한 총사업비 신청서가 이미 존재합니다.!!!", HttpStatus.BAD_REQUEST);
			}
			t = (T) budgetPlanService.insert(budgetPlan);
			return new ResponseEntity<Object>(t, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<Object>("총사업비 신청서 등록 중 오류가 발생했습니다.", HttpStatus.BAD_REQUEST);
		}
		
	}

	// 총사업비 지급 신청 데이터 존재 유무 체크
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/data/exists")
	public Boolean checkBudgetPlan(HttpServletRequest req,@RequestBody Map<String, String> param) {
				
		Long annualSeq = null;
		Long universitySeq = null;
		Long courseSeq = null;
		Date currentDate = new Date();
		Annual annual = null;
		if(param.get("annual") != null) {			
			annualSeq =Long.parseLong(param.get("annual").toString());
		} else {
			annual  = annualRepository.findByCurrentDate(currentDate);		
			annualSeq = annual.getSeq();
		}
		if(param.get("university") != null) {
			universitySeq=Long.parseLong(param.get("university").toString());
		}		
		if(param.get("course") != null) {
			courseSeq=Long.parseLong(param.get("course").toString());
		}		
		return budgetPlanService.existsBudgetPlan(null, annualSeq, universitySeq,courseSeq);		
	}
		
	// 총사업비 지급 신청 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public <T> ResponseEntity<?> update(HttpServletRequest req,@RequestBody BudgetPlan budgetPlan) {
		
		Long annualSeq = null;
		Long universitySeq = null;
		Long courseSeq = null;
		Date currentDate = new Date();
		Annual annual = null;
		T t = null;
		BudgetPlanDto budgetPlanDto = null;
		try {
			String clientIp=  NetWorkUtils.getClientIp(req);
			budgetPlan.setUpdatedIp(clientIp);
			if(budgetPlan == null || budgetPlan.getSeq() == null ) {
				return new ResponseEntity<Object>("수정할 항목 정보가 없습니다.!!!", HttpStatus.BAD_REQUEST);
			}
			//수정 데이터 중복 체크 시작------------------------------------------------
			//원시 데이터
			budgetPlanDto = budgetPlanService.getOneBySeq(budgetPlan.getSeq());
			annualSeq = budgetPlanDto.getAnnual().getSeq();
			universitySeq = budgetPlanDto.getUniversity().getSeq();
			courseSeq=budgetPlanDto.getCourse().getSeq();
			if(budgetPlan.getAnnual() != null) {			
				annualSeq =budgetPlan.getAnnual().getSeq();
			}	
			if(budgetPlan.getUniversity() != null) {
				universitySeq=budgetPlan.getUniversity().getSeq();
			}		
			if(budgetPlan.getCourse() != null) {				
				courseSeq=budgetPlan.getCourse().getSeq();
			}	
			LOG.info("seq : " +budgetPlan.getSeq() + ", annualSeq : " + annualSeq + ", universitySeq : " + universitySeq + ", courseSeq : " + courseSeq);
			
			Boolean checkExistsBudgetPlan = budgetPlanService.existsBudgetPlan(budgetPlan.getSeq(), annualSeq, universitySeq,courseSeq);	
			if( checkExistsBudgetPlan) {
				return new ResponseEntity<Object>("동일한 연차/대학교/트랙에 대한 총사업비 신청서가 이미 존재합니다.!!!", HttpStatus.BAD_REQUEST);
			}
			//수정 데이터 중복 체크 끝------------------------------------------------
			t = (T) budgetPlanService.update(budgetPlan);
			return new ResponseEntity<Object>(t, HttpStatus.OK);
			
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<Object>("총사업비 신청서 등록 중 오류가 발생했습니다.", HttpStatus.BAD_REQUEST);
		}
		
	}
	
	//  총사업비 지급 신청 개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		budgetPlanService.delete(seqList);
	}
	
}
