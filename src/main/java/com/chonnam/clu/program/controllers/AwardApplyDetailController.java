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
import com.chonnam.clu.program.dto.AwardApplyDetailDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.AwardApply;
import com.chonnam.clu.program.models.AwardApplyDetail;
import com.chonnam.clu.program.repositories.AwardApplyRepository;
import com.chonnam.clu.program.services.AwardApplyDetailService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/awardapplydetails")
public class AwardApplyDetailController {

	private final Logger LOG = LogManager.getLogger(AwardApplyDetailController.class);

	@Autowired
	AwardApplyDetailService awardApplyDetailService;
	
	@Autowired
	AwardApplyRepository awardApplyRepository;

	
	// 장학금 신청 상세  목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, AwardApplyDetail.DEFAULT_ORDER_STRING);
			t = awardApplyDetailService.findAll(null, null, searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	//Old
	// 장학금 신청 상세 조회 -장학금 신청서별
	/*
	@GetMapping("/awardapplies/{awardApplySeq}")
	public  List<AwardApplyDetailDto> getListByAwardApply(@PathVariable Long awardApplySeq) {
		return awardApplyDetailService.getListByAwardApply(awardApplySeq);
	}
	*/
	
	//장학금 seq 별 상세 내역 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/awardapplies/{awardApplySeq}")
	public  <T> T getListByAwardApply(@PathVariable Long awardApplySeq,@RequestParam Map<String, String> parameters) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, AwardApplyDetail.DEFAULT_ORDER_STRING);
			t = awardApplyDetailService.findAll(null, awardApplySeq, searchParam, parameters);	//0:NonStudentMode

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
		
	// 장학금 신청 상세 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	public AwardApplyDetailDto getOneBySeq(@PathVariable Long seq) {
		return awardApplyDetailService.getOneBySeq(seq);
	}
	
	//프로그램 seq 별 상세 내역 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/programs/{porgramSeq}")
	public  <T> T getListByProgram(@PathVariable Long porgramSeq,@RequestParam Map<String, String> parameters) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, AwardApplyDetail.DEFAULT_ORDER_STRING);
			t = awardApplyDetailService.findAll(porgramSeq, null, searchParam, parameters);	//0:NonStudentMode

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	// 장학금 신청 상세 입력- 다중입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/awardapplies/{awardApplySeq}")
	public List<AwardApplyDetailDto> insertMultiByAwardApply(HttpServletRequest req, @PathVariable Long awardApplySeq,  @RequestBody List<AwardApplyDetail> awardApplyDetails) {
		
		AwardApply awardApply = awardApplyRepository.findBySeq(awardApplySeq);
		
		for (AwardApplyDetail awardApplyDetail : awardApplyDetails) {
			if(awardApply != null ) awardApplyDetail.setAwardApply(awardApply);	
			String clientIp=  NetWorkUtils.getClientIp(req);
			awardApplyDetail.setInsertedIp(clientIp);
		}
		
		for (AwardApplyDetail awardApplyDetail : awardApplyDetails) {
			LOG.info("awardApplyDetail getClassification : " + awardApplyDetail.getClassification());
			
		}
		
		return awardApplyDetailService.insertMulti(awardApplyDetails);
	}
	
	// 장학금 신청 상세 입력- 다중입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/awardapplies")
	public List<AwardApplyDetailDto> insertMultiByAwardApply(HttpServletRequest req, @RequestBody List<AwardApplyDetail> awardApplyDetails) {
		
		for (AwardApplyDetail awardApplyDetail : awardApplyDetails) {
			String clientIp=  NetWorkUtils.getClientIp(req);
			awardApplyDetail.setInsertedIp(clientIp);			
		}
		return awardApplyDetailService.insertMulti(awardApplyDetails);
	}
	
	// 장학금 신청 상세  입력-개별 입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public AwardApplyDetailDto insert(HttpServletRequest req, @RequestBody AwardApplyDetail awardApplyDetail) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		awardApplyDetail.setInsertedIp(clientIp);
		return awardApplyDetailService.insert(awardApplyDetail);
	}


	// 장학금 신청 상세  개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public AwardApplyDetailDto update(HttpServletRequest req, @RequestBody AwardApplyDetail awardApplyDetail) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		awardApplyDetail.setUpdatedIp(clientIp);
		return awardApplyDetailService.update(awardApplyDetail);
	}	
	
	//프로그램 계획 세부프로그램 삭제 -프로그램별
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/awardapplies/{awardApplySeq}")
	public void deleteByAwardApply(@PathVariable Long awardApplySeq) {
		awardApplyDetailService.deleteByAwardApply(awardApplySeq);
	}

	// 장학금 신청 상세  개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		awardApplyDetailService.delete(seqList);
	}	
}
