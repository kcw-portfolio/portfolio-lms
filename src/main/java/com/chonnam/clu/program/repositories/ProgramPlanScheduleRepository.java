package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramPlanSchedule;
import com.chonnam.clu.program.repositories.custom.ProgramPlanScheduleRepositoryCustom;

public interface ProgramPlanScheduleRepository extends JpaRepository<ProgramPlanSchedule, Long>, ProgramPlanScheduleRepositoryCustom, CustomRepository<ProgramPlanSchedule, Long> {

	
	public ProgramPlanSchedule findById(String id);
	
	public ProgramPlanSchedule findByName(String name);

	@Query(" select pps from ProgramPlanSchedule pps where pps.programPlanDetail.seq =:programPlanDetailSeq  and pps.useClass=1  order by pps.seq ")
	public List<ProgramPlanSchedule> findByProgram(@Param("programPlanDetailSeq") Long programPlanDetailSeq);
	
	// 프로그램 계획 일정  프로그램 세부일정 별삭제
	@Transactional
	@Modifying
	@Query(" delete ProgramPlanSchedule pps where pps.programPlanDetail.seq =:programPlanDetailSeq ")
	public void deleteByProgramPlanDetailSeq(@Param("programPlanDetailSeq") Long programPlanDetailSeq);
	
	// 프로그램 계획 일정  프로그램 세부일정 List별삭제
	@Transactional
	@Modifying
	@Query(" delete ProgramPlanSchedule pps where pps.programPlanDetail.seq in :programPlanDetailList ")
	public void deleteByProgramPlanDetailList(@Param("programPlanDetailList") List<Long> programPlanDetailList);
		
	// 프로그램 계획 일정  프로그램 세부일정 별  개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	//@Query(" update ProgramPlanSchedule pps set pps.useClass=0 where pps.seq in :seqList ")
	@Query(" delete ProgramPlanSchedule pps where pps.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
	@Query("SELECT pps FROM ProgramPlanSchedule pps where pps.programPlanDetail.seq=:seq")
	public List<ProgramPlanSchedule> findByProgramPlanDetail(@Param("seq")Long seq);

	
}
