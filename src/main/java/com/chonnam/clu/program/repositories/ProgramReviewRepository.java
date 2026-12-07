package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.ProgramReview;
import com.chonnam.clu.program.repositories.custom.ProgramReviewRepositoryCustom;

public interface ProgramReviewRepository extends JpaRepository<ProgramReview, Long>, ProgramReviewRepositoryCustom, CustomRepository<ProgramReview, Long>, JpaSpecificationExecutor<ProgramReview> {

	
	public ProgramReview findBySeq(Long id);
	
	// 프로그램 활동 수기  개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query("  delete from ProgramReview pr where pr.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);


	@Query(" select pr from ProgramReview pr where pr.programApply.seq = :seq")
	public ProgramReview getByProgramApplySeq(@Param("seq") Long seq);

	@Query(" select pr from ProgramReview pr where pr.programApply.seq = :seq")
	public List<ProgramReview> getByProgramApplySeqs(@Param("seq") Long seq);

	@Query(" select pr from ProgramReview pr where pr.programApply.program.seq=:seq")
	public List<ProgramReview> getByProgramSeq(final Long seq);

	//kcw
	@Query(" select pr from ProgramReview pr where pr.seq = :seq")
	public List<ProgramReview> getByProgramlistProgramSeqs(Long seq);

	
	
}
