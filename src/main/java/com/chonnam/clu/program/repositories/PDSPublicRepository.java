package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.PDSPublic;
import com.chonnam.clu.program.repositories.custom.PDSPublicRepositoryCustom;

public interface PDSPublicRepository extends JpaRepository<PDSPublic, Long>, PDSPublicRepositoryCustom , CustomRepository<PDSPublic, Long>, JpaSpecificationExecutor<PDSPublic> {


	public PDSPublic findBySeq(Long seq);
	
	
	public PDSPublic findById(String id);

	// 공개 자료실 개별 삭제
	@Transactional
	@Modifying
	@Query(" delete PDSPublic p where p.seq =:seq ")
	public void delete(@Param("seq") Long seq);
	
	// 공지사항 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete PDSPublic n where n.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

}
