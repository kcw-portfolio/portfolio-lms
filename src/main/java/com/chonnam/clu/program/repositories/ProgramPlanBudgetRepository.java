package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.ProgramPlanBudget;
import com.chonnam.clu.program.repositories.custom.ProgramPlanBudgetRepositoryCustom;

public interface ProgramPlanBudgetRepository extends JpaRepository<ProgramPlanBudget, Long>, ProgramPlanBudgetRepositoryCustom, CustomRepository<ProgramPlanBudget, Long> {

	
	public ProgramPlanBudget findById(String id);
	
	public ProgramPlanBudget findByName(String name);

	@Query(" select ppb from ProgramPlanBudget ppb where ppb.program.seq =:programSeq  and ppb.useClass=1  order by ppb.seq ")
	public List<ProgramPlanBudget> findByProgram(@Param("programSeq") Long programSeq);
	
	// 프로그램 계획 소요 예산  프로그램별 삭제
	@Transactional
	@Modifying
	//@Query(" update ProgramPlanBudget ppb set ppb.useClass=0 where ppb.seq in :seqList ")
	@Query(" delete ProgramPlanBudget ppb where ppb.program.seq =:programSeq ")
	public void deleteByProgram(@Param("programSeq") Long programSeq);
	
	// 프로그램 계획 소요 예산  개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	//@Query(" update ProgramPlanBudget ppb set ppb.useClass=0 where ppb.seq in :seqList ")
	@Query(" delete ProgramPlanBudget ppb where ppb.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
}
