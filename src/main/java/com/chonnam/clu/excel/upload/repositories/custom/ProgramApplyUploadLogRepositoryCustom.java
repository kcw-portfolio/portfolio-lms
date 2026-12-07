package com.chonnam.clu.excel.upload.repositories.custom;

import java.util.Map;

import com.chonnam.clu.utils.SearchParam;

public interface ProgramApplyUploadLogRepositoryCustom {

	public <T>T findAll(SearchParam searchParam, Map<String, String> parameters);

}
