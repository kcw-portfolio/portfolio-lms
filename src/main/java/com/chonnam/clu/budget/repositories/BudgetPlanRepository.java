package com.chonnam.clu.budget.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.budget.models.BudgetPlan;
import com.chonnam.clu.budget.repositories.custom.BudgetPlanRepositoryCustom;
import com.chonnam.clu.program.repositories.CustomRepository;

public interface BudgetPlanRepository extends JpaRepository<BudgetPlan, Long>, BudgetPlanRepositoryCustom, CustomRepository<BudgetPlan, Long> {
	
	public BudgetPlan findBySeq(Long seq);
	
	public BudgetPlan findByName(String name);
	
	// 총사업비 지급 신청  개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	//@Query(" update BudgetPlan bp set bp.useClass=0 where bp.seq in :seqList ")
	@Query(" delete BudgetPlan bp where bp.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

	//seq 가  null이 아닌경우는 자신을 제외한 데이터 에서 검색한다.
	@Query(" select count(bp) > 0 " 
	        + " from BudgetPlan bp " 
	        + " where bp.annual.seq =:annualSeq "
			+ " and bp.university.seq =:universitySeq " 
	        + " and bp.course.seq =:courseSeq "
	        + " and (:seq is null or bp.seq <> :seq) "
	        + " ")
	public Boolean existsBudgetPlan(@Param("seq") Long seq, @Param("annualSeq") Long annualSeq,
			@Param("universitySeq") Long universitySeq, @Param("courseSeq") Long courseSeq);


}
