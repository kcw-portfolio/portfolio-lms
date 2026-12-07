package com.chonnam.clu.budget.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.budget.dto.BudgetPlanDetailDto;
import com.chonnam.clu.budget.models.BudgetPlanDetail;
import com.chonnam.clu.utils.SearchParam;

public interface BudgetPlanDetailService {
	
	public BudgetPlanDetailDto insert(BudgetPlanDetail budgetPlanDetail);
	public List<BudgetPlanDetailDto> insertMulti(List<BudgetPlanDetail> budgetPlanDetails);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public BudgetPlanDetailDto getOneBySeq(Long seq);
	public List<BudgetPlanDetailDto> getListByBudgetPlan(Long budgetPlanSeq);
	public List<BudgetPlanDetailDto> findByProgramInsert(Long annualSeq, Long universitySeq, Long courseSeq, Integer award, Integer useClass);
	public BudgetPlanDetailDto update(BudgetPlanDetail budgetPlanDetail);
	public void delete(List<Long> seqList);
	public Boolean existsBudgetPlanAwardDetail(Long annualSeq, Long universitySeq, Long courseSeq, Integer award);
	public Boolean existsBudgetPlanDetail(Long seq, Long annualSeq, Long universitySeq, Long courseSeq, Long programBudgetSeq);
	

}
