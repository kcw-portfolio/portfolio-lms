package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.models.StudentHopeProgram;
import com.chonnam.clu.program.repositories.custom.StudentHopeProgramRepositoryCustom;

public interface StudentHopeProgramRepository extends JpaRepository<StudentHopeProgram, Long>, StudentHopeProgramRepositoryCustom , CustomRepository<StudentHopeProgram, Long> {
	
	// 학생 참여 희망  프로그램 
	@Query(" select shp from StudentHopeProgram shp where shp.student.seq =:studentSeq order by seq ")
	public List<StudentHopeProgram> findAllByStudentSeq(@Param("studentSeq") Long studentSeq);
		
	public StudentHopeProgram findBySeq(Long seq);
	
	// 학생 참여 희망  프로그램 삭제
	@Transactional
	@Modifying
	@Query(" delete from StudentHopeProgram shp where shp.student.seq =:studentSeq ")
	public void delete(@Param("studentSeq") Long studentSeq);

	// 학생 참여 희망 프로그램 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete StudentHopeProgram shp where shp.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
	
}
