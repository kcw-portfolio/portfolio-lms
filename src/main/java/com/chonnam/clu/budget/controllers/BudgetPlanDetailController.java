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

import com.chonnam.clu.budget.dto.BudgetPlanDetailDto;
import com.chonnam.clu.budget.dto.BudgetPlanDto;
import com.chonnam.clu.budget.models.BudgetPlan;
import com.chonnam.clu.budget.models.BudgetPlanDetail;
import com.chonnam.clu.budget.repositories.BudgetPlanRepository;
import com.chonnam.clu.budget.services.BudgetPlanDetailService;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.ProgramPlanDetailDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramPlanDetail;
import com.chonnam.clu.program.repositories.AnnualRepository;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/budgetplandetails")
public class BudgetPlanDetailController {

	private final Logger LOG = LogManager.getLogger(BudgetPlanDetailController.class);

	@Autowired
	BudgetPlanDetailService budgetPlanDetailService;
	
	@Autowired
	BudgetPlanRepository budgetPlanRepository;
	
	
	@Autowired
	private AnnualRepository annualRepository;
	
	@Autowired
	private ProgramRepository programRepository;

	// 총사업비 지급 신청 상세 목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null);
			t = budgetPlanDetailService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}

	// 총사업비 지급 신청 상세 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	public  BudgetPlanDetailDto getOneBySeq(@PathVariable Long seq) {
		return budgetPlanDetailService.getOneBySeq(seq);
	}
	
	//총사업비 지급 신청별 총사업비 지급 신청 상세 목록
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/budgetplans/{budgetPlanSeq}")
	public  List<BudgetPlanDetailDto> getListByBudgetPlan(@PathVariable Long budgetPlanSeq) {
		return budgetPlanDetailService.getListByBudgetPlan(budgetPlanSeq);
	}
	
	//현재시간, 대학, 트랙별  총사업비 지급 신청 상세 목록
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/universities/{universitySeq}/courses/{courseSeq}")
	public  List<BudgetPlanDetailDto> getListByProgramInsertCurrentDate(@PathVariable Long universitySeq, @PathVariable Long courseSeq, @RequestParam Map<String, String> parameters) {
		Integer award = null;
		if(parameters != null && parameters.get("award") != null) {
			award = Integer.parseInt(parameters.get("award"));
		}
		Integer useClass = null;
		if(parameters != null && parameters.get("useclass") != null) {
			useClass = Integer.parseInt(parameters.get("useclass"));
		}
		Date currentDate = new Date();
		Annual annual  = annualRepository.findByCurrentDate(currentDate);		
		return budgetPlanDetailService.findByProgramInsert(annual.getSeq(), universitySeq, courseSeq, award, useClass);
	}
	
	//차년도, 대학, 트랙별 총사업비 지급 신청 상세 목록-전체
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/annuals/{annualSeq}/universities/{universitySeq}/courses/{courseSeq}")
	public  List<BudgetPlanDetailDto> getListByProgramInsert(@PathVariable Long annualSeq, @PathVariable Long universitySeq, @PathVariable Long courseSeq, @RequestParam Map<String, String> parameters) {
		Integer award = null;
		if(parameters != null && parameters.get("award") != null) {
			award = Integer.parseInt(parameters.get("award"));
		}
		Integer useClass = null;
		if(parameters != null && parameters.get("useclass") != null) {
			useClass = Integer.parseInt(parameters.get("useclass"));
		}
		return budgetPlanDetailService.findByProgramInsert(annualSeq, universitySeq, courseSeq, award, useClass);
	}	
	
	// 총사업비 지급 신청 상세 입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public <T> ResponseEntity<?> insert(HttpServletRequest req,@RequestBody BudgetPlanDetail budgetPlanDetail) {
		Long annualSeq = null;
		Long universitySeq = null;
		Long courseSeq = null;
		Date currentDate = new Date();
		Annual annual = null;
		Long programBudgetSeq = null;
		BudgetPlan budgetPlan = null;
		T t = null;
		try {
			
			String clientIp=  NetWorkUtils.getClientIp(req);
			budgetPlanDetail.setInsertedIp(clientIp);
			
			if(budgetPlanDetail.getBudgetPlan() == null) {		
				return new ResponseEntity<Object>("총사업비 신청 정보를 입력하십시오.!!!", HttpStatus.BAD_REQUEST);
			} else {
				budgetPlan = budgetPlanRepository.findBySeq(budgetPlanDetail.getBudgetPlan().getSeq());
				if(budgetPlan == null) {
					return new ResponseEntity<Object>("등록된 총사업비 신청 정보가 없습니다. 확인바랍니다.!!!", HttpStatus.BAD_REQUEST);
				}				
			}			
			annualSeq = budgetPlan.getAnnual().getSeq();
			universitySeq = budgetPlan.getUniversity().getSeq();
			courseSeq = budgetPlan.getCourse().getSeq();
			if(budgetPlanDetail.getProgramBudget() == null) {
				return new ResponseEntity<Object>("프로그램 비목 정보를 입력 하십시오.!!!", HttpStatus.BAD_REQUEST);
			}				
			programBudgetSeq=budgetPlanDetail.getProgramBudget().getSeq();
			LOG.debug("annualSeq:{}, universitySeq:{}, courseSeq:{}, programBudgetSeq:{}", annualSeq, universitySeq, courseSeq, programBudgetSeq);
			
			Boolean checkExistsBudgetPlanDetail = budgetPlanDetailService.existsBudgetPlanDetail(null, annualSeq, universitySeq,courseSeq, programBudgetSeq);	
			if( checkExistsBudgetPlanDetail) {
				return new ResponseEntity<Object>("동일한 연차/대학교/트랙/프로그램비목에 대한 항목이 이미 존재합니다.!!!", HttpStatus.BAD_REQUEST);
			}
			
			t = (T) budgetPlanDetailService.insert(budgetPlanDetail);
			return new ResponseEntity<Object>(t, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<Object>("총사업비 신청서 상세 항목 등록 중 오류가 발생했습니다.", HttpStatus.BAD_REQUEST);
		}
		
	}
	
	// 총사업비 지급 신청 상세 입력-다중입력-총사업비 지급 신청서별
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/budgetplans/{budgetPlanSeq}")
	public <T> ResponseEntity<?> insertMulti(HttpServletRequest req,@PathVariable Long budgetPlanSeq,  @RequestBody List<BudgetPlanDetail> budgetPlanDetails) {
		//List<BudgetPlanDetailDto>
		T t = null;
		List<Long> programBudgetSeqList = new ArrayList<Long>();
		try {
			if(budgetPlanSeq == null) {
				return new ResponseEntity<Object>("총사업비 신청 정보를 입력하십시오.!!!", HttpStatus.BAD_REQUEST);
			}
			
			BudgetPlan budgetPlan = budgetPlanRepository.findBySeq(budgetPlanSeq);
			
			for (BudgetPlanDetail budgetPlanDetail : budgetPlanDetails) {
				if(budgetPlan != null ) budgetPlanDetail.setBudgetPlan(budgetPlan);
				if(programBudgetSeqList.size() <= 0) {
					programBudgetSeqList.add(budgetPlanDetail.getProgramBudget().getSeq());
				} else {
					//동일 데이터 체크
					if(programBudgetSeqList.contains(budgetPlanDetail.getProgramBudget().getSeq())){
						LOG.info("중복항목 : " + budgetPlanDetail.getProgramBudget().getSeq());
						return new ResponseEntity<Object>("동일한 프로그램비목 항목이 존재합니다.!!!", HttpStatus.BAD_REQUEST);
					}
				}
				String clientIp=  NetWorkUtils.getClientIp(req);
				budgetPlanDetail.setInsertedIp(clientIp);
			}
			t = (T) budgetPlanDetailService.insertMulti(budgetPlanDetails);
			
			return new ResponseEntity<Object>(t, HttpStatus.OK);
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("budgetPlanDetail insertMulti error :" + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
	
		}
		
	}
	
	@GetMapping("/programs/{programSeq}/award/exists")
	@IsAuth(isAuth = Auth.AUTH)
	public Boolean checkBudgetPlanDetailAwardByProgram(@PathVariable Long programSeq, @RequestParam Map<String, String> parameters ) {
		Long annualSeq = null;
		Long universitySeq = null;
		Long courseSeq = null;
		Date currentDate = new Date();
		Annual annual = null;
		Integer award = null;
		if(parameters != null && parameters.get("award") != null) {
			award = Integer.parseInt(parameters.get("award"));
		}
		
		Program program = programRepository.findBySeq(programSeq);
		if(program ==null){			
			return false;
		}
		annualSeq = program.getAnnual().getSeq();
		universitySeq = program.getUniversity().getSeq();
		courseSeq = program.getCourse().getSeq();
		
		return budgetPlanDetailService.existsBudgetPlanAwardDetail(annualSeq, universitySeq,courseSeq, award );
	}
	
	//총사업비 장학금 등록 가능 여부 체크
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/data/award/exists")
	public Boolean checkBudgetPlanAwardDetail(@RequestBody Map<String, String> param) {
		Long annualSeq = null;
		Long universitySeq = null;
		Long courseSeq = null;
		Date currentDate = new Date();
		Annual annual = null;
		Integer award = null;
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
		
		if(param.get("award") != null) {
			award=Integer.parseInt(param.get("award").toString());
		}
		
		return budgetPlanDetailService.existsBudgetPlanAwardDetail(annualSeq, universitySeq,courseSeq, award );
	}
		
	//총사업비 상세 내역 기존 데이터존재 여부 체크
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/data/exists")
	public Boolean checkBudgetPlanDetail(@RequestBody Map<String, String> param) {
		Long annualSeq = null;
		Long universitySeq = null;
		Long courseSeq = null;
		Date currentDate = new Date();
		Annual annual = null;
		Long programBudgetSeq = null;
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
		
		if(param.get("programbudget") != null) {
			programBudgetSeq=Long.parseLong(param.get("programbudget").toString());
		}
		LOG.debug("annualSeq:{}, universitySeq:{}, courseSeq:{}, programBudgetSeq:{}", annualSeq, universitySeq, courseSeq, programBudgetSeq);
		return budgetPlanDetailService.existsBudgetPlanDetail(null, annualSeq, universitySeq,courseSeq, programBudgetSeq );
	}


	// 총사업비 지급 신청 상세 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public <T> ResponseEntity<?> update(HttpServletRequest req,@RequestBody BudgetPlanDetail budgetPlanDetail) {
		/*
		String clientIp=  NetWorkUtils.getClientIp(req);
		budgetPlanDetail.setUpdatedIp(clientIp);
		return budgetPlanDetailService.update(budgetPlanDetail);
		*/
		Long annualSeq = null;
		Long universitySeq = null;
		Long courseSeq = null;
		Date currentDate = new Date();
		Annual annual = null;
		Long programBudgetSeq = null;
		BudgetPlan budgetPlan = null;
		T t = null;
		BudgetPlanDetailDto budgetPlanDetailDto = null;
		try {
			
			String clientIp=  NetWorkUtils.getClientIp(req);
			budgetPlanDetail.setInsertedIp(clientIp);
			
			if(budgetPlanDetail == null || budgetPlanDetail.getSeq() == null ) {
				return new ResponseEntity<Object>("수정할 항목 정보가 없습니다.!!!", HttpStatus.BAD_REQUEST);
			}			 
			if (budgetPlanDetail.getBudgetPlan() != null) { 
				return new ResponseEntity<Object>("총사업비 신청 정보는 수정 할 수 없습니다.!!!", HttpStatus.BAD_REQUEST);
			}
			//수정 데이터 중복 체크 시작------------------------------------------------
			//원시 데이터
			budgetPlanDetailDto = budgetPlanDetailService.getOneBySeq(budgetPlanDetail.getSeq());
			//budgetPlan = budgetPlanRepository.findBySeq(budgetPlanDetailDto.getBudgetPlan().getSeq());
			budgetPlan = budgetPlanDetailDto.getBudgetPlan();
			annualSeq = budgetPlan.getAnnual().getSeq();
			universitySeq = budgetPlan.getUniversity().getSeq();
			courseSeq = budgetPlan.getCourse().getSeq();		

			if (budgetPlanDetail.getProgramBudget() != null 
					&& budgetPlanDetail.getProgramBudget().getSeq() != null) {		
				programBudgetSeq =budgetPlanDetail.getProgramBudget().getSeq();
			}
			LOG.debug("seq:{}, annualSeq:{}, universitySeq:{}, courseSeq:{}, programBudgetSeq:{}", budgetPlanDetail.getSeq(), annualSeq, universitySeq, courseSeq, programBudgetSeq);		
			Boolean checkExistsBudgetPlanDetail = budgetPlanDetailService.existsBudgetPlanDetail(budgetPlanDetail.getSeq(), annualSeq, universitySeq,courseSeq, programBudgetSeq);	
			if( checkExistsBudgetPlanDetail) {
				return new ResponseEntity<Object>("동일한 프로그램비목 항목이 이미 존재합니다.!!!", HttpStatus.BAD_REQUEST);
			}
			//수정 데이터 중복 체크 끝------------------------------------------------			
			t = (T) budgetPlanDetailService.update(budgetPlanDetail);
			return new ResponseEntity<Object>(t, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<Object>("총사업비 신청서 상세 항목 수정 중 오류가 발생했습니다.", HttpStatus.BAD_REQUEST);
		}
		
	}
	
	//  총사업비 지급 신청 상세 개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		budgetPlanDetailService.delete(seqList);
	}
	
}
