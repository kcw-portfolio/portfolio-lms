package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.chonnam.clu.budget.models.BudgetPlanDetail;
import com.chonnam.clu.program.dto.ProgramChangeDto;
import com.chonnam.clu.program.dto.ProgramChangeVO;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramChange;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.exception.AlreadyExistsException;

public interface ProgramChangeService {

	public ProgramChangeDto insert(ProgramChange programChange);

	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);

	public ProgramChangeDto getOneBySeq(Long seq);

//	public List<ProgramChangeDto> getListByDepartment(Long departmentSeq);	
	public ProgramChangeDto getOneById(String id);

	public ProgramChangeDto update(ProgramChange programChange);

	public ProgramChangeDto update(String id, ProgramChange programChange);

	public void delete(List<Long> seqList);

	public Integer findNextDegreeByProgram(Program program);

	public List<ProgramChangeVO> findCompareList(List<Long> seq);

	public List<ProgramChangeDto.SubList> findByProgram(Program program);
	
	public boolean changeStatus(Long seq);
	
	public boolean existsChangeProcessingProgram(Program program);
	
	public ProgramChangeDto notExistsProcessingProgramThenSave(Program program,ProgramChange programChange) throws AlreadyExistsException;
	
	public Optional<ProgramChange> findById(Long seq);
	
	public void appendProgramContent(ProgramChangeVO vo);
	
	public void statusChange(Long seq);
	
	public ProgramChangeDto findTop1Dto();
	
	public ProgramChange findTop1origin();
	
	public ProgramChange findTop1ByProgramByOrderBySeqDesc(Program program);
	
	public void delete(ProgramChange programChange);
	
	public ProgramChangeVO findRecentDataByProgram(Long programSeq);
	
	public ProgramChangeVO findRecentDataNotFirstDegree(Long programSeq);
	
	public void appendBudgetPlanDetail(ProgramChangeVO vo);
	
}


