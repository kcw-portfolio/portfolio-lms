package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.System;

public interface SystemRepository extends JpaRepository<System, Long>, CustomRepository<System, Long> {

	public System findBySeq(Long seq);
	
	// 시스템 정보 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete System s where s.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

}
