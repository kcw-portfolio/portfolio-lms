package com.chonnam.clu.budget.repositories.custom;

import java.util.Map;

import com.chonnam.clu.utils.SearchParam;

public interface BudgetPlanRepositoryCustom {

	public <T>T findAll(SearchParam searchParam, Map<String, String> parameters);

}
