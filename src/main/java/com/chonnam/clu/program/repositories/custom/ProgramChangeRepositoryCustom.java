package com.chonnam.clu.program.repositories.custom;

import java.util.Map;

import com.chonnam.clu.program.dto.ProgramChangeVO;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramChange;
import com.chonnam.clu.utils.SearchParam;

public interface ProgramChangeRepositoryCustom {

	public <T>T findAll(SearchParam searchParam,Map<String, String> parameters);
	
	public Integer findNextDegreeByProgram(Program program);
	
	public ProgramChange findLimit1ByProgram(Program program);
	
	public ProgramChange findLimit1ByProgramAndDegreeIsNot(Program program);
}
