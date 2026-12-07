package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.ProgramPlanBudgetDto;
import com.chonnam.clu.program.dto.ProgramPlanDetailDto;
import com.chonnam.clu.program.models.ProgramPlanBudget;
import com.chonnam.clu.program.models.ProgramPlanDetail;
import com.chonnam.clu.utils.SearchParam;

public interface ProgramPlanDetailService {
	
	public ProgramPlanDetailDto insert(ProgramPlanDetail programPlanDetail);
	public List<ProgramPlanDetailDto> insertMulti(List<ProgramPlanDetail> programPlanDetails);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public ProgramPlanDetailDto getOneBySeq(Long seq);
	public List<ProgramPlanDetailDto> getListByProgram(Long programSeq);	
	public ProgramPlanDetailDto getOneById(String id);
	public ProgramPlanDetailDto update(ProgramPlanDetail programPlanDetail);
	public ProgramPlanDetailDto update(String id, ProgramPlanDetail programPlanDetail);
	public void deleteByProgram(Long programSeq);
	public void delete(List<Long> seqList);
	public ProgramPlanDetailDto updateWithoutRefresh(ProgramPlanDetail programPlanDetail);

}
