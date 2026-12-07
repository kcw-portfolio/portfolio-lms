package com.chonnam.clu.file.services;

import java.util.List;

import com.chonnam.clu.file.models.FileAuditable;
import com.chonnam.clu.file.models.ProgramChangeFile;
import com.chonnam.clu.file.models.ProgramPlanFile;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramChange;

public interface ProgramPlanFileService<T extends FileAuditable> extends FileAuditableService<T> {
	public void delete(List<Long> seqList);
	
	public List<ProgramChangeFile> move(Program program,ProgramChange programChange);
	
	public List<ProgramPlanFile> findByProgram(Program program);
	
	public List<ProgramPlanFile> saveAll(List<ProgramPlanFile> saveFiles);
	
}
