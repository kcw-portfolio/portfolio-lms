package com.chonnam.clu.file.services;

import com.chonnam.clu.file.models.FileAuditable;

import java.util.List;

public interface ProgramReportFileService <T extends FileAuditable > extends FileAuditableService<T> {
    public void delete(List<Long> seqList);

}


