package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.CommonCodeDto;
import com.chonnam.clu.program.dto.ProgramApplyHopeProgramDto;
import com.chonnam.clu.program.models.ProgramApplyHopeProgram;
import com.chonnam.clu.utils.SearchParam;

public interface ProgramApplyHopeProgramService {
	
	public ProgramApplyHopeProgramDto insert(ProgramApplyHopeProgram programApplyHopeProgram);
	public List<ProgramApplyHopeProgramDto> insertMultiByProgramApply(Long programApplySeq, List<ProgramApplyHopeProgram> programApplyHopePrograms);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public List<ProgramApplyHopeProgramDto> findAllByProgramApplySeqOri(Long programApplySeq);
	public List<CommonCodeDto> findAllByProgramApplySeq(Long programApplySeq);
	public ProgramApplyHopeProgramDto getOneBySeq(Long seq);
	public ProgramApplyHopeProgramDto update(ProgramApplyHopeProgram programApplyHopeProgram);
	public ProgramApplyHopeProgramDto update(Long seq, ProgramApplyHopeProgram programApplyHopeProgram);
	public void delete(List<Long> seqList);
	public void deleteByProgramApply(List<Long> programApplySeqList);


}
