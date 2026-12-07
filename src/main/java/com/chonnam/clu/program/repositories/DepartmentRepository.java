package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.repositories.custom.DepartmentRepositoryCustom;

public interface DepartmentRepository extends JpaRepository<Department, Long>, DepartmentRepositoryCustom, CustomRepository<Department, Long>, JpaSpecificationExecutor<Department> {

	public Department findBySeq(Long seq);
	public Boolean existsByName(String name);
	
	public Department findById(String id);
	// 학부/학과 개별
	public Department findByName(String name);

	//대학Seq별 학부/학과 조회
	@Query(" select d from Department d where d.university.seq =:universitySeq and d.useClass=1  order by name ")
	public List<Department> findByUniversitySeq(@Param("universitySeq") Long universitySeq);
	
	//대학Id별 학부/학과 조회
	@Query(" select d from Department d where d.university.id =:universityId and d.useClass=1  order by name ")
	public List<Department> findByUniversityId(@Param("universityId") String universityId);
	
	//@Query(" select d from Department d where d.university.seq =:universitySeq and d.kind =:kind order by name ")
	//public List<Department> findByUniversityAndKind(@Param("universitySeq") Long universitySeq, @Param("kind") int kind);
	
	//대학Seq별 학부/학과 종류별 조회
	@Query(" select d from Department d where d.university.seq =:universitySeq and d.kind =:departmentKind and d.useClass=1 order by name ")
	public List<Department> findByUniversitySeqAndKind(@Param("universitySeq") Long universitySeq, @Param("departmentKind") Integer departmentKind);
	
	//대학Id별 학부/학과 종류별 조회
	@Query(" select d from Department d where d.university.id =:universityId and d.kind =:departmentKind and d.useClass=1 order by name ")
	public List<Department> findByUniversityIdAndKind(@Param("universityId") String universityId, @Param("departmentKind") Integer departmentKind);
		
	//트랙Seq별 학부/학과 조회
	@Query(" select d from Department d where d.course.seq =:courseSeq and d.useClass=1  order by name ")
	public List<Department> findByCourseSeq(@Param("courseSeq") Long courseSeq);
	
	//트랙Id별 학부/학과 조회
	@Query(" select d from Department d where d.course.id =:courseId and d.useClass=1  order by name ")
	public List<Department> findByCourseId(@Param("courseId") String courseId);
	
	//대학Seq별 학부/학과 종류별 조회
	@Query(" select d from Department d where d.university.seq =:universitySeq and d.name =:departmentName ")
	public Department findByUniversitySeqAndName(@Param("universitySeq") Long universitySeq, @Param("departmentName") String departmentName);
		
	
	//대학Seq + 트랙Seq별 학부/학과 조회
	@Query(" select d from Department d where d.university.seq =:universitySeq and d.course.seq =:courseSeq and d.useClass=1  order by name ")
	public List<Department> findListByUniversitySeqAndCourseSeq(@Param("universitySeq") Long universitySeq, @Param("courseSeq") Long courseSeq);
	
	
	//대학Id + 트랙Id별 학부/학과 조회
	@Query(" select d from Department d where d.university.id =:universityId and d.course.id =:courseId and d.useClass=1  order by name ")
	public List<Department> findListByUniversityIdAndCourseId(@Param("universityId") String universityId, @Param("courseId") String courseId);
			
	// 학부/학과 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" update Department m set m.useClass=0 where m.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

	//	학부/학과 (대학교, 트랙) 중복 체크
	@Transactional
	@Modifying
	@Query(" select d from Department d where d.university.seq =:universitySeq and d.name =:departmentName and d.course.seq =:courseSeq ")
	public List<Department> findByUniversitySeqAndCourseSeqAndName(@Param("universitySeq") Long universitySeq, @Param("departmentName") String departmentName, @Param("courseSeq") Long courseSeq);
}
