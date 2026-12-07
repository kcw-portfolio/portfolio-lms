package com.chonnam.clu.budget.services;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.chonnam.clu.budget.dto.BudgetPlanDto;
import com.chonnam.clu.budget.models.BudgetPlan;
import com.chonnam.clu.utils.SearchParam;

public interface BudgetService {
	
	public <T> ResponseEntity<?> findBudgetStatisticsByProgram(SearchParam searchParam, Map<String, String> parameters);
	public <T> ResponseEntity<?> findBudgetStatisticsByUniversity(SearchParam searchParam, Map<String, String> parameters);
	public <T> ResponseEntity<?> findBudgetStatisticsByCourse(SearchParam searchParam, Map<String, String> parameters);

}
