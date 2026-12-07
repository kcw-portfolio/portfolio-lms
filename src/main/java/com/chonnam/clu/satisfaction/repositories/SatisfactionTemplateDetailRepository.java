package com.chonnam.clu.satisfaction.repositories;

import com.chonnam.clu.program.repositories.CustomRepository;
import com.chonnam.clu.satisfaction.models.SatisfactionTemplateDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;


public interface SatisfactionTemplateDetailRepository extends CustomRepository<SatisfactionTemplateDetail, Long>,
        JpaRepository<SatisfactionTemplateDetail, Long>, JpaSpecificationExecutor<SatisfactionTemplateDetail> {
    SatisfactionTemplateDetail findBySeq(Long seq);
}
