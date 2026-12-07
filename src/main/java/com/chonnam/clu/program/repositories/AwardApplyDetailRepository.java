package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.AwardApplyDetail;
import com.chonnam.clu.program.repositories.custom.AwardApplyDetailRepositoryCustom;

public interface AwardApplyDetailRepository extends JpaRepository<AwardApplyDetail, Long>, AwardApplyDetailRepositoryCustom , CustomRepository<AwardApplyDetail, Long> {

	// 장학금 신청서 상세  개별 조회
	public AwardApplyDetail findBySeq(Long seq);
	
	// 장학금 신청서  상세 -  장학금 신청서별 조회
	@Query(" select aad from AwardApplyDetail aad where aad.awardApply.seq =:awardApplySeq  and aad.useClass=1  order by aad.seq ")
	public List<AwardApplyDetail> findByAwardApply(@Param("awardApplySeq") Long awardApplySeq);
	
	// 장학금 신청서  상세 장학금 신청서별 삭제
	@Transactional
	@Modifying
	@Query(" delete AwardApplyDetail aad where aad.awardApply.seq =:awardApplySeq ")
	public void deleteByAwardApply(@Param("awardApplySeq") Long awardApplySeq);
	
	// 장학금 신청서 상세   개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete AwardApplyDetail aad where aad.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

}
