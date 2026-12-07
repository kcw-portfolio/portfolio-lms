package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.University;
import com.chonnam.clu.program.repositories.custom.UniversityRepositoryCustom;

public interface UniversityRepository extends JpaRepository<University, Long>, UniversityRepositoryCustom, CustomRepository<University, Long>, JpaSpecificationExecutor<University> {

	
	public University findById(String id);
	// 직원 개별 조회
	public University findByName(String name);

	public Boolean existsByName(String name);
	public Boolean existsById(String id);
	public Boolean existsBySeq(Long seq);
	public University findBySeq(Long seq);

	// 직원 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" update University u set u.useClass=0 where u.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);
}
