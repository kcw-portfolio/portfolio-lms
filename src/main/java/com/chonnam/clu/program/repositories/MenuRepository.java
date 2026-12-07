package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.Menu;
import com.chonnam.clu.program.repositories.custom.MenuRepositoryCustom;

public interface MenuRepository extends JpaRepository<Menu, Long>, MenuRepositoryCustom , CustomRepository<Menu, Long> {

	public Menu findBySeq(Long seq);
	
	public Menu findById(String id);
	
	// 메뉴 개별 조회
	public Menu findByName(String name);
	
	// 연차관리 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete Menu a where a.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

}
