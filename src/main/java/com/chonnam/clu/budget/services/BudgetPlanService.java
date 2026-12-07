package com.chonnam.clu.budget.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.budget.dto.BudgetPlanDto;
import com.chonnam.clu.budget.models.BudgetPlan;
import com.chonnam.clu.utils.SearchParam;

public interface BudgetPlanService {
	
	public BudgetPlanDto insert(BudgetPlan budgetPlan);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public BudgetPlanDto getOneBySeq(Long seq);
	public BudgetPlanDto update(BudgetPlan budgetPlan);
	public void delete(List<Long> seqList);
	public Boolean existsBudgetPlan(Long seq, Long annualSeq, Long universitySeq, Long courseSeq);
}
