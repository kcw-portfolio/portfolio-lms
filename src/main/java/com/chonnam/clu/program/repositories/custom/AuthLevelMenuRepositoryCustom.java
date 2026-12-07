package com.chonnam.clu.program.repositories.custom;

import java.util.Map;

import com.chonnam.clu.utils.SearchParam;

public interface AuthLevelMenuRepositoryCustom {

	public <T>T findAll(SearchParam searchParam, Map<String, String> parameters);

}
