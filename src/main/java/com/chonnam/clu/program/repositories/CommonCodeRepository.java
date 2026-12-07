package com.chonnam.clu.program.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.repositories.custom.CommonCodeRepositoryCustom;

public interface CommonCodeRepository extends JpaRepository<CommonCode, Long>, CommonCodeRepositoryCustom , CustomRepository<CommonCode, Long> {

	public CommonCode findBySeq(Long seq);
	
	public CommonCode findById(String id);
	// 통합코드 개별 조회
	public CommonCode findByName(String name);
		
	@Query(" select distinct cc "
			+ " from CommonCode cc "
			+ " where cc.classCode = '1' "
			+ " and cc.middleCode='p002' "
			+ " and cc.detailCode <> '******' "
			+ " and cc.id = :id "
			+ " order By displayOrder ")
	public CommonCode findByProgramTopId(@Param("id") String id);
	
	//상위코드 목록
	@Query(" select cc "
			+ " from CommonCode cc "
			+ " where cc.middleCode = '****' "
			+ " and cc.detailCode = '******' "
			+ " and (:useClass is null or cc.useClass = :useClass) "
			+ " order By seq ")
	public List<CommonCode> findCommonCodes(@Param("useClass") Integer useClass);
	
	//특정 상위코드 데이터
	@Query(" select cc "
			+ " from CommonCode cc "
			+ " where cc.classCode =:classCode "
			+ " and cc.middleCode = '****' "
			+ " and cc.detailCode = '******' ")
	public CommonCode findCommonCodeByClassCode(@Param("classCode") String classCode);
	
	//상위분류 코드별 중위코드 목록
	@Query(" select cc "
			+ " from CommonCode cc "
			+ " where cc.classCode =:classCode "
			+ " and cc.middleCode <> '****' "
			+ " and cc.detailCode = '******' "
			+ " and (:useClass is null or cc.useClass = :useClass) "
			+ " order By seq ")
	public List<CommonCode> findMiddleCodesByClassCode(@Param("classCode") String classCode, @Param("useClass") Integer useClass);
	
	//상위코드별 중위 코드 상세 코드 데이터 
	@Query(" select cc "
			+ " from CommonCode cc "
			+ " where cc.classCode =:classCode "
			+ " and cc.middleCode =:middleCode "
			+ " and cc.detailCode = '******' "
			+ " order By seq ")
	public CommonCode findMiddleCodesByClassCodeAndMiddleCode(@Param("classCode") String classCode, @Param("middleCode") String middleCode);
	
	//상위코드별/중위 코드별 상세 코드 목록-findByMiddleCode
//	@Query(" select cc "
//			+ " from CommonCode cc "
//			+ " where cc.classCode =:classCode "
//			+ " and cc.middleCode =:middleCode "
//			+ " and cc.detailCode <> '******' "
//			+ " and (:useClass is null or cc.useClass = :useClass) "
//			+ " order By seq ")
//	public List<CommonCode> findDetailCodesByClassCodeAndMiddleCode(@Param("classCode") String classCode, @Param("middleCode") String middleCode, @Param("award") Integer award, @Param("useClass") Integer useClass);
		
	//부모코드 사용에 따른 선택 가능한 부모 코드 목록 
	@Query(" select cc from CommonCode cc "
			+ " where cc.classCode in ( select scc.classCode "
			+ "                         from CommonCode scc "
			+ " 						where scc.seq =:parentSeq and scc.useClass=:useClass ) "
			+ " and cc.middleCode in ( select scc.middleCode "
			+ "						   from CommonCode scc "
			+ " 					   where scc.seq =:parentSeq and scc.useClass=:useClass ) "
			+ " and cc.detailCode<>'******' "
			+ " and (:useClass is null or cc.useClass = :useClass) " )
	public List<CommonCode> findParentList(@Param("parentSeq") Long parentSeq, @Param("useClass") Integer useClass);
	//상위코드별/중위 코드별/상세 코드 데이터
	@Query(" select cc "
			+ " from CommonCode cc "
			+ " where cc.classCode =:classCode "
			+ " and cc.middleCode =:middleCode "
			+ " and cc.detailCode =:detailCode ")
	public CommonCode findDetailCodesByClassCodeAndMiddleCodeAndDetailCode(@Param("classCode") String classCode, @Param("middleCode") String middleCode,@Param("detailCode") String detailCode);
	
	//상위코드별/중위 코드별/상세 코드 명칭 데이터
	@Query(" select count(cc) "
			+ " from CommonCode cc "
			+ " where cc.classCode =:classCode "
			+ " and cc.middleCode =:middleCode "
			+ " and lower(cc.id) =:detailId ")
	public Integer findDetailCodesByClassCodeAndMiddleCodeAndDetailId(@Param("classCode") String classCode, @Param("middleCode") String middleCode,@Param("detailId") String detailId);
		
	//상위코드별/중위 코드별/상세 코드 명칭 데이터
	@Query(" select cc "
			+ " from CommonCode cc "
			+ " where cc.classCode =:classCode "
			+ " and cc.middleCode =:middleCode "
			+ " and lower(cc.name) =:detailName ")
	public CommonCode findDetailCodesByClassCodeAndMiddleCodeAndDetailName(@Param("classCode") String classCode, @Param("middleCode") String middleCode,@Param("detailName") String detailName);

