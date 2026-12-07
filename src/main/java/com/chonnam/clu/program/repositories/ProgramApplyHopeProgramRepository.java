package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.ProgramApplyHopeProgram;
import com.chonnam.clu.program.repositories.custom.ProgramApplyHopeProgramRepositoryCustom;

public interface ProgramApplyHopeProgramRepository extends JpaRepository<ProgramApplyHopeProgram, Long>, ProgramApplyHopeProgramRepositoryCustom , CustomRepository<ProgramApplyHopeProgram, Long> {
	
	// 프로그램 이수  - 학생 참여 희망  프로그램 
	@Query(" select pahp from ProgramApplyHopeProgram pahp where pahp.programApply.seq =:programApplySeq order by seq ")
	public List<ProgramApplyHopeProgram> findAllByProgramApplySeq(@Param("programApplySeq") Long programApplySeq);
		
	// 프로그램 이수  - 학생 참여 희망  프로그램 삭제
	@Transactional
	@Modifying
	@Query(" delete from ProgramApplyHopeProgram pahp where pahp.programApply.seq =:programApplySeq ")
	public void delete(@Param("programApplySeq") Long programApplySeq);

	// 프로그램 이수  - 학생 참여 희망 프로그램 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete ProgramApplyHopeProgram pahp where pahp.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);


	@Transactional
	@Modifying
	@Query(" delete ProgramApplyHopeProgram pahp where pahp.programApply.seq In :seqList")
	public void deleteByProgramApplyProgramSeq(@Param("seqList") List<Long> seqList);

}
