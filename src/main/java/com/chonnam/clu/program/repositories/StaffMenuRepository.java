package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.StaffMenu;
import com.chonnam.clu.program.repositories.custom.StaffMenuRepositoryCustom;

public interface StaffMenuRepository extends JpaRepository<StaffMenu, Long>, StaffMenuRepositoryCustom , CustomRepository<StaffMenu, Long> {

	public StaffMenu findBySeq(Long seq);
		
	// 직원 메뉴 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete StaffMenu a where a.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

}
