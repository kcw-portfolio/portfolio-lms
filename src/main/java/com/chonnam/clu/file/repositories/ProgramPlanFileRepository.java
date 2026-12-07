package com.chonnam.clu.file.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.file.models.ProgramPlanFile;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.repositories.CustomRepository;

public interface ProgramPlanFileRepository extends FileAuditableRepository<ProgramPlanFile>
        , JpaRepository<ProgramPlanFile, Long>, CustomRepository<ProgramPlanFile, Long> {
	
	public ProgramPlanFile findBySeq(Long seq);
	
	// 프로그램 계획서  파일 자료-List삭제
	@Transactional
	@Modifying
	@Query(" delete ProgramPlanFile ppf where ppf.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
	// 프로그램 계획서  파일 자료-개별 삭제
	@Transactional
	@Modifying
	@Query(" delete ProgramPlanFile ppf where ppf.seq =:seq ")
	public void delete(@Param("seq") Long seq);
	
	public List<ProgramPlanFile> findByProgram(Program program);
}
