package com.chonnam.clu.program.repositories.custom;

import com.chonnam.clu.utils.SearchParam;

import java.util.Map;

public interface ReportRepositoryCustom {

	public <T>T findAll(SearchParam searchParam, Map<String, String> parameters);

}
