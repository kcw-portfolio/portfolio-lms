package com.chonnam.clu.program.services;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.chonnam.clu.program.dto.ProgramApplyDto;
import com.chonnam.clu.program.dto.ProgramApplyTotalDto;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.StudentCount;
import com.chonnam.clu.utils.SearchParam;

public interface ProgramApplyService {
	
	public ProgramApplyDto insert(ProgramApply programApply);
	public List<ProgramApplyDto> insertMulti(Long programSeq, List<ProgramApply> programApplies);	
	public <T> T findAll(Long progrmaSeq, SearchParam searchParam, Map<String, String> parameters,Integer sstudentMode);
	public ProgramApplyDto getOneBySeq(Long seq);
	public List<ProgramApplyDto> getListByProgram(Long programSeq);	
	public List<ProgramApplyDto> getListByStudent(Long studentSeq);
	public ProgramApplyDto getProgramSeqAndStudentSeq(Long programSeq, Long studentSeq);
	public StudentCount getStudentCountByProgram(Long studentSeq);
	public ResponseEntity<?> updateCompletition(List<Long> seqList, Staff staff, Date completionDate);	
	public ProgramApplyDto update(ProgramApply programApply);
	public void delete(List<Long> seqList);
	public boolean satisfiedIsSubmitted(Long programSeq,Long studentSeq);
	public Map<String,Map<String,Map<String,List<ProgramApplyDto>>>> getAllBySpec(Specification<ProgramApply> specification, Pageable pageable);
	public Map<String,Object> getAllByPageAble(Pageable pageable,Long seq);
	public List<ProgramApply> saveAll(List<ProgramApply> programApplyList);
	public List<ProgramApply> findByProgram(Program program);
	public void deleteByProgram(Program program);
	public List<ProgramApply> findByProgramOne(Program program);
	public List<Long> findKeyListByProgram(Program program);
	public ProgramApplyTotalDto getListByStudentPage(Long studentSeq, SearchParam searchParam, Map<String, String> parameters);

}
