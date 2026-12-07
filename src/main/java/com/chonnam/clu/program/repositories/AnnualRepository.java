package com.chonnam.clu.program.repositories;

import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.repositories.custom.AnnualRepositoryCustom;

public interface AnnualRepository extends JpaRepository<Annual, Long>, AnnualRepositoryCustom , CustomRepository<Annual, Long> {

	public Annual findBySeq(Long seq);
	
	public Annual findById(String id);
	// 연차관리 개별 조회
	public Annual findByName(String name);
	
	// 기간 조건 검색 개별 조회-햔재 날짜
	@Query(" select a from Annual a where a.startDate <=:currentDate and a.endDate >=:currentDate ")
	public Annual findByCurrentDate(Date currentDate);
	
	// 연차관리 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete Annual a where a.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

}
