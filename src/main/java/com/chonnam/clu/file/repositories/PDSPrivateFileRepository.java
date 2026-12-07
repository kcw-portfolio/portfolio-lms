package com.chonnam.clu.file.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.file.models.PDSPrivateFile;
import com.chonnam.clu.file.models.PDSPublicFile;
import com.chonnam.clu.program.repositories.CustomRepository;

public interface PDSPrivateFileRepository extends FileAuditableRepository<PDSPrivateFile>
        , JpaRepository<PDSPrivateFile, Long>, CustomRepository<PDSPrivateFile, Long> {
	
	public PDSPrivateFile findBySeq(Long seq);
	
	// 비공개자료실  파일 자료-List삭제
	@Transactional
	@Modifying
	@Query(" delete PDSPrivateFile ppf where ppf.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
	// 비공개자료실  파일 자료-개별 삭제
	@Transactional
	@Modifying
	@Query(" delete PDSPrivateFile ppf where ppf.seq =:seq ")
	public void delete(@Param("seq") Long seq);
}
