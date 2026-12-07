package com.chonnam.clu.budget.services;

import java.util.Map;

import com.chonnam.clu.satisfaction.dto.SatisfactionStatisticsDto;
import com.chonnam.clu.utils.SearchParam;

public interface BudgetPlanProgramService {
	
	SatisfactionStatisticsDto findTotalByProgram(SearchParam searchParam, Map<String, String> parameters);

}
