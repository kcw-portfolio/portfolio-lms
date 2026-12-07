package com.chonnam.clu.program.repositories.custom;

import java.util.List;
import java.util.Map;

import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.dto.TopAndBottomCode;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.utils.SearchParam;

public interface CommonCodeRepositoryCustom {

	public <T>T findAll(SearchParam searchParam, Map<String, String> parameters);
	
	public List<CommonCode> findByProgramCode(String classCode);	
	
	public List<CommonCode> findByProgramCodeList();
	
	public List<CommonCode> findDetailCodesByClassCodeAndMiddleCode(String classCode, String middleCode, Integer useClass, Integer award);
		
	public List<TopAndBottomCode> findByProgramBottomAndTopCodeList(Integer useClass);
	
	public Long checkDeletable(Long seq);
	
}
