package com.chonnam.clu.budget.repositories.custom;

import java.util.Map;

import com.chonnam.clu.utils.SearchParam;

public interface BudgetRepositoryCustom {

	public <T> T findBudgetStatisticsByProgram(SearchParam searchParam, Map<String, String> parameters);
	public <T> T findBudgetStatisticsByUniversity(SearchParam searchParam, Map<String, String> parameters);
	public <T> T findBudgetStatisticsByCourse(SearchParam searchParam, Map<String, String> parameters);

}
