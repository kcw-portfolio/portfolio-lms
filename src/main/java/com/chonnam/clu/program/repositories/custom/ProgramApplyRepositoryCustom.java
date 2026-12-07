package com.chonnam.clu.program.repositories.custom;

import java.util.Map;

import org.springframework.data.repository.query.Param;

import com.chonnam.clu.utils.SearchParam;

public interface ProgramApplyRepositoryCustom {

	public <T>T findAll(Long programSeq, SearchParam searchParam, Map<String, String> parameters, Integer studentMode);
	
	public Integer deleteByProgram(@Param("programSeq") Long programSeq);
	
	public Integer deleteByStudentAndProgram(@Param("studentSeq") Long studentSeq, @Param("programSeq") Long programSeq);

}
