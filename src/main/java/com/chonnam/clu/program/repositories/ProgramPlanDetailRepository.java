package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramPlanDetail;
import com.chonnam.clu.program.repositories.custom.ProgramPlanDetailRepositoryCustom;

public interface ProgramPlanDetailRepository extends JpaRepository<ProgramPlanDetail, Long>, ProgramPlanDetailRepositoryCustom, CustomRepository<ProgramPlanDetail, Long> {

	@Query(" select ppb from ProgramPlanDetail ppb where ppb.seq =:seq ")	
	public ProgramPlanDetail findBySeq(Long seq);
	
	public ProgramPlanDetail findById(String id);
	
	public ProgramPlanDetail findByName(String name);

	@Query(" select ppb from ProgramPlanDetail ppb where ppb.program.seq =:programSeq  and ppb.useClass=1  order by ppb.seq ")
	public List<ProgramPlanDetail> findByProgram(@Param("programSeq") Long programSeq);
	
	// 프로그램 계획 세부프로그램   프로그램별 삭제
	@Transactional
	@Modifying
	//@Query(" update ProgramPlanDetail ppb set ppb.useClass=0 where ppb.seq in :seqList ")
	@Query(" delete ProgramPlanDetail ppb where ppb.program.seq =:programSeq ")
	public void deleteByProgram(@Param("programSeq") Long programSeq);
	
	// 프로그램 계획 세부프로그램   개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	//@Query(" update ProgramPlanDetail ppb set ppb.useClass=0 where ppb.seq in :seqList ")
	@Query(" delete ProgramPlanDetail ppb where ppb.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
	public ProgramPlanDetail findByProgram(Program program);
	
}
