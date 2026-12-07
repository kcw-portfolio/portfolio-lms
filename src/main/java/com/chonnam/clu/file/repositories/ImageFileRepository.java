package com.chonnam.clu.file.repositories;

import com.chonnam.clu.file.models.ImageFile;
import com.chonnam.clu.program.repositories.CustomRepository;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageFileRepository extends CustomRepository<ImageFile, Long>, JpaRepository<ImageFile, Long> {
}
