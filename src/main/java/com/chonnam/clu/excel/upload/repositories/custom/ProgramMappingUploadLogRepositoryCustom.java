package com.chonnam.clu.excel.upload.repositories.custom;

import java.util.Map;

import com.chonnam.clu.utils.SearchParam;

public interface ProgramMappingUploadLogRepositoryCustom {

	public <T>T findAll(SearchParam searchParam, Map<String, String> parameters);

}
