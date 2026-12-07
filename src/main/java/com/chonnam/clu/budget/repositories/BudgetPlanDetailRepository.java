package com.chonnam.clu.budget.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.budget.models.BudgetPlanDetail;
import com.chonnam.clu.budget.repositories.custom.BudgetPlanDetailRepositoryCustom;
import com.chonnam.clu.program.repositories.CustomRepository;

public interface BudgetPlanDetailRepository extends JpaRepository<BudgetPlanDetail, Long>, BudgetPlanDetailRepositoryCustom, CustomRepository<BudgetPlanDetail, Long> {
		
	public BudgetPlanDetail findBySeq(Long Seq);
	
	// 총사업비 지급 신청별 총사업비 지급 신청 상세 목록  
	@Query(" select bpd from BudgetPlanDetail bpd where bpd.budgetPlan.seq =:budgetPlanSeq and bpd.useClass=1  order by bpd.seq ")
	public List<BudgetPlanDetail> findByBudgetPlan(@Param("budgetPlanSeq") Long budgetPlanSeq);

	// 총사업비 지급 차년도, 대학, 트랙별 총사업비 지급 신청 상세 목록
	@Query(" select bpd " 
	        + " from BudgetPlanDetail bpd " 
	        + " where bpd.budgetPlan.annual.seq =:annualSeq "
			+ " and bpd.budgetPlan.university.seq =:universitySeq " 
	        + " and bpd.budgetPlan.course.seq =:courseSeq "
	        + " and (:award is null or bpd.classification = :award) "
			+ " and (:useClass is null or bpd.useClass = :useClass) " 
			+ " order by bpd.seq ")
	public List<BudgetPlanDetail> findByProgramInsert(@Param("annualSeq") Long annualSeq,
			@Param("universitySeq") Long universitySeq, @Param("courseSeq") Long courseSeq, @Param("award") Integer award, @Param("useClass") Integer useClass);

	//seq 가  null이 아닌경우는 자신을 제외한 데이터 에서 검색한다.
	@Query(" select count(bpd) > 0 " 
	        + " from BudgetPlanDetail bpd " 
	        + " where bpd.budgetPlan.annual.seq =:annualSeq "
			+ " and bpd.budgetPlan.university.seq =:universitySeq " 
	        + " and bpd.budgetPlan.course.seq =:courseSeq "
	        + " and bpd.programBudget.seq =:programBudgetSeq "
	        + " and (:seq is null or bpd.seq <> :seq) "
	        + "  ")
	public Boolean existsBudgetPlanDetail(@Param("seq") Long seq, @Param("annualSeq") Long annualSeq,
			@Param("universitySeq") Long universitySeq, @Param("courseSeq") Long courseSeq, @Param("programBudgetSeq") Long programBudgetSeq);
	
	@Query(" select count(bpd) > 0 " 
	        + " from BudgetPlanDetail bpd " 
	        + " where bpd.budgetPlan.annual.seq =:annualSeq "
			+ " and bpd.budgetPlan.university.seq =:universitySeq " 
	        + " and bpd.budgetPlan.course.seq =:courseSeq "
	        + " and (:award is null or bpd.classification = :award) ")
	public Boolean existsBudgetPlanAwardDetail(@Param("annualSeq") Long annualSeq,
			@Param("universitySeq") Long universitySeq, @Param("courseSeq") Long courseSeq, @Param("award") Integer award);

	@Query(" select bpd " 
	        + " from BudgetPlanDetail bpd " 
	        + " where bpd.budgetPlan.annual.seq =:annualSeq "
			+ " and bpd.budgetPlan.university.seq =:universitySeq " 
	        + " and bpd.budgetPlan.course.seq =:courseSeq "
	        + " and (:award is null or bpd.classification = :award) ")
	public BudgetPlanDetail findBudgetPlanDetailByMultiInfo(@Param("annualSeq") Long annualSeq,
			@Param("universitySeq") Long universitySeq, @Param("courseSeq") Long courseSeq, @Param("award") Integer award);

//	@Query(" select bpd " 
//	        + " from BudgetPlanDetail bpd  " 
//	        + "    , Program p  "
//	        + " where bpd.budgetPlan.seq =p.seq "
//	        + " and bp.program.seq =:programSeq "
//	        + " and (:award is null or bpd.classification = :award) ")
//	public BudgetPlanDetail findBudgetPlanDetailByProgram(@Param("programSeq") Long programSeq, @Param("award") Integer award);

	
	// 총사업비 지급 신청서 상세 - 총사업비 지급 신청서별 삭제
	@Transactional
	@Modifying
	@Query(" delete BudgetPlanDetail bpd where bpd.budgetPlan.seq =:budgetPlanSeq ")
	public void deleteByBudgetPlan(@Param("budgetPlanSeq") Long budgetPlanSeq);
	
	// 총사업비 지급 신청 상세  개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete BudgetPlanDetail bpd where bpd.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

}

