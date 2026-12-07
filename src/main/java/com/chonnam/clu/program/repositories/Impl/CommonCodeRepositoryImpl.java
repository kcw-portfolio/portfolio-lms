package com.chonnam.clu.program.repositories.Impl;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.chonnam.clu.program.controllers.CommonCodeController;
import com.chonnam.clu.program.dto.CommonCodeDto;
import com.chonnam.clu.program.dto.TopAndBottomCode;
import com.chonnam.clu.program.dto.CommonCodeDto;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.repositories.CommonCodeRepository;
import com.chonnam.clu.program.repositories.custom.CommonCodeRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class CommonCodeRepositoryImpl implements CommonCodeRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(CommonCodeRepositoryImpl.class);
	
	@PersistenceContext
	private EntityManager em;
	
	@Autowired
	private CommonCodeRepository commonCodeRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = getAll(searchParam, parameters);
		return t;
	}
	
	
	@Override
	public List<CommonCode> findByProgramCode(String classCode) {
	
		List<CommonCode> businessList = null;
		List<CommonCode> programTopList = null;
		List<CommonCode> programBottomList = null;
		List<CommonCode> rtnBusinessList = null;
		List<CommonCode> rtnProgramTopList = null;
		List<CommonCode> rtnPramBottomList = null;
		List<CommonCodeDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {

			businessList = commonCodeRepository.findDetailCodesByClassCodeAndMiddleCode("1", "p001", null, null);			
			for (int bi = 0; bi < businessList.size(); bi++) {				
				businessList.get(bi).setParentCode(null);		//json 무한 반복을 방지하기 위해 처리
				//programTopList = commonCodeRepository.findByProgramParentSeq("1", "p002", businessList.get(bi).getSeq());
				programTopList = commonCodeRepository.findByParentSeq(businessList.get(bi).getSeq(), 1);
				for (int pj = 0; pj < programTopList.size(); pj++) {
					programTopList.get(pj).setParentCode(null);		//json 무한 반복을 방지하기 위해 처리
					//programBottomList = commonCodeRepository.findByProgramParentSeq("1", "p003", programTopList.get(pj).getSeq());						
					programBottomList = commonCodeRepository.findByParentSeq(programTopList.get(pj).getSeq(), 1);
					for (int pk = 0; pk < programBottomList.size(); pk++) {						
						programBottomList.get(pk).setParentCode(null);		//json 무한 반복을 방지하기 위해 처리
					}					
					programTopList.get(pj).setChilds(programBottomList);
				}
				
				businessList.get(bi).setChilds(programTopList);
			}
			
			return businessList;

		} catch (NoResultException e) {			
			LOG.warn("NoResultException", e);
			return null;

		} catch (IllegalArgumentException | IllegalStateException | PersistenceException e) {
			e.printStackTrace();
			LOG.error("IllegalArgumentException", e);
			return null;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("Exception", e);
			return null;
		}
	}

	private <T> T getAll(SearchParam searchParam, Map<String, String> parameters) {
		// TODO Auto-generated method stub
		T t = null;
		List<CommonCode> list = null;//
		List<CommonCodeDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			
			//조건으로 사용여부 처리
			//andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, CommonCode.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, CommonCode.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				CommonCode commonCode = list.get(i);

				CommonCodeDto dto = new CommonCodeDto(commonCode.getSeq(), commonCode.getClassCode(),
						commonCode.getMiddleCode(), commonCode.getDetailCode(), commonCode.getId(),
						commonCode.getAlias(), commonCode.getDepth(), 
						commonCode.getParentUseClass(), commonCode.getParentCode(), commonCode.getDisplayOrder(),
						commonCode.getChilds(), commonCode.getValue(), commonCode.getName(), commonCode.getNameEn(),
						commonCode.getLen(),
						commonCode.getNote(), commonCode.getUseClass(), commonCode.getInserted(),
						commonCode.getInsertedId(), commonCode.getInsertedIp(), commonCode.getUpdated(),
						commonCode.getUpdatedId(), commonCode.getUpdatedIp());
				list2.add(i, dto);
			}
			// -----------------------------------------------------------------
			// LOG.debug("AreaList Result list.size() : " + list.size());

			rdt.setTotal(Long.parseLong(countResults.toString()));
			rdt.setData(list2);

			if (searchParam.getLimit() != null) {
				t = (T) rdt;
			} else {
				t = (T) list2;
			}

