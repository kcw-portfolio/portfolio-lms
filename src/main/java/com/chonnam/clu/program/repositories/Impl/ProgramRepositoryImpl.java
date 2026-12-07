package com.chonnam.clu.program.repositories.Impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.chonnam.clu.program.dto.ProgramDto;
import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.program.repositories.AnnualRepository;
import com.chonnam.clu.program.repositories.CommonCodeRepository;
import com.chonnam.clu.program.repositories.ProgramApplyRepository;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.program.repositories.custom.ProgramRepositoryCustom;
import com.chonnam.clu.program.services.ProgramService;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class ProgramRepositoryImpl implements ProgramRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(ProgramRepositoryImpl.class);

	@PersistenceContext
	private EntityManager em;
	
	@Autowired
	private ProgramRepository programRepository;
	
	@Autowired
	private CommonCodeRepository commonCodeRepository;
	
	@Autowired
	private ProgramService programService;
	
	@Autowired
	private AnnualRepository annualRepository;
	
	@Autowired
	private ProgramApplyRepository programApplyRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = getAll(searchParam, parameters);
		return t;
	}

	@Override
	public <T> T findAllOnline(SearchParam searchParam, Map<String, String> parameters) {
		T t = getAllOnline(searchParam, parameters);
		return t;
	}
	
	private <T> T getAll(SearchParam searchParam, Map<String, String> parameters) {
		// TODO Auto-generated method stub
		T t = null;
		List<Program> list = null;//
		List<ProgramDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			//사용여부 조건 - equal
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			//차년도 조건-equal
			if(parameters.get("annual") != null && !"".equalsIgnoreCase(parameters.get("annual"))) {
				andMap.put("annual.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("annual"));
			}
			
			//대학교 조건-equal
			if(parameters.get("university") != null && !"".equalsIgnoreCase(parameters.get("university"))) {
				andMap.put("university.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("university"));
			}
			//지원과정(트랙) 조건 - equal
			if(parameters.get("course") != null && !"".equalsIgnoreCase(parameters.get("course"))) {
				andMap.put("course.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("course"));
			}
			
			//개설자 조건
			if(parameters.get("staff") != null && !"".equalsIgnoreCase(parameters.get("staff"))) {
				andMap.put("staff.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("staff"));
			}
			
			//개설자 이름 조건
			if(parameters.get("staffname") != null && !"".equalsIgnoreCase(parameters.get("staffname"))) {
				andMap.put("staff.name" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("staffname"));
			}
			
			//프로그램이름-name-like
			if(parameters.get("name") != null && !"".equalsIgnoreCase(parameters.get("name"))) {
				andMap.put("name" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("name"));				
			}
			
			//프로그램 상태 - equal
			if(parameters.get("status") != null && !"".equalsIgnoreCase(parameters.get("status"))) {
				andMap.put("programStatus" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("status"));				
			}
			
			//프로그램 변경 상태 - equal
			if(parameters.get("changestatus") != null && !"".equalsIgnoreCase(parameters.get("changestatus"))) {
				andMap.put("changeStatus" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("changestatus"));				
			}
			
			//레포트용 목록 조회여부 체크
			List<Integer> programStatusList = new ArrayList<Integer>();
			if(parameters.get("report") != null && "1".equalsIgnoreCase(parameters.get("report"))) {
				programStatusList.add(5);		//상태-접수(5), 진행중(12)
				programStatusList.add(12);			
				andMap.put("programStatus" + QueryBuilder.SPLIT_KEY + QueryBuilder.IN_LONG, programStatusList);
			}			
			
			//프로그램 활동 수기용 조회조건 - 활동수기 테이블에 자료가 있는 자료만 표시
			if(parameters.get("review") != null && "1".equalsIgnoreCase(parameters.get("review"))) {
				andMap.put("reviewStudentCount" + QueryBuilder.SPLIT_KEY + QueryBuilder.NUMBER_GREATER_THAN, 0);				
			}
			
			//프로그램  만족도 조회조건 - 만족도 테이블에 자료가 있는 자료만 표시
			if(parameters.get("satisfaction") != null && "1".equalsIgnoreCase(parameters.get("satisfaction"))) {
				andMap.put("satisfactionCount" + QueryBuilder.SPLIT_KEY + QueryBuilder.NUMBER_GREATER_THAN, 0);				
			}
			
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, Program.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, Program.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				Program program = list.get(i);

				ProgramDto dto = new ProgramDto(program.getSeq(), program.getId(), program.getName(),
						program.getNameEn(), program.getTitle(), program.getBodyType(), program.getBody(),
						program.getRecruitStartDate(), program.getRecruitEndDate(), program.getScheduleStartDate(),
						program.getScheduleEndDate(), program.getScheduleDate(), program.getDescription(), program.getProfessorName(),
						program.getPlace(), program.getMemberCount(), program.getApplyCount(),
						program.getChangeApplyCount(), program.getMemberConditionUniversity(),
						program.getMemberConditionCourse(), program.getMemberConditionDepartment(),
						program.getRelationName(), program.getCooperation(), program.getCooperationName(),
						program.getEtcParticipant(), program.getProgramClassification(), program.getBusinessProgram(),
						program.getAnnual(), program.getUniversity(), program.getCourse(), program.getCourseCode(),
						program.getCourseName(), program.getDepartment(), program.getProgramParent(),
						program.getApplyDate(), program.getStaff(), program.getCancelApplyDate(),
						program.getCancelApplyStaff(), program.getApproveDate(), program.getApproveStaff(),
						program.getApproveDescription(), program.getCancelApproveDate(),
						program.getCancelApproveStaff(), program.getCancelApproveDescription(),
						program.getReceiptDate(), program.getReceiptDateSeq(), program.getReceiptStaff(),
						program.getReceiptDescription(), program.getCancelReceiptDate(),
						program.getCancelReceiptStaff(), program.getCancelReceiptDescription(),
						program.getProgramCode(), program.getProgramStatus(), program.getProgramStatusName(),
						program.getOldProgramCode(), program.getOldProgramCodePeriod(), program.getOldProgramName(),
						program.getPlanBudgetTotalAmount(), program.getActive(), program.getBudgetPlanDetail(),
						program.getTemplateSatisfactionStartDate(), program.getTemplateSatisfactionEndDate(),
						program.getTemplateSatisfaction(), program.getSatisfactionCount(),
						program.getSatisfactionTotalPoint(), program.getAwardApplicable(), program.getNote(),
						program.getUseClass(), program.getInserted(), program.getInsertedId(), program.getInsertedIp(),
						program.getUpdated(), program.getUpdatedId(), program.getUpdatedIp(),program.convertToEnumMap(),program.getProgramChangeStatusName(),program.getChangeStatus(),
						program.getReviewStudentCount(), program.getReviewCount(),program.getProgramChangeCount());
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
		
	private <T> T getAllOnline(SearchParam searchParam, Map<String, String> parameters) {
		// TODO Auto-generated method stub
		T t = null;
		List<Program> list = null;//
		List<ProgramDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		Date currentDate = new Date();
		try {
			
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			Map<String, Object> greaterMap = new HashMap<>();
			Map<String, Object> lessMap = new HashMap<>();
			
			//날짜에 따른 차년도 조건 추가
			Annual annual  = annualRepository.findByCurrentDate(currentDate);			
			if(annual != null) {
				andMap.put("annual.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, annual.getSeq());
			} else {		
				LOG.error("getAllOnline error...... ");
				return null;
			}			
			//지원과정(트랙) 조건 - equal
			if(parameters.get("course") != null && !"".equalsIgnoreCase(parameters.get("course"))) {
				andMap.put("course.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("course"));
			}			
			
			List<Integer> programStatusList = new ArrayList<Integer>();
			programStatusList.add(0);		//상태-사전접수(0), 마감(1)
			programStatusList.add(1);			
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			andMap.put(/*"receiptStatus"*/"programStatus" + QueryBuilder.SPLIT_KEY + QueryBuilder.IN_LONG, programStatusList);								
			//andMap.put("recruitStartDate" + QueryBuilder.SPLIT_KEY + QueryBuilder.LESS_THAN_EQUAL, currentDate);			//사전모집시작일시
			//andMap.put("recruitEndDate" + QueryBuilder.SPLIT_KEY + QueryBuilder.GREATER_THAN, currentDate);				//사전모집종료일시
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, Program.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.info("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, Program.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				Program program = list.get(i);
				program.setActive(false);		//온라인 신청 불가
				//andMap.put("recruitStartDate" + QueryBuilder.SPLIT_KEY + QueryBuilder.LESS_THAN_EQUAL, currentDate);		//사전모집시작일시
				//andMap.put("recruitEndDate" + QueryBuilder.SPLIT_KEY + QueryBuilder.GREATER_THAN, currentDate);				//사전모집종료일시
				
				//온라인 신청 가능 이면 active 값 true로 반환-프로그램 상태가 0(사전모집)인 경우만
				if(program.getProgramStatus() != null && program.getProgramStatus() == 0) {					
					if( program.getRecruitStartDate() != null && program.getRecruitEndDate() != null) {					
						if(currentDate.compareTo(program.getRecruitStartDate()) >= 0 && currentDate.compareTo(program.getRecruitEndDate()) < 0){					
							program.setActive(true);
						}
					}
				}
					
				List<ProgramApply> programApplies  = programApplyRepository.findByProgram(program.getSeq());
				String programStudentList = "";
				for (int j = 0; j < programApplies.size(); j++) {
					programStudentList += programApplies.get(j).getStudent().getSeq() + (j==programApplies.size()-1 ? "" : ",") ;
				}				
				program.setNote(programStudentList);
				
				ProgramDto dto = new ProgramDto(program.getSeq(), program.getId(), program.getName(),
						program.getNameEn(), program.getTitle(), program.getBodyType(), program.getBody(),
						program.getRecruitStartDate(), program.getRecruitEndDate(), program.getScheduleStartDate(),
						program.getScheduleEndDate(), program.getScheduleDate(), program.getDescription(), program.getProfessorName(),
						program.getPlace(), program.getMemberCount(), program.getApplyCount(),
						program.getChangeApplyCount(), program.getMemberConditionUniversity(),
						program.getMemberConditionCourse(), program.getMemberConditionDepartment(),
						program.getRelationName(), program.getCooperation(), program.getCooperationName(),
						program.getEtcParticipant(), program.getProgramClassification(), program.getBusinessProgram(),
						program.getAnnual(), program.getUniversity(), program.getCourse(), program.getCourseCode(),
						program.getCourseName(), program.getDepartment(), program.getProgramParent(),
						program.getApplyDate(), program.getStaff(), program.getCancelApplyDate(),
						program.getCancelApplyStaff(), program.getApproveDate(), program.getApproveStaff(),
						program.getApproveDescription(), program.getCancelApproveDate(),
						program.getCancelApproveStaff(), program.getCancelApproveDescription(),
						program.getReceiptDate(), program.getReceiptDateSeq(), program.getReceiptStaff(),
						program.getReceiptDescription(), program.getCancelReceiptDate(),
						program.getCancelReceiptStaff(), program.getCancelReceiptDescription(),
						program.getProgramCode(), program.getProgramStatus(), program.getProgramStatusName(),
						program.getOldProgramCode(), program.getOldProgramCodePeriod(), program.getOldProgramName(),
						program.getPlanBudgetTotalAmount(), program.getActive(), program.getBudgetPlanDetail(),
						program.getTemplateSatisfactionStartDate(), program.getTemplateSatisfactionEndDate(),
						program.getTemplateSatisfaction(), program.getSatisfactionCount(),
						program.getSatisfactionTotalPoint(), program.getAwardApplicable(), program.getNote(),
						program.getUseClass(), program.getInserted(), program.getInsertedId(), program.getInsertedIp(),
						program.getUpdated(), program.getUpdatedId(), program.getUpdatedIp(),program.convertToEnumMap(),
						program.getProgramChangeStatusName(),program.getChangeStatus(),
						program.getReviewStudentCount(), program.getReviewCount(),program.getProgramChangeCount());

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

	@Override
	public List<ProgramDto> findProgramsForDashboardByCourse(Long trackSeq, Integer count) {
		
		
		List<ProgramDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();

			//역순으로 add
			for (int i = 4; i > 0; i--) {
				List<Program> list = null;//
				andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
				Query q = null;
				if(trackSeq != null && trackSeq == i) {
					andMap.put("course.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, trackSeq);
				} else {
					if(trackSeq != null) continue;
					andMap.put("course.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, i);
				}
				q = em.createQuery(QueryBuilder.getList(em, Program.class, null, andMap, orMap));
				q.setFirstResult(0).setMaxResults(count);					
				list = q.getResultList();

				LOG.debug("findProgramProgramsForDashboardByCourse Result list.size() : " + list.size());
				for (int j = 0; j < list.size(); j++) {
					Program program = list.get(j);

					ProgramDto dto = new ProgramDto(program.getSeq(), program.getId(), program.getName(),
							program.getNameEn(), program.getTitle(), program.getBodyType(), program.getBody(),
							program.getRecruitStartDate(), program.getRecruitEndDate(), program.getScheduleStartDate(),
							program.getScheduleEndDate(), program.getScheduleDate(), program.getDescription(), program.getProfessorName(),
							program.getPlace(), program.getMemberCount(), program.getApplyCount(),
							program.getChangeApplyCount(), program.getMemberConditionUniversity(),
							program.getMemberConditionCourse(), program.getMemberConditionDepartment(),
							program.getRelationName(), program.getCooperation(), program.getCooperationName(),
							program.getEtcParticipant(), program.getProgramClassification(),
							program.getBusinessProgram(), program.getAnnual(), program.getUniversity(),
							program.getCourse(), program.getCourseCode(), program.getCourseName(),
							program.getDepartment(), program.getProgramParent(), program.getApplyDate(),
							program.getStaff(), program.getCancelApplyDate(), program.getCancelApplyStaff(),
							program.getApproveDate(), program.getApproveStaff(), program.getApproveDescription(),
							program.getCancelApproveDate(), program.getCancelApproveStaff(),
							program.getCancelApproveDescription(), program.getReceiptDate(),
							program.getReceiptDateSeq(), program.getReceiptStaff(), program.getReceiptDescription(),
							program.getCancelReceiptDate(), program.getCancelReceiptStaff(),
							program.getCancelReceiptDescription(), program.getProgramCode(), program.getProgramStatus(),
							program.getProgramStatusName(), program.getOldProgramCode(),
							program.getOldProgramCodePeriod(), program.getOldProgramName(),
							program.getPlanBudgetTotalAmount(), program.getActive(), program.getBudgetPlanDetail(),
							program.getTemplateSatisfactionStartDate(), program.getTemplateSatisfactionEndDate(),
							program.getTemplateSatisfaction(), program.getSatisfactionCount(),
							program.getSatisfactionTotalPoint(), program.getAwardApplicable(), program.getNote(),
							program.getUseClass(), program.getInserted(), program.getInsertedId(),
							program.getInsertedIp(), program.getUpdated(), program.getUpdatedId(),
							program.getUpdatedIp(),program.convertToEnumMap(),program.getProgramChangeStatusName(),program.getChangeStatus(),
							program.getReviewStudentCount(), program.getReviewCount(),program.getProgramChangeCount());
					list2.add(j, dto);
				}
			}
			
			// -----------------------------------------------------------------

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
		return list2;
	}

	
	public List<ProgramDto> findProgramCountsForDashboardByCourse(Long trackSeq, Integer count) {
		
		
		List<ProgramDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();

			//역순으로 add
			for (int i = 4; i > 0; i--) {
				List<Program> list = null;//
				andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
				Query q = null;
				if(trackSeq != null && trackSeq == i) {
					andMap.put("course.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, trackSeq);
				} else {
					if(trackSeq != null) continue;
					andMap.put("course.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, i);
				}
				q = em.createQuery(QueryBuilder.getList(em, Program.class, null, andMap, orMap));
				q.setFirstResult(0).setMaxResults(count);					
				list = q.getResultList();

				LOG.debug("findProgramProgramsForDashboardByCourse Result list.size() : " + list.size());
				for (int j = 0; j < list.size(); j++) {
					Program program = list.get(j);

					ProgramDto dto = new ProgramDto(program.getSeq(), program.getId(), program.getName(),
							program.getNameEn(), program.getTitle(), program.getBodyType(), program.getBody(),
							program.getRecruitStartDate(), program.getRecruitEndDate(), program.getScheduleStartDate(),
							program.getScheduleEndDate(), program.getScheduleDate(), program.getDescription(), program.getProfessorName(),
							program.getPlace(), program.getMemberCount(), program.getApplyCount(),
							program.getChangeApplyCount(), program.getMemberConditionUniversity(),
							program.getMemberConditionCourse(), program.getMemberConditionDepartment(),
							program.getRelationName(), program.getCooperation(), program.getCooperationName(),
							program.getEtcParticipant(), program.getProgramClassification(),
							program.getBusinessProgram(), program.getAnnual(), program.getUniversity(),
							program.getCourse(), program.getCourseCode(), program.getCourseName(),
							program.getDepartment(), program.getProgramParent(), program.getApplyDate(),
							program.getStaff(), program.getCancelApplyDate(), program.getCancelApplyStaff(),
							program.getApproveDate(), program.getApproveStaff(), program.getApproveDescription(),
							program.getCancelApproveDate(), program.getCancelApproveStaff(),
							program.getCancelApproveDescription(), program.getReceiptDate(),
							program.getReceiptDateSeq(), program.getReceiptStaff(), program.getReceiptDescription(),
							program.getCancelReceiptDate(), program.getCancelReceiptStaff(),
							program.getCancelReceiptDescription(), program.getProgramCode(), program.getProgramStatus(),
							program.getProgramStatusName(), program.getOldProgramCode(),
							program.getOldProgramCodePeriod(), program.getOldProgramName(),
							program.getPlanBudgetTotalAmount(), program.getActive(), program.getBudgetPlanDetail(),
							program.getTemplateSatisfactionStartDate(), program.getTemplateSatisfactionEndDate(),
							program.getTemplateSatisfaction(), program.getSatisfactionCount(),
							program.getSatisfactionTotalPoint(), program.getAwardApplicable(), program.getNote(),
							program.getUseClass(), program.getInserted(), program.getInsertedId(),
							program.getInsertedIp(), program.getUpdated(), program.getUpdatedId(),
							program.getUpdatedIp(),program.convertToEnumMap(),program.getProgramChangeStatusName(),program.getChangeStatus(),
							program.getReviewStudentCount(), program.getReviewCount(),program.getProgramChangeCount());
					list2.add(j, dto);
				}
			}
			
			// -----------------------------------------------------------------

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
		return list2;
	}

	
	
	
	//프로그램 삭제 가능여부(테이블 사용여부 체크)
	@Override
	public Long checkDeletable(Long seq) {
		
		Long checkCount = null;
		try {
			
			checkCount =0L;
			Program program = programRepository.findBySeq(seq);
			if(program != null) {
				//수정필요
				Long count =0L;
				
				//1)프로그램 신청 정보 테이블 검색				
				Query query = em.createQuery(
						" select count(*) from ProgramApply pa where pa.program.seq =:programSeq ");
				query.setParameter("programSeq", program.getSeq());
				count = (Long) query.getSingleResult();
				LOG.info("프로그램 학생 참여 정보  count : " + count);
				checkCount +=count;
				
				//2)장학금 신청 정보 테이블 검색	
				query = em.createQuery(
						" select count(*) from AwardApply aa where aa.program.seq =:programSeq ");
				query.setParameter("programSeq", program.getSeq());
				count = (Long) query.getSingleResult();
				LOG.info("장학금 신청 정보  count : " + count);
				checkCount +=count;
				

				//3)프로그램 변경 정보 테이블 검색	
				query = em.createQuery(
						" select count(*) from ProgramChange pc where pc.program.seq =:programSeq ");
				query.setParameter("programSeq", program.getSeq());
				count = (Long) query.getSingleResult();
				LOG.info("프로그램 변경 정보  count : " + count);
				checkCount +=count;
				
				//4)프로그램 보고서 정보 테이블 검색	
				query = em.createQuery(
						" select count(*) from ProgramReport pc where pc.program.seq =:programSeq ");
				query.setParameter("programSeq", program.getSeq());
				count = (Long) query.getSingleResult();
				LOG.info("프로그램 보고서 정보  count : " + count);
				checkCount +=count;
				
				//5)프로그램 만족도 정보 테이블 검색	
				query = em.createQuery(
						" select count(*) from ProgramSatisfaction ps where ps.program.seq =:programSeq ");
				query.setParameter("programSeq", program.getSeq());
				count = (Long) query.getSingleResult();
				LOG.info("프로그램 만족도 정보  count : " + count);
				checkCount +=count;
				
				//프로그램 소요예산 정보 및 프로그램 세부 계획 세부 프로그램 정보는 프로그램 삭제시 삭제
				/*
				//6)프로그램 소요예산 정보 테이블 검색	
				query = em.createQuery(
						" select count(*) from ProgramPlanBudget ps where ps.program.seq =:programSeq ");
				query.setParameter("programSeq", program.getSeq());
				count = (Long) query.getSingleResult();
				LOG.info("프로그램 소요예산 정보  count : " + count);
				checkCount +=count;
				
				//7)프로그램 세부 계획 세부 프로그램 정보 테이블 검색	
				query = em.createQuery(
						" select count(*) from ProgramPlanDetail ps where ps.program.seq =:programSeq ");
				query.setParameter("programSeq", program.getSeq());
				count = (Long) query.getSingleResult();
				LOG.info("프로그램 세부 계획 세부 프로그램 정보  count : " + count);
				checkCount +=count;
				*/
			
				LOG.info(" 전체 사용 count : " + checkCount);
			}	
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error(" checkDeletable program error : "  + e.getMessage());		
		}
		
		return checkCount;
		
	}
}