	//상위코드별/중위 코드별/상세 코드 조건 데이터 select (자신 seq 제외)
	@Query(" select cc "
			+ " from CommonCode cc "
			+ " where cc.classCode =:classCode "
			+ " and cc.middleCode =:middleCode "
			+ " and cc.detailCode =:detailCode "
			+ " and cc.seq <> :seq ")
	public CommonCode findDetailCodesByClassCodeAndMiddleCodeAndDetailCodeNotSelfSeq(@Param("classCode") String classCode, @Param("middleCode") String middleCode,@Param("detailCode") String detailCode, @Param("seq") Long seq);
	
	//상위코드별/중위 코드별 id 조건 데이터 select (자신 seq 제외)
//	@Query(" select count(cc) "
//			+ " from CommonCode cc "
//			+ " where cc.classCode =:classCode "
//			+ " and cc.middleCode =:middleCode "
//			+ " and lower(cc.id) =:detailId "
//			+ " and cc.seq <> :seq ")
	@Query(" select count(cc) "
			+ " from CommonCode cc "
			+ " where cc.classCode =:classCode "
			+ " and cc.middleCode =:middleCode "
			+ " and lower(cc.id) =:detailId "
			+ " and (:seq is null or cc.seq <> :seq) ")
	public Integer findDetailCodesByClassCodeAndMiddleCodeAndDetailIdNotSelfSeq(@Param("classCode") String classCode, @Param("middleCode") String middleCode,@Param("detailId") String detailId, @Param("seq") Long seq);
		
	//상위코드별/중위 코드별 명칭 조건 데이터 select (자신 seq 제외)
	@Query(" select cc "
			+ " from CommonCode cc "
			+ " where cc.classCode =:classCode "
			+ " and cc.middleCode =:middleCode "
			+ " and lower(cc.name) =:detailName "
			+ " and cc.seq <> :seq ")
	public CommonCode findDetailCodesByClassCodeAndMiddleCodeAndDetailNameNotSelfSeq(@Param("classCode") String classCode, @Param("middleCode") String middleCode,@Param("detailName") String detailName, @Param("seq") Long seq);

	//상위 코드별 중위 하위 코드 목록-프로그램분류(programclassification) 목록 전체 조회-findByCode
	@Query(" select cc "
			+ " from CommonCode cc "
			+ " where cc.classCode =:classCode "
			+ " and cc.middleCode <> '****' "
			+ " and (:useClass is null or cc.useClass = :useClass) "
			+ " order By seq ")
	public List<CommonCode> findByClassCode(@Param("classCode") String classCode, @Param("useClass") Integer useClass);
		
	//부모 코드별 목록
	@Query(" select cc "
			+ " from CommonCode cc "
			+ " where cc.parentCode.seq =:parentSeq "
			+ " and (:useClass is null or cc.useClass = :useClass) "
			+ " order By displayOrder ")
	public List<CommonCode> findByParentSeq(@Param("parentSeq") Long parentSeq, @Param("useClass") Integer useClass);
	
	/*
	//프로그램이름(상)+(하) 조합 조회
	@Query(" select cc "
			+ " from CommonCode cc "
			+ " where cc.parentCode.seq =:parentSeq "
			+ " and (:useClass is null or cc.useClass = :useClass) "
			+ " order By displayOrder ")
	public List<CommonCode> findByProgramBottomAndTopCodeList(@Param("useClass") Integer useClass);
	*/
	
	//부모 코드별 해당 id 조건 데이터
	@Query(" select cc "
			+ " from CommonCode cc "
			+ " where cc.classCode =:classCode "
			+ " and cc.middleCode=:middleCode "
			+ " and cc.detailCode <> '******' "
			+ " and cc.parentCode.seq =:parentSeq "
			+ " and cc.id = :id ")
	public CommonCode findByProgramParentSeqAndId(@Param("classCode") String classCode, @Param("middleCode") String middleCode, @Param("parentSeq") Long parentSeq, @Param("id") String id);

	//프로그램분류(programclassification) 목록 조회 - 트랙 코드별
	@Query(" select cc "
			+ " from CommonCode cc "
			+ " where cc.classCode =:classCode "
			+ " and cc.middleCode =:middleCode "
			+ " and Upper(cc.id) =Upper(:courseCode) "
			+ " and (:useClass is null or cc.useClass = :useClass) "
			+ " order By seq ")
	public List<CommonCode> findByProgramClassificationCodeList(@Param("classCode") String classCode, @Param("middleCode") String middleCode, @Param("courseCode") String courseCode, @Param("useClass") Integer useClass);
	
	
	// 통합코드 개별 (사용여부 사용안함)
	@Transactional
	@Modifying
	//@Query(" delete CommonCode cc where cc.seq in :seqList ")
	@Query(" update CommonCode cc set cc.useClass=0 where cc.seq =:seq ")
	public void updateDelete(@Param("seq") Long seq);

	// 통합코드 개별 삭제
	@Transactional
	@Modifying
	@Query(" delete CommonCode cc where cc.seq =:seq ")	
	public Integer  delete(@Param("seq") Long seq);

}
