package com.chonnam.clu.budget.services.Impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.budget.dto.BudgetPlanDetailDto;
import com.chonnam.clu.budget.models.BudgetPlanDetail;
import com.chonnam.clu.budget.repositories.BudgetPlanDetailRepository;
import com.chonnam.clu.budget.services.BudgetPlanDetailService;
import com.chonnam.clu.program.dto.ProgramPlanDetailDto;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.ProgramPlanDetail;
import com.chonnam.clu.program.repositories.CommonCodeRepository;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class BudgetPlanDetailServiceImpl implements BudgetPlanDetailService {
	
	private final Logger LOG = LogManager.getLogger(BudgetPlanDetailServiceImpl.class);

	@Autowired
	private BudgetPlanDetailRepository budgetPlanDetailRepository;


	@Autowired
	private CommonCodeRepository commonCodeRepository;

	
	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = budgetPlanDetailRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public BudgetPlanDetailDto getOneBySeq(Long seq) {
		//BudgetPlanDetail budgetPlanDetail =  budgetPlanDetailRepository.getOne(seq);
		BudgetPlanDetail budgetPlanDetail =  budgetPlanDetailRepository.findBySeq(seq);
		BudgetPlanDetailDto dto = null;
		
		if(budgetPlanDetail!=null) {
			dto = new BudgetPlanDetailDto(budgetPlanDetail.getSeq(),
					budgetPlanDetail.getBudgetPlan(), budgetPlanDetail.getProgramBudget(), 
					budgetPlanDetail.getBudgetAmount(), budgetPlanDetail.getBudgetRemain(),
					budgetPlanDetail.getNote(), budgetPlanDetail.getUseClass(), budgetPlanDetail.getInserted(),
					budgetPlanDetail.getInsertedId(), budgetPlanDetail.getInsertedIp(),
					budgetPlanDetail.getUpdated(), budgetPlanDetail.getUpdatedId(),
					budgetPlanDetail.getUpdatedIp());
		}
		
		return dto;
	}
	

	@Override
	public List<BudgetPlanDetailDto> getListByBudgetPlan(Long budgetPlanSeq) {
		List<BudgetPlanDetail> list = budgetPlanDetailRepository.findByBudgetPlan(budgetPlanSeq);
		
		List<BudgetPlanDetailDto> dtolist = new ArrayList<BudgetPlanDetailDto>();
		
		for (int i = 0; i < list.size(); i++) {

			BudgetPlanDetailDto dto = new BudgetPlanDetailDto(list.get(i).getSeq(),
					list.get(i).getBudgetPlan(), list.get(i).getProgramBudget(),
					list.get(i).getBudgetAmount(), list.get(i).getBudgetRemain(),
					list.get(i).getNote(), list.get(i).getUseClass(), list.get(i).getInserted(),
					list.get(i).getInsertedId(), list.get(i).getInsertedIp(),
					list.get(i).getUpdated(), list.get(i).getUpdatedId(),
					list.get(i).getUpdatedIp());
			dtolist.add(dto);
		}
		
		return dtolist;
	}

	@Override
	public List<BudgetPlanDetailDto> findByProgramInsert(Long annualSeq, Long universitySeq, Long courseSeq, Integer award, Integer useClass) {
		List<BudgetPlanDetail> list = budgetPlanDetailRepository.findByProgramInsert(annualSeq, universitySeq, courseSeq, award, useClass);
		
		List<BudgetPlanDetailDto> dtolist = new ArrayList<BudgetPlanDetailDto>();
		
		for (int i = 0; i < list.size(); i++) {

			BudgetPlanDetailDto dto = new BudgetPlanDetailDto(list.get(i).getSeq(),
					list.get(i).getBudgetPlan(), list.get(i).getProgramBudget(),
					list.get(i).getBudgetAmount(), list.get(i).getBudgetRemain(),
					list.get(i).getNote(), list.get(i).getUseClass(), list.get(i).getInserted(),
					list.get(i).getInsertedId(), list.get(i).getInsertedIp(),
					list.get(i).getUpdated(), list.get(i).getUpdatedId(),
					list.get(i).getUpdatedIp());
			dtolist.add(dto);
		}
		
		return dtolist;
	}
	
	@Override
	public Boolean existsBudgetPlanAwardDetail(Long annualSeq, Long universitySeq, Long courseSeq, Integer award) {
		return budgetPlanDetailRepository.existsBudgetPlanAwardDetail(annualSeq, universitySeq, courseSeq, award);
	}
	
	@Override
	public Boolean existsBudgetPlanDetail(Long seq, Long annualSeq, Long universitySeq, Long courseSeq, Long programBudgetSeq) {
		return budgetPlanDetailRepository.existsBudgetPlanDetail(seq, annualSeq, universitySeq, courseSeq, programBudgetSeq);
	}

	
	@Override
	public BudgetPlanDetailDto insert(BudgetPlanDetail budgetPlanDetail) {
		budgetPlanDetail.setUseClass(1);
		budgetPlanDetail.setInserted(new Date());
		Integer classification =0;	//기본0으로 처리
		CommonCode commonCodeProgramBudget = null;
		if(budgetPlanDetail.getProgramBudget() != null) {
			commonCodeProgramBudget= commonCodeRepository.findBySeq(budgetPlanDetail.getProgramBudget().getSeq());
			if( commonCodeProgramBudget != null && commonCodeProgramBudget.getName() != null && "장학금".equals(commonCodeProgramBudget.getName()))
			classification =1; //장학금
		}
		budgetPlanDetail.setClassification(classification);
		budgetPlanDetail = budgetPlanDetailRepository.save(budgetPlanDetail);
		budgetPlanDetailRepository.refresh(budgetPlanDetail);
		
		BudgetPlanDetailDto dto = new BudgetPlanDetailDto(budgetPlanDetail.getSeq(),
				budgetPlanDetail.getBudgetPlan(), budgetPlanDetail.getProgramBudget(),
				budgetPlanDetail.getBudgetAmount(), budgetPlanDetail.getBudgetRemain(),
				budgetPlanDetail.getNote(), budgetPlanDetail.getUseClass(), budgetPlanDetail.getInserted(),
				budgetPlanDetail.getInsertedId(), budgetPlanDetail.getInsertedIp(),
				budgetPlanDetail.getUpdated(), budgetPlanDetail.getUpdatedId(),
				budgetPlanDetail.getUpdatedIp());
		return dto;
	}

	@Override
	public List<BudgetPlanDetailDto> insertMulti(List<BudgetPlanDetail> budgetPlanDetails) {

		List<BudgetPlanDetailDto> dtoList = new ArrayList<BudgetPlanDetailDto>();

		Long budgetPlanSeq = budgetPlanDetails.get(0).getBudgetPlan().getSeq();
		//budgetPlan Seq에 의한 자료 삭제
		budgetPlanDetailRepository.deleteByBudgetPlan(budgetPlanSeq);
		CommonCode commonCodeProgramBudget = null;
		
		for (int i = 0; i < budgetPlanDetails.size(); i++) {
			BudgetPlanDetail budgetPlanDetail = budgetPlanDetails.get(i);
			Integer classification =0;	//기본0으로 처리
			if(budgetPlanDetail.getProgramBudget() != null) {
				commonCodeProgramBudget= commonCodeRepository.findBySeq(budgetPlanDetail.getProgramBudget().getSeq());
				if( commonCodeProgramBudget != null && commonCodeProgramBudget.getName() != null && "장학금".equals(commonCodeProgramBudget.getName()))
				classification =1; //장학금				
			}
			
			if (budgetPlanDetail.getProgramBudget() != null
					&& budgetPlanDetail.getBudgetAmount() != null
					&& budgetPlanDetail.getBudgetPlan() != null) {
				
				budgetPlanDetail.setUseClass(1);
				budgetPlanDetail.setInserted(new Date());
				budgetPlanDetail.setClassification(classification);
				
				budgetPlanDetail = budgetPlanDetailRepository.save(budgetPlanDetail);
				budgetPlanDetailRepository.refresh(budgetPlanDetail);
				
				BudgetPlanDetailDto dto = new BudgetPlanDetailDto(budgetPlanDetail.getSeq(),
						budgetPlanDetail.getBudgetPlan(), budgetPlanDetail.getProgramBudget(),
						budgetPlanDetail.getBudgetAmount(), budgetPlanDetail.getBudgetRemain(),
						budgetPlanDetail.getNote(), budgetPlanDetail.getUseClass(), budgetPlanDetail.getInserted(),
						budgetPlanDetail.getInsertedId(), budgetPlanDetail.getInsertedIp(),
						budgetPlanDetail.getUpdated(), budgetPlanDetail.getUpdatedId(),
						budgetPlanDetail.getUpdatedIp());

				dtoList.add(dto);
			}
		}

		return dtoList;
	}

	@Override
	public BudgetPlanDetailDto update(BudgetPlanDetail budgetPlanDetail) {
		UpdateUtil updateUtil = new UpdateUtil();

		Integer classification =0;	//기본0으로 처리
		CommonCode commonCodeProgramBudget = null;
		if(budgetPlanDetail.getProgramBudget() != null) {
			commonCodeProgramBudget= commonCodeRepository.findBySeq(budgetPlanDetail.getProgramBudget().getSeq());
			if( commonCodeProgramBudget != null && commonCodeProgramBudget.getName() != null && "장학금".equals(commonCodeProgramBudget.getName())) {				
				classification =1; //장학금				
			}			
			budgetPlanDetail.setClassification(classification);		
		}
		
		// dynamic update start
		BudgetPlanDetail existing = budgetPlanDetailRepository.getOne(budgetPlanDetail.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(budgetPlanDetail, existing);
		// dynamic update end
		budgetPlanDetail =  budgetPlanDetailRepository.save(existing);
		budgetPlanDetailRepository.refresh(budgetPlanDetail);
		
		BudgetPlanDetailDto dto = new BudgetPlanDetailDto(budgetPlanDetail.getSeq(),
				budgetPlanDetail.getBudgetPlan(), budgetPlanDetail.getProgramBudget(),
				budgetPlanDetail.getBudgetAmount(), budgetPlanDetail.getBudgetRemain(),
				budgetPlanDetail.getNote(), budgetPlanDetail.getUseClass(), budgetPlanDetail.getInserted(),
				budgetPlanDetail.getInsertedId(), budgetPlanDetail.getInsertedIp(),
				budgetPlanDetail.getUpdated(), budgetPlanDetail.getUpdatedId(),
				budgetPlanDetail.getUpdatedIp());
		return dto;
	}

	@Override
	public void delete(List<Long> seqList) {
		budgetPlanDetailRepository.delete(seqList);
	}

}
