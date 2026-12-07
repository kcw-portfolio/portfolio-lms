package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.PDSPrivate;
import com.chonnam.clu.program.repositories.custom.PDSPrivateRepositoryCustom;

public interface PDSPrivateRepository extends JpaRepository<PDSPrivate, Long>, PDSPrivateRepositoryCustom , CustomRepository<PDSPrivate, Long>, JpaSpecificationExecutor<PDSPrivate> {


	public PDSPrivate findBySeq(Long seq);
	
	public PDSPrivate findById(String id);

	// 비공개 자료실 개별 삭제
	@Transactional
	@Modifying
	@Query(" delete PDSPrivate p where p.seq =:seq ")
	public void delete(@Param("seq") Long seq);
		
	// 비공개 자료실 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete PDSPrivate p where p.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);	

}
