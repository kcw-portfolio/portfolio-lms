package com.chonnam.clu.program.repositories;

import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import com.chonnam.clu.program.models.Annual;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramCount;
import com.chonnam.clu.program.repositories.custom.ProgramRepositoryCustom;

public interface ProgramRepository extends JpaRepository<Program, Long>, ProgramRepositoryCustom , CustomRepository<Program, Long>, JpaSpecificationExecutor<Program> {

	
	public Program findById(String id);
	// 프로그램 개별 조회
	public Program findByName(String name);

	public Program findBySeq(Long seq);

	@Query(" select p from Program p where p.programCode =:programCode ")	
	public Program findByProgramCode(String programCode);

	//대학+트랙의 일자별 순서 조회(프로그램 상 정보는 제외함)
	@Query(" select max(receiptDateSeq) " 
	        + " from Program p " 
			+ " where p.university.seq =:universitySeq "
			+ " and p.course.seq =:courseSeq " 
			//+ " and p.programParent.seq =:programParentSeq "			
			+ " and receiptDate >= :currentDateStart "
			+ " and receiptDate < :currentDateEnd ")
	public Integer findReceiptDateSeq(@Param("universitySeq") Long universitySeq, @Param("courseSeq") Long courseSeq,
			@Param("currentDateStart") Date currentDateStart,
			@Param("currentDateEnd") Date currentDateEnd);
	
	//프로그램 상태별 count
	@Query(value=" select  " +
		   "        COALESCE(SUM(CASE WHEN p.program_status = 0 then 1 else 0 end),0) advanceApply " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 1 then 1 else 0 end),0) deadline " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 2 then 1 else 0 end),0) apply " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 3 then 1 else 0 end),0) approveOk " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 4 then 1 else 0 end),0) approveNokay " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 5 then 1 else 0 end),0) receiptOk " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 6 then 1 else 0 end),0) receiptNokay " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 7 then 1 else 0 end),0) cancelApply " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 8 then 1 else 0 end),0) cancelApproveOk " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 9 then 1 else 0 end),0) cancelApproveNokay " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 10 then 1 else 0 end),0) cancelReceiptOk " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 11 then 1 else 0 end),0) cancelReceiptNokay " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 12 then 1 else 0 end),0) processing " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 14 then 1 else 0 end),0) terminate " +
		   " from program p "
		   , nativeQuery=true)
	public List<Long[]> findProgramCountsForDashboardByLogin();
	
	//프로그램 상태별 count - 대학조건
	@Query(value=" select  " +
		   "        COALESCE(SUM(CASE WHEN p.program_status = 0 then 1 else 0 end),0) advanceApply " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 1 then 1 else 0 end),0) deadline " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 2 then 1 else 0 end),0) apply " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 3 then 1 else 0 end),0) approveOk " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 4 then 1 else 0 end),0) approveNokay " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 5 then 1 else 0 end),0) receiptOk " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 6 then 1 else 0 end),0) receiptNokay " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 7 then 1 else 0 end),0) cancelApply " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 8 then 1 else 0 end),0) cancelApproveOk " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 9 then 1 else 0 end),0) cancelApproveNokay " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 10 then 1 else 0 end),0) cancelReceiptOk " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 11 then 1 else 0 end),0) cancelReceiptNokay " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 12 then 1 else 0 end),0) processing " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 14 then 1 else 0 end),0) terminate " +
		   " from program p " +
		   " where p.university_seq =:universitySeq " 
		   , nativeQuery=true)
	public List<Long[]> findProgramCountsForDashboardByLogin(@Param("universitySeq") Long universitySeq);
	
	//프로그램 상태별 count - 대학 + 트랙 조건
	@Query(value=" select  " +
		   "        COALESCE(SUM(CASE WHEN p.program_status = 0 then 1 else 0 end),0) advanceApply " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 1 then 1 else 0 end),0) deadline " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 2 then 1 else 0 end),0) apply " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 3 then 1 else 0 end),0) approveOk " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 4 then 1 else 0 end),0) approveNokay " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 5 then 1 else 0 end),0) receiptOk " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 6 then 1 else 0 end),0) receiptNokay " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 7 then 1 else 0 end),0) cancelApply " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 8 then 1 else 0 end),0) cancelApproveOk " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 9 then 1 else 0 end),0) cancelApproveNokay " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 10 then 1 else 0 end),0) cancelReceiptOk " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 11 then 1 else 0 end),0) cancelReceiptNokay " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 12 then 1 else 0 end),0) processing " +
		   "      , COALESCE(SUM(CASE WHEN p.program_status = 14 then 1 else 0 end),0) terminate " +
		   " from program p " +
		   " where p.university_seq =:universitySeq " +
		   " and p.course_seq =:courseSeq "
		   , nativeQuery=true)
	public List<Long[]> findProgramCountsForDashboardByLogin(@Param("universitySeq") Long universitySeq, @Param("courseSeq") Long courseSeq);

	// 프로그램 개별  삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete Program c where c.seq =:seq ")
	public Integer delete(@Param("seq") Long seq);
	
	// 프로그램 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete Program c where c.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

	// 온라인접수 중인 프로그램 사전모집종료일시 도달시 마감(1)으로 상태 변경 - 추후 수정 필요- 조건
	@Transactional
	@Modifying
	@Query(" update Program p set p.programStatus=1, p.updated=:currentDate  where p.programStatus = 0 and p.recruitEndDate <= :currentDate ")
	public void updateStatus(@Param("currentDate") Date currentDate);

	//프로그램의 상태 변경-접수상태/마감 상태 
	@Transactional
	@Modifying
	@Query(" update Program p set p.programStatus=:changeStatus, p.updated=:currentDate  where p.seq =:programSeq and p.programStatus =:oriStatus and p.recruitEndDate > :currentDate ")
	public void updateStatus(@Param("programSeq") Long programSeq, @Param("oriStatus") Integer oriStatus, @Param("changeStatus") Integer changeStatus, @Param("currentDate") Date currentDate);


	public List<Program> findByAnnualSeqAndProgramStatus(Long annualSeq,int programStatus);

	List<Program> findByAnnualSeq(Long annualSeq);

	boolean existsBySeqAndChangeStatusIn(Long seq,List<Integer> chageStatusList);
	
	
}
