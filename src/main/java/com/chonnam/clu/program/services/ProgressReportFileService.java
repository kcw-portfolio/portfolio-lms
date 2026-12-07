package com.chonnam.clu.program.services;

import com.chonnam.clu.file.models.FileAuditable;
import com.chonnam.clu.file.services.FileAuditableService;

import java.util.List;

public interface ProgressReportFileService<T extends FileAuditable > extends FileAuditableService<T> {
    public void delete(List<Long> seqList);
}


