package com.chonnam.clu.program.repositories;

import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.Function;
import com.chonnam.clu.program.repositories.custom.FunctionRepositoryCustom;

public interface FunctionRepository extends JpaRepository<Function, Long>, FunctionRepositoryCustom , CustomRepository<Function, Long> {

	public Function findBySeq(Long seq);
	
	public Function findById(String id);
	// 프로그램 기능 개별 조회
	public Function findByName(String name);
		
	// 프로그램 기능 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete Function a where a.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

}
