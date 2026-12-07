package com.chonnam.clu.program.repositories.custom;

import java.util.List;
import java.util.Map;

import org.springframework.data.repository.query.Param;

import com.chonnam.clu.utils.SearchParam;

public interface AwardApplyRepositoryCustom {

	public <T>T findAll(Long programSeq, SearchParam searchParam, Map<String, String> parameters);
	public <T>T findAll(SearchParam searchParam, Map<String, String> parameters);
	public Integer deleteByProgram(@Param("programSeq") Long programSeq);	
	public Integer delete(List<Long> seqList);	
}
