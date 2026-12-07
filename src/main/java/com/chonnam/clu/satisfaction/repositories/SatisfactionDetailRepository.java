package com.chonnam.clu.satisfaction.repositories;

import com.chonnam.clu.program.repositories.CustomRepository;
import com.chonnam.clu.satisfaction.models.SatisfactionDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SatisfactionDetailRepository extends CustomRepository<SatisfactionDetail, Long>,
        JpaRepository<SatisfactionDetail, Long> {
}
