package com.chonnam.clu.file.services;

import java.util.List;

import com.chonnam.clu.file.models.FileAuditable;

public interface AwardApplyFileService<T extends FileAuditable> extends FileAuditableService<T> {
	
	public void delete(List<Long> seqList);
}
