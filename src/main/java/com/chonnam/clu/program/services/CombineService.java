package com.chonnam.clu.program.services;

import javax.transaction.Transactional;

import com.chonnam.clu.program.dto.ProgramChangeVO;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramChange;

public interface CombineService {
	
	@Transactional
	public boolean update(ProgramChangeVO.History history, Program program, ProgramChange programChange);
	
	public ProgramChangeVO makeHistoryData(Program program);

	
	@Transactional
	public boolean updateFiles(Program program,ProgramChange programChange);
}
