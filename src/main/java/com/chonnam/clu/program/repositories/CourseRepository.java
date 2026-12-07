package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.repositories.custom.CourseRepositoryCustom;

public interface CourseRepository extends JpaRepository<Course, Long>, CourseRepositoryCustom , CustomRepository<Course, Long>, JpaSpecificationExecutor<Course> {

	public Boolean existsByName(String name);
	public Boolean existsById(String id);
	
	@Query(" select c from Course c join c.departments d  where d.seq = :departmentSeq order by d.seq ")
	public Course findByDepartment(@Param("departmentSeq") Long departmentSeq);
	
	public Course findById(String id);
	// 트랙 개별 조회
	public Course findByName(String name);

	public Course findBySeq(Long seq);
	
	// 트랙 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" update Course c set c.useClass=0 where c.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
}
