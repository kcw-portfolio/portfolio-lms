package com.chonnam.clu.budget.controllers;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chonnam.clu.budget.services.BudgetService;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/budgets")
public class BudgetController {

	private final Logger LOG = LogManager.getLogger(BudgetController.class);

    @Autowired
    BudgetService budgetService;
    
	// 예산내역 프로그램별 조회
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/statistics/programs")
	public <T> ResponseEntity<?> findBudgetStatisticsByProgram(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();		
		
		searchParam = searchParameterSet.setParams(parameters, null, null);
		return budgetService.findBudgetStatisticsByProgram(searchParam, parameters);
	}
	
	// 예산내역 대학별 조회
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/statistics/universities")
	public <T> ResponseEntity<?> findBudgetStatisticsByUniversity(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();		
		
		searchParam = searchParameterSet.setParams(parameters, null, null);
		return budgetService.findBudgetStatisticsByUniversity(searchParam, parameters);
	}
		
	//예산내역 대학별/트랙별 조회
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/statistics/courses")
	public <T> ResponseEntity<?> findBudgetStatisticsByCourse(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();		
		
		searchParam = searchParameterSet.setParams(parameters, null, null);
		return budgetService.findBudgetStatisticsByCourse(searchParam, parameters);
	}
}
