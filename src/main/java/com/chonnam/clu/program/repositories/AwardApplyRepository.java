package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.AwardApply;
import com.chonnam.clu.program.repositories.custom.AwardApplyRepositoryCustom;

public interface AwardApplyRepository extends JpaRepository<AwardApply, Long>, AwardApplyRepositoryCustom , CustomRepository<AwardApply, Long> {

	// 장학금 신청서  개별 조회
	public AwardApply findBySeq(Long seq);
	
	// 장학금 신청서  조회 -프로그램별 조회
	@Query(" select aa from AwardApply aa where aa.program.seq =:programSeq  and aa.useClass=1  order by aa.seq ")
	public List<AwardApply> findByProgram(@Param("programSeq") Long programSeq);

	//프로그램 존재 여부 체크
	@Query(" select count(aa) > 0 " 
	        + " from AwardApply aa " 
	        + " where aa.program.seq =:programSeq "
	        + " and (:seq is null or aa.seq <> :seq) "
			+ "  ")
	public Boolean existsAwardApply(@Param("seq") Long seq, @Param("programSeq") Long programSeq);

	// 장학금 신청서 개별, 다중 삭제 (삭제여부)
	/*
	@Transactional
	@Modifying
	@Query(" delete AwardApply aa where aa.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	*/

}
