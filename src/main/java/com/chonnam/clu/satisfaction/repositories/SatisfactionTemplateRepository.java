package com.chonnam.clu.satisfaction.repositories;

import com.chonnam.clu.program.repositories.CustomRepository;
import com.chonnam.clu.satisfaction.models.SatisfactionTemplate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SatisfactionTemplateRepository extends CustomRepository<SatisfactionTemplate, Long>,
        JpaRepository<SatisfactionTemplate, Long> {
    SatisfactionTemplate findBySeq(Long seq);
}
