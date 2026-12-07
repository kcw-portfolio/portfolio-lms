package com.chonnam.clu.program.services;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.ProgramDto;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.utils.SearchParam;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

public interface ProgramService {
	
	public ProgramDto insert(Program program);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public <T> T findAllOnline(SearchParam searchParam, Map<String, String> parameters);
	//public List<Program> findProgramProgramsForDashboard(Integer count);
	public List<ProgramDto> findProgramsForDashboardByCourse(Long trackSeq, Integer count);
	public <T> ResponseEntity<?> findProgramCountsForDashboardByLogin(Staff staff);
	public List<ProgramDto> findProgramCountsForDashboardByCourse(Long trackSeq, Integer count);
	public ProgramDto getOneBySeq(Long seq);
	public ProgramDto getOneById(String id);
	public ProgramDto findByProgramCode(String programCode);
	public void updateStatus(Date currentDate);
	public void updateStatus(Long programSeq, Integer oriStatus, Integer changeStatus, Date currentDate);
	public ProgramDto update(Program program, Integer statusCode);
	public ProgramDto update(String id, Program program);
	public ProgramDto updateSatisfaction(Program program);
	public void delete(Long seq, Staff staff);
	public Long checkDeletable(Long seq);
	public List<ProgramDto> findAllByStudentSeqAndSatisfaction(Long studentSeq);
	//public String getProgramStatus(Integer statusCode, Integer inType, Integer outType);
	public List<ProgramDto> findByAnnualSeqAndProgramStatus(Long annualSeq,int programStatus);
	public List<ProgramDto> findByAnnualSeq(Long annualSeq);
	public Map<String, Object> findByUniversityNameOrCourseNameOrProgramName(Specification<Program> programSpecification, Pageable pageable);
	public Program findById(Long seq);
	public Program updateStatus(Program program);
	public Program save(Program program);
}
