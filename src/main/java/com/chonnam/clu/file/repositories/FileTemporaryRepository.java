package com.chonnam.clu.file.repositories;

import com.chonnam.clu.file.models.FileTemporary;
import com.chonnam.clu.program.repositories.CustomRepository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FileTemporaryRepository extends CustomRepository<FileTemporary, Long>, JpaRepository<FileTemporary, Long> {
    public FileTemporary findByKey(String key);
}
