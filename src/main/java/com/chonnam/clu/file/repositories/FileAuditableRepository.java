package com.chonnam.clu.file.repositories;

import com.chonnam.clu.file.models.FileAuditable;

import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface FileAuditableRepository<T extends FileAuditable> extends FileAuditableCustomRepository<T> {
    public T findByKey(String key);
    void deleteByKey(String key);
}
