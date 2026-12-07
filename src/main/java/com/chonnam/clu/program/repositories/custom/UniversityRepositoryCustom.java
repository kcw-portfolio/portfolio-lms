package com.chonnam.clu.program.repositories.custom;

import java.util.Map;

import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.utils.SearchParam;

public interface UniversityRepositoryCustom {

	public <T>T findAll(SearchParam searchParam, Map<String, String> parameters, Staff staff);
}
