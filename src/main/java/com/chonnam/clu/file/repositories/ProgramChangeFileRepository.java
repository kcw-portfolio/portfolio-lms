package com.chonnam.clu.file.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.file.models.ProgramChangeFile;
import com.chonnam.clu.program.models.ProgramChange;
import com.chonnam.clu.program.repositories.CustomRepository;

public interface ProgramChangeFileRepository extends JpaRepository<ProgramChangeFile, Long>
		,FileAuditableRepository<ProgramChangeFile>, CustomRepository<ProgramChangeFile,Long>{

    
	ProgramChangeFile findBySeq(Long seq);
	
	@Transactional
	@Modifying
	@Query(" delete ProgramChangeFile pcf where pcf.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
	// 프로그램 계획서  파일 자료-개별 삭제
	@Transactional
	@Modifying
	@Query(" delete ProgramChangeFile pcf where pcf.seq =:seq ")
	public void delete(@Param("seq") Long seq);
	
	public List<ProgramChangeFile> findByProgramChange(ProgramChange programChange);
	
	
}
