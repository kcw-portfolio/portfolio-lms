package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.ProgramChangeVO;
import com.chonnam.clu.program.dto.ProgramPlanBudgetDto;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramChange;
import com.chonnam.clu.program.models.ProgramPlanBudget;
import com.chonnam.clu.utils.SearchParam;

public interface ProgramPlanBudgetService {
	
	public ProgramPlanBudgetDto insert(ProgramPlanBudget programPlanBudget);
	public List<ProgramPlanBudgetDto> insertMulti(List<ProgramPlanBudget> programPlanBudgets);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public ProgramPlanBudgetDto getOneBySeq(Long seq);
	public List<ProgramPlanBudgetDto> getListByProgram(Long programSeq);	
	public ProgramPlanBudgetDto getOneById(String id);
	public ProgramPlanBudgetDto update(ProgramPlanBudget programPlanBudget);
	public ProgramPlanBudgetDto update(String id, ProgramPlanBudget programPlanBudget);
	public void deleteByProgram(Long programSeq);
	public void delete(List<Long> seqList);
	public List<ProgramChangeVO.Budget> findByProgram(Program program);

}
