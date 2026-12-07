package com.chonnam.clu.program.repositories;

import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.repositories.custom.ProgramApplyRepositoryCustom;

public interface ProgramApplyRepository extends JpaRepository<ProgramApply, Long>, ProgramApplyRepositoryCustom, CustomRepository<ProgramApply, Long> , JpaSpecificationExecutor<ProgramApply> {

	public ProgramApply findBySeq(Long seq);
	
	//프로그램 신청 정보 - 프로그램/학생 별
	@Query(" select pa from ProgramApply pa where pa.program.seq =:programSeq and pa.student.seq =:studentSeq ")
	public ProgramApply findByProgramSeqAndStudentSeq(@Param("programSeq") Long programSeq, @Param("studentSeq") Long studentSeq);

	//프로그램별 프로그램 신청 정보
	@Query(" select pa from ProgramApply pa where pa.program.seq =:programSeq order by pa.seq ")
	public List<ProgramApply> findByProgram(@Param("programSeq") Long programSeq);
	
	//프로그램별 인원 정보
	@Query(value=" select max(p.member_count) member" +
		   "      , SUM(CASE WHEN (pa.apply_status = 0 or pa.apply_status = 1) then 1 else 0 end) apply " +
		   "      , SUM(CASE WHEN pa.apply_status = 0 then 1 else 0 end) online " +
		   "      , SUM(CASE WHEN pa.apply_status = 1 then 1 else 0 end) manager " +
		   "      , SUM(CASE WHEN pa.apply_kind = 0 then 1 else 0 end) kindOnline " +
		   "      , SUM(CASE WHEN pa.apply_kind = 1 then 1 else 0 end) kindReceipt " +
		   "      , SUM(CASE WHEN pa.apply_kind = 2 then 1 else 0 end) kindChange " +
		   "      , SUM(CASE WHEN pa.status = 0 then 1 else 0 end) statusApply " +
		   "      , SUM(CASE WHEN pa.status = 1 then 1 else 0 end) statusCancel " +
		   "      , SUM(CASE WHEN pa.status = 2 then 1 else 0 end) statusComplete " +
		   "      , SUM(CASE WHEN pa.status = 3 then 1 else 0 end) statusNotComplete " +
		   " from programapply pa,  program p " +
		   " where pa.program_seq = p.seq " +
		   " and pa.program_seq=:programSeq " +
		   " group by pa.apply_status ", nativeQuery=true)
	public List<Long[]> findStudentCountByProgram(@Param("programSeq") Long programSeq);
	//public Long[] findStudentCountByProgram(@Param("programSeq") Long programSeq);
	//public List<Long> findStudentCountByProgram(@Param("programSeq") Long programSeq);
	
	//프로그램별 프로그램 학생 seq 리스트
	@Query(" select pa.student.seq from ProgramApply pa where pa.program.seq =:programSeq order by pa.seq ")
	public List<Long> findStudentSeqListByProgram(@Param("programSeq") Long programSeq);
	
	//학생 별 프로그램 신청 정보
	@Query(" select pa from ProgramApply pa where pa.student.seq =:studentSeq order by pa.seq ")
	public List<ProgramApply> findByStudent(@Param("studentSeq") Long studentSeq);

	//학생 별 만족도 조사 가능한 정보
	@Query(" select pa "
			+ " from ProgramApply pa "
			+ " where pa.student.seq =:studentSeq "
			+ " and pa.status <> 2 " 
			//+ " and pa.satisfactions.submitDate is not null "
			+ " and pa.program.templateSatisfaction is not null "
			+ " and pa.program.templateSatisfaction <> '' " 
			+ " and pa.program.templateSatisfactionStartDate <= now() " 
			+ " and pa.program.templateSatisfactionEndDate > now() "
			+ " and pa.program.templateSatisfactionEndDate > now() "
			//+ " and pa.satisfactions is null "
			+ " and ((pa not in (select s.programApply from Satisfaction s where s.programApply.seq =pa.seq)) or "
			+ " (pa in (select s.programApply from Satisfaction s where s.programApply.seq =pa.seq  and s.submitDate is null )))  "
			+ " order by pa.seq ")	
	public List<ProgramApply> findByStudentAndSatisfaction(@Param("studentSeq") Long studentSeq);

	//@Query(" select pa from ProgramApply pa where pa.student.seq =:studentSeq order by pa.seq ")
//	@Query(" select pa ProgramApply pa where pa in ( select pas from ProgramApply pas where pas.program.seq =:programSeq and pa.student.seq =:studentSeq  ) ")
//	public ProgramApply findByProgramAndStudent(@Param("studentSeq") Long studentSeq, @Param("programSeq") Long programSeq);

	//프로그램 신청 수 - 프로그램/학생 별
	@Query(" select count(*) from ProgramApply pa where pa.program.seq =:programSeq and pa.student.seq =:studentSeq ")
	public Long countByProgramAndStudent(@Param("programSeq") Long programSeq, @Param("studentSeq") Long studentSeq);
	
	//프로그램 신청 수 - 프로그램 별
	@Query(" select count(*) from ProgramApply pa where pa.program.seq =:programSeq ")
	public Long countByProgram(@Param("programSeq") Long programSeq);
	
	//프로그램 신청 수 - 학생 별
	@Query(" select count(*) from ProgramApply pa where pa.student.seq =:studentSeq ")
	public Long countByStudent(@Param("studentSeq") Long studentSeq);
	
	//프로그램 신청자 이수 처리
	@Transactional
	@Modifying
	@Query(" update ProgramApply pa set pa.status=2, pa.completionStaff=:staff, completionDate=:completionDate  where pa.seq in :seqList ")
	public Integer updateCompletition(@Param("seqList") List<Long> seqList, Staff staff, Date completionDate );
		
	// 프로그램별 신청상태인 자료  다중 삭제
//	@Transactional
//	@Modifying
//	@Query(" delete ProgramApply pa where pa in ( select pas from ProgramApply pas where pas.program.seq =:programSeq and pa.student.applyStatus = 1  ) ")
//	public void deleteByProgram(@Param("programSeq") Long programSeq);
	
	// 프로그램이수정보  개별, 다중 삭제 (삭제여부)	
	@Transactional
	@Modifying
	@Query(" delete ProgramApply pa where pa.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);


	Page<ProgramApply> findByStudentSeq(Pageable pageable,Long studentSeq);
	
	public void deleteByProgram(Program program);
	
	boolean existsByProgramAndStudent(Program program,Student stuent);
	

	@Query(" select pa from ProgramApply pa where pa.program.seq=:#{#program.seq} ")
	List<ProgramApply> findByProgram(@Param("program")Program program);



}
