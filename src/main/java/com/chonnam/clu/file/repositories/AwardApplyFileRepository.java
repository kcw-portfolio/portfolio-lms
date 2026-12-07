package com.chonnam.clu.file.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.file.models.AwardApplyFile;
import com.chonnam.clu.program.repositories.CustomRepository;

public interface AwardApplyFileRepository extends FileAuditableRepository<AwardApplyFile>
        , JpaRepository<AwardApplyFile, Long>, CustomRepository<AwardApplyFile, Long> {
	
	public AwardApplyFile findBySeq(Long seq);
	
	// 공지사항  파일 자료-List삭제
	@Transactional
	@Modifying
	@Query(" delete AwardApplyFile nf where nf.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
	// 공지사항  파일 자료-개별 삭제
	@Transactional
	@Modifying
	@Query(" delete AwardApplyFile nf where nf.seq =:seq ")
	public void delete(@Param("seq") Long seq);
}