//			t = (T) rdt;

		} catch (NoResultException e) {
			System.out.println("NoResultException");
			// LOG.warn("NoResultException", e);
			return null;

		} catch (IllegalArgumentException | IllegalStateException | PersistenceException e) {
			System.out.println("Exception");
			e.printStackTrace();
			// LOG.error("Exception", e);
			return null;
		} catch ( Exception e) {
			e.printStackTrace();
		}
		return t;
	}

	public List<CommonCode> findByProgramCodeList() {
		
		List<CommonCode> businessList = null;
		List<CommonCode> programTopList = null;
		List<CommonCode> programBottomDataList = null;
		List<CommonCode> programBottomList = null;
		List<CommonCode> rtnBusinessList = null;
		List<CommonCode> rtnProgramTopList = null;
		List<CommonCode> rtnPramBottomList = null;
		List<CommonCodeDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {

			businessList = commonCodeRepository.findDetailCodesByClassCodeAndMiddleCode("1", "p001", null, null);			
			for (int bi = 0; bi < businessList.size(); bi++) {				
				businessList.get(bi).setParentCode(null);		//json 무한 반복을 방지하기 위해 처리
				//programTopList = commonCodeRepository.findByProgramParentSeq("1", "p002", businessList.get(bi).getSeq());
				programTopList = commonCodeRepository.findByParentSeq(businessList.get(bi).getSeq(), 1);
				programBottomList = new ArrayList<CommonCode>();
				for (int pj = 0; pj < programTopList.size(); pj++) {
					programTopList.get(pj).setParentCode(null);		//json 무한 반복을 방지하기 위해 처리
					//programBottomDataList = commonCodeRepository.findByProgramParentSeq("1", "003", programTopList.get(pj).getSeq());						
					programBottomDataList = commonCodeRepository.findByParentSeq(programTopList.get(pj).getSeq(), 1);
					for (int pk = 0; pk < programBottomDataList.size(); pk++) {						
						programBottomDataList.get(pk).setParentCode(null);		//json 무한 반복을 방지하기 위해 처리
						programBottomList.add(programBottomDataList.get(pk));
					}					
					//programTopList.get(pj).setChilds(programBottomList);
				}
				businessList.get(bi).setChilds(programBottomList);
			}
			
			return businessList;

		} catch (NoResultException e) {			
			LOG.warn("NoResultException", e);
			return null;

		} catch (IllegalArgumentException | IllegalStateException | PersistenceException e) {
			e.printStackTrace();
			LOG.error("IllegalArgumentException", e);
			return null;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("Exception", e);
			return null;
		}
	}

	
	public List<CommonCode> findDetailCodesByClassCodeAndMiddleCode(String classCode, String middleCode, Integer useClass, Integer award){
		List<CommonCode> list = null;
		try {

			String sql = " select cc "; 
			sql += " from CommonCode cc ";
			sql += " where cc.classCode =:classCode ";
			sql += " and cc.middleCode =:middleCode ";
			sql += " and cc.detailCode <> '******' ";
			if(award != null && award == 0) {
				sql += " and cc.name <> '장학금' ";
			}
			if(award != null && award == 1) {
				sql += " and cc.name = '장학금' ";
			}
			sql += " and (:useClass is null or cc.useClass = :useClass) ";
			sql += " order By seq ";
			LOG.debug("sql : " + sql);
			Query query = em.createQuery(sql);
			query.setParameter("classCode", classCode);
			query.setParameter("middleCode", middleCode);
			query.setParameter("useClass", useClass);
			list =query.getResultList();

		} catch (NoResultException e) {			
			LOG.warn("NoResultException", e);

		} catch (IllegalArgumentException | IllegalStateException | PersistenceException e) {
			e.printStackTrace();
			LOG.error("IllegalArgumentException", e);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("Exception", e);
		}
		return list;
	}
	
	
	/*
	select  cc2.id || cc1.id top_and_bottom_id
    , cc2.id || cc1.id || '('|| cc2.name || '-' || cc1.name || ')' top_and_bottom_name
    , cc1.seq bottom_seq, cc1.id bottom_id, cc1.name bottom_name,  cc2.seq top_seq, cc2.id top_id, cc2.name top_name
from commoncode cc1
left outer join
(select seq, id, name
from commoncode
where class_code='1' and middle_code='p002' and detail_code <> '******') cc2
on cc1.parent_common_seq=cc2.seq
where cc1.class_code='1' and cc1.middle_code='p003'
and cc1.detail_code <> '******'
and cc1.use_class=1
order by cc2.seq, cc1.seq
*/
	@Override
	public List<TopAndBottomCode> findByProgramBottomAndTopCodeList(Integer useClass){
		List<TopAndBottomCode> list = new ArrayList<TopAndBottomCode>();
		try {

			LOG.debug("useClass : " + useClass);
			String jpql = " select cc2.id || cc1.id top_and_bottom_id \n";
			jpql += "  , cc2.id || cc1.id || '('|| cc2.name || '-' || cc1.name || ')' top_and_bottom_name \n";			
			jpql += "  , cc1.seq bottom_seq, cc1.id bottom_id, cc1.name bottom_name \n";
			jpql += "  ,  cc2.seq top_seq, cc2.id top_id, cc2.name top_name \n";			
			jpql += "  from commoncode cc1 \n";
			jpql += "  left join \n";
			jpql += "  (select seq, id, name \n";
			jpql += "  from commoncode \n";
			jpql += "  where class_code='1' and middle_code='p002' and detail_code <> '******') cc2 \n";
			jpql += "  on cc1.parent_common_seq=cc2.seq \n";
			jpql += "  where cc1.class_code='1' and cc1.middle_code='p003' \n";
			jpql += "  and cc1.detail_code <> '******' \n";
			if(useClass != null) {
				jpql += " and cc1.use_class =:useClass ";
			}			
			jpql += "  order by cc2.seq, cc1.seq \n";
		 
			LOG.debug("jpql : " + jpql);
		    Query query = em.createNativeQuery(jpql);
		    if(useClass != null) {		    	
		    	query.setParameter("useClass", useClass);
		    }
		    List topAndBottomCodeObjects = query.getResultList();
		 
		    for(Object o : topAndBottomCodeObjects) {
		    	TopAndBottomCode dto = null;
		        Object[] result = (Object[]) o;
		        /*
		        LOG.info("topAndBottomId : " + result[0].toString());
		        LOG.info("topAndBottomName : " + result[1].toString());
		        LOG.info("bottomSeq : " + result[2].toString());
		        LOG.info("bottomId : " + result[3].toString());
		        LOG.info("bottomName : " + result[4].toString());
		        LOG.info("topSeq : " + result[5].toString());
		        LOG.info("topId : " + result[6].toString());
		        LOG.info("topName : " + result[7].toString());
		        */
		        dto = new TopAndBottomCode(result[0].toString(), result[1].toString()
		        		, Long.parseLong(result[2].toString())
		        		, result[3].toString(), result[4].toString()
		        		, Long.parseLong(result[5].toString()), result[6].toString(), result[7].toString());
			
		        list.add(dto);
		       
		    }			

		} catch (NoResultException e) {			
			LOG.warn("NoResultException", e);

		} catch (IllegalArgumentException | IllegalStateException | PersistenceException e) {
			e.printStackTrace();
			LOG.error("IllegalArgumentException", e);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("Exception", e);
		}
		return list;
	}
	
	
		
	//통합코드 삭제 가능 여부 체크
	@Override
	public Long checkDeletable(Long seq) {
		
		Long checkCount = null;
		try {
			
			checkCount =0L;
			CommonCode commonCode = commonCodeRepository.findBySeq(seq);
			if(commonCode != null) {
				//수정필요
				Long count =0L;
				
				//1)삭제 불가 코드 체크(첫글자가 영문자 p or b 인치 체크)
				if(commonCode.getMiddleCode().toLowerCase().startsWith("p") || commonCode.getMiddleCode().toLowerCase().startsWith("b")) {						
					count=1L;
					LOG.debug("삭제 불가 코드 정보  count : " + count);
					checkCount +=count;
				}
				
				//2)통합코드 부모 코드 사용 정보
				Query query = em.createQuery(
						" select count(*) from CommonCode cc where cc.parentCode.seq =:seq ");
				query.setParameter("seq", commonCode.getSeq());
				count = (Long) query.getSingleResult();
				LOG.debug("부모코드 정보  count : " + count);
				checkCount +=count;
				
				//3)총사업비 예산비목
				query = em.createQuery(
						" select count(*) from BudgetPlanDetail bpd where bpd.programBudget.seq =:seq ");
				query.setParameter("seq", commonCode.getSeq());
				count=(Long) query.getSingleResult();
				LOG.debug("총사업비 예산비목 정보  count : " + count);
				checkCount +=count;
				
				//프로그램 사용 관련 코드 체크-p006, p007, 0004, 0005, 0006, 0007, 0008, 0009, 0010, 0011, 0012, 0013
				if("1".equals(commonCode.getClassCode())){
					switch (commonCode.getMiddleCode().toLowerCase()) {
					case "p006":
						
						//4)프로그램 상태  코드 사용
						query = em.createQuery(
								" select count(*) from Program p where p.programStatus =:programStatus ");
						query.setParameter("programStatus", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("프로그램 상태 정보  count : " + count);
						checkCount +=count;	
						
						//5)프로그램 재접수상태  코드 사용
						query = em.createQuery(
								" select count(*) from Program p where p.resubmissionStatus =:resubmissionStatus ");
						query.setParameter("resubmissionStatus", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("프로그램 재접수상태 정보  count : " + count);
						checkCount +=count;
						
						//6)장학금 신청서 신청 상태
						query = em.createQuery(
								" select count(*) from AwardApply aa where aa.status =:status ");
						query.setParameter("status", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("장학금 신청서 신청 상태   count : " + count);
						checkCount +=count;
						
						break;
					case "p007":
						//7)프로그램 신청 정보 - 학적상태 코드
						query = em.createQuery(
								" select count(*) from ProgramApply pa where pa.status =:status ");
						query.setParameter("status", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("프로그램 신청 학적상태 정보   count : " + count);
						checkCount +=count;
						break;
						
					case "0004":
						
						//8)학생 정보-병역
						query = em.createQuery(
								" select count(*) from Student s where s.military =:military ");
						query.setParameter("military", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("학생 병역 정보  count : " + count);
						checkCount +=count;
						
						//9)프로그램 신청 정보-병역
						query = em.createQuery(
								" select count(*) from ProgramApply pa where pa.military =:military ");
						query.setParameter("military", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("프로그램 신청 정보  count : " + count);
						checkCount +=count;
						
						//10)학생 정보 엑셀 업로드-병역
						query = em.createQuery(
								" select count(*) from StudentUpload su where su.military =:military ");
						query.setParameter("military", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("학생Upload 병역 정보  count : " + count);
						checkCount +=count;		
						
						//11)학생 정보 엑셀 업로드 로그-병역
						query = em.createQuery(
								" select count(*) from StudentUploadLog sul where sul.military =:military ");
						query.setParameter("military", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("학생UploadLog 병역 정보  count : " + count);
						checkCount +=count;
						
						break;
						
					case "0005":
						
						//12)학생 정보 -성별
						query = em.createQuery(
								" select count(*) from Student s where s.gender =:gender ");
						query.setParameter("gender", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("학생 성별 정보  count : " + count);
						checkCount +=count;
						
						//13)프로그램 신청 정보 -성별
						query = em.createQuery(
								" select count(*) from ProgramApply pa where pa.gender =:gender ");
						query.setParameter("gender", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("프로그램 신청 정보  count : " + count);
						checkCount +=count;
						
						
						//14)학생 정보 엑셀 업로드-성별
						query = em.createQuery(
								" select count(*) from StudentUpload su where su.gender =:gender ");
						query.setParameter("gender", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("학생Upload 성별 정보  count : " + count);
						checkCount +=count;
						
						//15)학생 정보 엑셀 업로드 로그-성별
						query = em.createQuery(
								" select count(*) from StudentUploadLog sul where sul.gender =:gender ");
						query.setParameter("gender", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("학생UploadLog 성별 정보  count : " + count);
						checkCount +=count;
						
						break;
						
					case "0006":
						
						//16)학생-비밀번호 상태
						query = em.createQuery(
								" select count(*) from Student s where s.passwordStatus =:passwordStatus ");
						query.setParameter("passwordStatus", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("학생 병역 정보  count : " + count);
						checkCount +=count;	
						
						break;
						
					case "0007":
						//17)인증여부 및 종류					
						query = em.createQuery(
								" select count(*) from Student s where s.certificationStatus =:certificationStatus ");
						query.setParameter("certificationStatus", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("인증여부 및 종류  count : " + count);
						checkCount +=count;
						break;
						
					case "0008":
						//18)프로그램 신청 정보 -신청 상태
						query = em.createQuery(
								" select count(*) from ProgramApply pa where pa.applyStatus =:applyStatus ");
						query.setParameter("applyStatus", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("프로그램 신청 -신청 상태   count : " + count);
						checkCount +=count;
						
						break;

					case "0009":							
						//19)프로그램 신청 정보 -신청 시기 코드
						query = em.createQuery(
								" select count(*) from ProgramApply pa where pa.applyKind =:applyKind ");
						query.setParameter("applyKind", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("프로그램 신청 -신청 시기정보   count : " + count);
						checkCount +=count;
						
						break;
					case "0010":

						//20)연락망 - 연락망 소속 코드								
						query = em.createQuery(
								" select count(*) from StaffContact sc where sc.affiliationId =:affiliationId ");
						query.setParameter("affiliationId", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("연락망 소속 코드   count : " + count);
						checkCount +=count;
						break;
						
					case "0011":							
						//21)연락망 - 직급(직위) 코드
						query = em.createQuery(
								" select count(*) from StaffContact sc where sc.jobTitleId =:jobTitleId ");
						query.setParameter("jobTitleId", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("연락망 - 직급(직위) 코드   count : " + count);
						checkCount +=count;						
						break;

					case "0012":							
						//22)학부/학과 종류
						query = em.createQuery(
								" select count(*) from Department d where d.kind =:kind ");
						query.setParameter("kind", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("학부/학과 정보   count : " + count);
						checkCount +=count;							
						break;
					case "0013":						
						//23)프로그램 장학금 구분 코드
						query = em.createQuery(
								" select count(*) from AwardApplyDetail aad where aad.classification =:classification ");
						query.setParameter("classification", Integer.parseInt(commonCode.getId()));
						count=(Long) query.getSingleResult();
						LOG.debug("장학금 구분 코드   count : " + count);
						checkCount +=count;							
						break;

					default:
						break;
					}
				
					//예산 관련 코드 사용-0002, 0003
				} else {
					switch (commonCode.getMiddleCode().toLowerCase()) {
					case "0002":
						//24)보고서 - 예산비목 코드
						if("2".equals(commonCode.getClassCode()) && "0002".equals(commonCode.getMiddleCode().toLowerCase())) {						
							
							query = em.createQuery(
									" select count(*) from ProgramReportCost prc where prc.budgetSeq =:budgetSeq ");
							query.setParameter("budgetSeq", Integer.parseInt(commonCode.getId()));
							count=(Long) query.getSingleResult();
							LOG.debug("보고서 - 예산비목 코드   count : " + count);
							checkCount +=count;
						}
						break;
					case "0003":							
						//25)총사업비 신청 상태
						if("2".equals(commonCode.getClassCode()) && "0003".equals(commonCode.getMiddleCode().toLowerCase())) {						
							query = em.createQuery(
									" select count(*) from BudgetPlan bp where bp.status =:status ");
							query.setParameter("status", Integer.parseInt(commonCode.getId()));
							count=(Long) query.getSingleResult();
							LOG.debug("총사업비 신청 상태 정보  count : " + count);
							checkCount +=count;
						}
						break;

					default:
						break;
					}
				}
				
				LOG.debug(" 전체 사용 count : " + checkCount);
			}				
		
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error(" checkDeletable commoncode error : "  + e.getMessage());		
		}
		
		return checkCount;
		
	}
		
}
