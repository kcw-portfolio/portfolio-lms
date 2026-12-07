package com.chonnam.clu.file.services;

import java.util.List;

import com.chonnam.clu.file.models.FileAuditable;
import com.chonnam.clu.file.models.ProgramChangeFile;
import com.chonnam.clu.program.models.ProgramChange;

public interface ProgramChangeFileService <T extends FileAuditable> extends FileAuditableService<T> {
	public void delete(List<Long> seqList);
	public List<ProgramChangeFile> saveAll(List<ProgramChangeFile> files);
	List<ProgramChangeFile> findByProgramChange(ProgramChange programChange);
}
