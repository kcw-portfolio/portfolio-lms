package com.chonnam.clu.file.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.file.models.ProgramOnlineFile;
import com.chonnam.clu.program.repositories.CustomRepository;

public interface ProgramOnlineFileRepository extends FileAuditableRepository<ProgramOnlineFile>
        , JpaRepository<ProgramOnlineFile, Long>, CustomRepository<ProgramOnlineFile, Long> {
	
	public ProgramOnlineFile findBySeq(Long seq);
	
	// 프로그램 온라인 신청  파일 자료-List삭제
	@Transactional
	@Modifying
	@Query(" delete ProgramOnlineFile pof where pof.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
	// 프로그램 온라인신청  파일 자료-개별 삭제
	@Transactional
	@Modifying
	@Query(" delete ProgramOnlineFile pof where pof.seq =:seq ")
	public void delete(@Param("seq") Long seq);
	
}
