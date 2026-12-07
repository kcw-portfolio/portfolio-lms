package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.AuthLevelMenu;
import com.chonnam.clu.program.repositories.custom.AuthLevelMenuRepositoryCustom;

public interface AuthLevelMenuRepository extends JpaRepository<AuthLevelMenu, Long>, AuthLevelMenuRepositoryCustom , CustomRepository<AuthLevelMenu, Long> {

	public AuthLevelMenu findBySeq(Long seq);
		
	@Query(" select alm from AuthLevelMenu alm where alm.level.id = :levelId and (:functionId is null or alm.menuFunction.function.id = :functionId) and useClass=1 order by alm.menuFunction.menu.displayOrder ")
	public List<AuthLevelMenu> findByLevelIdAndFunctionId(@Param("levelId") Long levelId, @Param("functionId") String functionId);
	
	@Query(" select alm from AuthLevelMenu alm where alm.level.id = :levelId "
			+ " and (:menuId is null or alm.menuFunction.menu.id = :menuId) "
			+ " and (:functionId is null or alm.menuFunction.function.id = :functionId) "
			+ " and useClass=1 "
			+ " order by alm.menuFunction.menu.displayOrder ")
	public AuthLevelMenu findByLevelIdAndMenuIdAndFunctionId(@Param("levelId") Long levelId, @Param("menuId") String menuId, @Param("functionId") String functionId);
	
	// 직원 메뉴 개별, 다중 삭제 (삭제여부)
	@Transactional
	@Modifying
	@Query(" delete AuthLevelMenu a where a.seq in :seqList ")
	public void delete(@Param("seqList") List<Long> seqList);

}
