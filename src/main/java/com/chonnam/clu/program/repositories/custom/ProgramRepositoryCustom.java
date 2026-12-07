package com.chonnam.clu.program.repositories.custom;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.ProgramDto;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.utils.SearchParam;

public interface ProgramRepositoryCustom {

	public <T>T findAll(SearchParam searchParam, Map<String, String> parameters);
	public <T>T findAllOnline(SearchParam searchParam, Map<String, String> parameters);
	public List<ProgramDto> findProgramsForDashboardByCourse(Long trackSeq, Integer count);
	public List<ProgramDto> findProgramCountsForDashboardByCourse(Long trackSeq, Integer count);
	public Long checkDeletable(Long seq);

}
