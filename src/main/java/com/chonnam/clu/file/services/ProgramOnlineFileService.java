package com.chonnam.clu.file.services;

import java.util.List;

import com.chonnam.clu.file.models.FileAuditable;

public interface ProgramOnlineFileService<T extends FileAuditable> extends FileAuditableService<T> {
	public void delete(List<Long> seqList);
}
