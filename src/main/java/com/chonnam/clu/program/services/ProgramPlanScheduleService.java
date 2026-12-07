package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.ProgramChangeVO.Schedule;
import com.chonnam.clu.program.dto.ProgramPlanScheduleDto;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramPlanSchedule;
import com.chonnam.clu.utils.SearchParam;

public interface ProgramPlanScheduleService {
	
	public List<ProgramPlanScheduleDto> insertMulti(List<ProgramPlanSchedule> programPlanSchedules);
	public ProgramPlanScheduleDto insert(ProgramPlanSchedule programPlanSchedule);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public ProgramPlanScheduleDto getOneBySeq(Long seq);
	public List<ProgramPlanScheduleDto> getListByProgram(Long programPlanDetailSeq);	
	public ProgramPlanScheduleDto getOneById(String id);
	public ProgramPlanScheduleDto update(ProgramPlanSchedule programPlanSchedule);
	public ProgramPlanScheduleDto update(String id, ProgramPlanSchedule programPlanSchedule);
	public void deleteByProgramPlanDetailSeq(Long programPlanDetailSeq);
	public void deleteByProgramPlanDetailList(List<Long> programPlanDetailList);
	public void delete(List<Long> seqList);
	public List<Schedule> findByProgram(Program program);
	public List<ProgramPlanSchedule> findByProgramPlanDetail(Long seq); 
	
}
