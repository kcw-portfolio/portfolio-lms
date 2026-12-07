package com.chonnam.clu.file.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.file.models.PDSPublicFile;
import com.chonnam.clu.program.repositories.CustomRepository;

public interface PDSPublicFileRepository extends FileAuditableRepository<PDSPublicFile>
        , JpaRepository<PDSPublicFile, Long>, CustomRepository<PDSPublicFile, Long> {
	
	public PDSPublicFile findBySeq(Long seq);
	
	// 공개자료실  파일 자료-List삭제
	@Transactional
	@Modifying
	@Query(" delete PDSPublicFile ppf where ppf.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
	// 공개자료실  파일 자료-개별 삭제
	@Transactional
	@Modifying
	@Query(" delete PDSPublicFile ppf where ppf.seq =:seq ")
	public void delete(@Param("seq") Long seq);
}
