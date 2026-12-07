package com.chonnam.clu.program.repositories;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.AuthLevel;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.repositories.custom.AuthLevelRepositoryCustom;

public interface AuthLevelRepository extends JpaRepository<AuthLevel, Long>, AuthLevelRepositoryCustom , CustomRepository<AuthLevel, Long> {

	
	public AuthLevel findById(String id);
	// 직원 개별 조회
	public AuthLevel findByName(String name);

	// 직원 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" update AuthLevel al set al.useClass=0 where al.id in :idList ")
	public void delete(@Param("idList") List<Long> idList);
	public AuthLevel findById(long i);


	public List<AuthLevel> findByIdNotInOrderByIdAsc(List<Long> seqList);

}
