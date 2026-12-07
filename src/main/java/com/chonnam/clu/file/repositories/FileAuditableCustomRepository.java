package com.chonnam.clu.file.repositories;

import com.chonnam.clu.file.models.FileAuditable;
import com.chonnam.clu.utils.SearchParam;

public interface FileAuditableCustomRepository<T extends FileAuditable> {
    public <U> U findAll(SearchParam searchParam, Long boardSeq, Class<T> fileAuditableExtendsClass);
}
