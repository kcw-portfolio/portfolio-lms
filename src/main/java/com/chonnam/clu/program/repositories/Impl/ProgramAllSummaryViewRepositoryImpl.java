package com.chonnam.clu.program.repositories.Impl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.chonnam.clu.program.models.views.ProgramAllSummaryView;
import com.chonnam.clu.program.repositories.custom.ProgramAllSummaryViewRepositoryCustom;
import com.chonnam.clu.program.views.dto.ProgramAllSummaryViewDto;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class ProgramAllSummaryViewRepositoryImpl implements ProgramAllSummaryViewRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(ProgramAllSummaryViewRepositoryImpl.class);
	
	@PersistenceContext
	private EntityManager em;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = getAll(searchParam, parameters);
		return t;
	}

	private <T> T getAll(SearchParam searchParam, Map<String, String> parameters) {
		// TODO Auto-generated method stub
		T t = null;
		List<ProgramAllSummaryView> list = new ArrayList<ProgramAllSummaryView>();//
		List<ProgramAllSummaryViewDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");		
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			Map<String, String> sort = new LinkedHashMap<>();
			Date startDate = null;
			Date endDate = null;
			
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			
			/*
			List<Integer> programStatusList = new ArrayList<Integer>();
			programStatusList.add(0);		//상태-온라인 신청
			programStatusList.add(1);		//상태-마감
			programStatusList.add(2);		//상태-신청
			programStatusList.add(3);		//상태-승인
			programStatusList.add(4);		//상태-미승인			
			programStatusList.add(5);		//상태-접수(5)
			programStatusList.add(6);		//상태-반려(6)
			programStatusList.add(12);		//상태-진행중(12)
			programStatusList.add(14);		//상태-종료(14)
			*/
			
			//구분 : 프로그램, 장학금
			if(parameters.get("gub") != null && !"".equalsIgnoreCase(parameters.get("gub"))) {
				andMap.put("gub" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("gub"));				
			}
			//차년도 조건-equal
			if(parameters.get("annual") != null && !"".equalsIgnoreCase(parameters.get("annual"))) {
				andMap.put("annualSeq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("annual"));
			}
			//대학교 조건-equal
			if(parameters.get("university") != null && !"".equalsIgnoreCase(parameters.get("university"))) {
				andMap.put("universitySeq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("university"));
			}
			//지원과정(트랙) 조건 - equal
			if(parameters.get("course") != null && !"".equalsIgnoreCase(parameters.get("course"))) {
				andMap.put("courseSeq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("course"));
			}			
			
			//프로그램 상태 조건
			if(parameters.get("prgramstatus") != null && !"".equalsIgnoreCase(parameters.get("prgramstatus"))) {
				andMap.put("programStatus" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, Integer.parseInt(parameters.get("prgramstatus").toString()));	
//			} else {				
//				andMap.put("programStatus" + QueryBuilder.SPLIT_KEY + QueryBuilder.IN_LONG, programStatusList);
			}
			
			//프로그램 이름(상)+프로그램이름(하) 조건 - equal
			if(parameters.get("topandbottom") != null && !"".equalsIgnoreCase(parameters.get("topandbottom"))) {
				andMap.put("programTopBottomId" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("topandbottom"));
			}

			//단위사업 조건 - equal
			if(parameters.get("businessprogram") != null && !"".equalsIgnoreCase(parameters.get("businessprogram"))) {
				andMap.put("programBusinessSeq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("businessprogram"));
			}

			//프로그램 분류
			if(parameters.get("programclassification") != null && !"".equalsIgnoreCase(parameters.get("programclassification"))) {
				andMap.put("programClassificationSeq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("programclassification"));				
			}
			
			//호-접수순서-like
			if(parameters.get("receiptdateseq") != null && !"".equalsIgnoreCase(parameters.get("receiptdateseq"))) {
				andMap.put("receiptDateSeqString" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("receiptdateseq"));
			}
			
			//프로그램이름-name-like
			if(parameters.get("name") != null && !"".equalsIgnoreCase(parameters.get("name"))) {
				andMap.put("name" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("name"));				
			}			
			
			//프로그램 기간
			if(parameters.get("start") != null 
					&& !"".equalsIgnoreCase(parameters.get("start")) 
					&& parameters.get("end") != null 
					&& !"".equalsIgnoreCase(parameters.get("end"))) {
				
				//시작일자(start) 시간 부분 채우기, 종료일자(end) 시간 부분 채우기
				try {
					startDate =  transFormat.parse(parameters.get("start") + " 00:00:00");
					endDate =  transFormat.parse(parameters.get("end") + " 00:00:00");
				} catch (ParseException e) {
					e.printStackTrace();
				}
				andMap.put("scheduleStartDate" + QueryBuilder.SPLIT_KEY + QueryBuilder.LESS_THAN_EQUAL, endDate);
				andMap.put("scheduleEndDate" + QueryBuilder.SPLIT_KEY + QueryBuilder.GREATER_THAN_EQUAL, startDate);
			}
			
			//협력 기관/산업체
			if(parameters.get("relation") != null && !"".equalsIgnoreCase(parameters.get("relation"))) {
				andMap.put("relationName" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("relation"));				
			}
			
			//협력 기관/산업체 -협력내용 - 기관 역할
			if(parameters.get("cooperation") != null && !"".equalsIgnoreCase(parameters.get("cooperation"))) {
				andMap.put("cooperationName" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("cooperation"));				
			}
			
			//정렬순서
			Integer ordertype = 1;		//기본 최신 순 정렬
			if(parameters.get("ordertype") != null && !"".equalsIgnoreCase(parameters.get("ordertype"))) {				
				ordertype = Integer.parseInt(parameters.get("ordertype").toString());
			}
			
			//프로그램Seq-programSeq-equal
			if(parameters.get("programseq") != null && !"".equalsIgnoreCase(parameters.get("programseq"))) {
				andMap.put("programSeq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("programseq"));				
			}
			
			//프로그램 코드 조건-like
			if(parameters.get("programcode") != null && !"".equalsIgnoreCase(parameters.get("programcode"))) {
				andMap.put("programCode" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("programcode"));
			}
			
			//개설신청자 조건
			if(parameters.get("staff") != null && !"".equalsIgnoreCase(parameters.get("staff"))) {
				andMap.put("staffSeq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("staff"));
			}
			
			//개설자신청자 이름 조건
			if(parameters.get("staffname") != null && !"".equalsIgnoreCase(parameters.get("staffname"))) {
				andMap.put("staffName" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("staffname"));
			}			
			
			//프로그램  사업이름
			if(parameters.get("programbusines") != null && !"".equalsIgnoreCase(parameters.get("programbusines"))) {
				andMap.put("programBusinessSeq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("programbusines"));				
			}		
			
			//프로그램  이름 (상)
			if(parameters.get("programtop") != null && !"".equalsIgnoreCase(parameters.get("programtop"))) {
				andMap.put("programTopSeq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("programtop"));				
			}
		
			//프로그램  이름(하)
			if(parameters.get("programbottom") != null && !"".equalsIgnoreCase(parameters.get("programbottom"))) {
				andMap.put("programBottomSeq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("programbottom"));				
			}
			
			//프로그램 비목
			if(parameters.get("programbudget") != null && !"".equalsIgnoreCase(parameters.get("programbudget"))) {
				andMap.put("programBudgetSeq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("programbudget"));				
			}
			
			//예산 비목
			if(parameters.get("budget") != null && !"".equalsIgnoreCase(parameters.get("budget"))) {
				andMap.put("budgetSeq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("budget"));				
			}

			//보기 타입에 의한 정렬 처리	- 합계(summary)관련 부분만 무조건 처리됨	
			if(parameters.get("viewtype") != null && !"".equalsIgnoreCase(parameters.get("viewtype"))) {				
				switch (parameters.get("viewtype")) {
				case "receipt":
					sort.put("annualName", "asc");
					sort.put("universityName", "asc");
					sort.put("courseSeq", "asc");
					sort.put("receiptDate", ordertype == 1 ? "desc" : "asc");
					sort.put("name", "asc");
					sort.put("reportType", "asc");
					sort.put("degree", "asc");
					sort.put("classification", "asc");
					sort.put("budgetName", "asc");
					sort.put("gub", "desc");			//program -> award 순으로 표시
					break;
					
				case "program":
					sort.put("annualName", "asc");
					sort.put("universityName", "asc");
					sort.put("courseSeq", "asc");
					sort.put("name", "asc");
					sort.put("reportType", "asc");
					sort.put("degree", "asc");
					sort.put("classification", "asc");
					sort.put("budgetName", "asc");
					sort.put("receiptDate", ordertype == 1 ? "desc" : "asc");		
					sort.put("gub", "desc");			//program -> award 순으로 표시
					break;
					
				case "budget":
					sort.put("annualName", "asc");
					sort.put("universityName", "asc");
					sort.put("courseSeq", "asc");
					sort.put("name", "asc");
					sort.put("reportType", "asc");
					sort.put("degree", "asc");
					sort.put("classification", "asc");
					sort.put("budgetName", "asc");
					sort.put("receiptDate", ordertype == 1 ? "desc" : "asc");	
					sort.put("gub", "desc");			//program -> award 순으로 표시
					break;
					
				case "indivisual":
					sort.put("annualName", "asc");
					sort.put("universityName", "asc");
					sort.put("courseSeq", "asc");
					sort.put("name", "asc");
					sort.put("reportType", "asc");
					sort.put("degree", "asc");
					sort.put("classification", "asc");
					sort.put("budgetName", "asc");
					sort.put("receiptDate", ordertype == 1 ? "desc" : "asc");	
					sort.put("gub", "desc");			//program -> award 순으로 표시
					break;
					
				case "summary":
					sort.put("annualName", "asc");
					sort.put("universityName", "asc");
					sort.put("courseSeq", "asc");
					sort.put("name", "asc");
					sort.put("reportType", "asc");
					sort.put("degree", "asc");
					sort.put("classification", "asc");
					sort.put("budgetName", "asc");
					sort.put("receiptDate", ordertype == 1 ? "desc" : "asc");	
					sort.put("gub", "desc");			//program -> award 순으로 표시
					break;
					
					
				default:
					sort.put("annualName", "asc");
					sort.put("universityName", "asc");
					sort.put("courseSeq", "asc");
					sort.put("receiptDate", ordertype == 1 ? "desc" : "asc");
					sort.put("name", "asc");
					sort.put("reportType", "asc");
					sort.put("degree", "asc");
					sort.put("classification", "asc");
					sort.put("budgetName", "asc");
					sort.put("gub", "desc");			//program -> award 순으로 표시
					break;
				}
			}
			
			searchParam.setSort(sort);
			
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, ProgramAllSummaryView.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, ProgramAllSummaryView.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				ProgramAllSummaryView programAllSummaryView = list.get(i);
				ProgramAllSummaryViewDto dto = new ProgramAllSummaryViewDto(programAllSummaryView.getSeq(),
						programAllSummaryView.getNo(), programAllSummaryView.getProgramSeq(),
						programAllSummaryView.getId(), programAllSummaryView.getName(),
						programAllSummaryView.getNameEn(), programAllSummaryView.getAnnualSeq(),
						programAllSummaryView.getAnnualName(), programAllSummaryView.getUniversitySeq(),
						programAllSummaryView.getUniversityCode(), programAllSummaryView.getUniversityName(),
						programAllSummaryView.getCourseSeq(), programAllSummaryView.getCourseCode(),
						programAllSummaryView.getCourseName(), programAllSummaryView.getScheduleStartDate(),
						programAllSummaryView.getScheduleEndDate(), programAllSummaryView.getPeriod(),
						programAllSummaryView.getProgramCode(), programAllSummaryView.getProgramStatus(),
						programAllSummaryView.getProgramStatusName(), programAllSummaryView.getApplyDate(),
						programAllSummaryView.getStaffSeq(), programAllSummaryView.getStaffName(),
						programAllSummaryView.getApproveDate(), programAllSummaryView.getApproveStaffSeq(),
						programAllSummaryView.getApproveStaffName(), programAllSummaryView.getApproveDescription(),
						programAllSummaryView.getReceiptDate(), programAllSummaryView.getReceiptDateSeq(),
						programAllSummaryView.getReceiptDateSeqString(), programAllSummaryView.getReceiptStaffSeq(),
						programAllSummaryView.getReceiptStaffName(), programAllSummaryView.getReceiptDescription(),
						programAllSummaryView.getMemberCount(), programAllSummaryView.getTotalCount(),
						programAllSummaryView.getRelationName(), programAllSummaryView.getCooperationSeq(),
						programAllSummaryView.getCooperationName(),
						programAllSummaryView.getProgramClassificationSeq(),
						programAllSummaryView.getProgramClassificationName(),
						programAllSummaryView.getBusinessProgramSeq(),
						programAllSummaryView.getBusinessProgramName(),
						programAllSummaryView.getProgramBusinessSeq(), programAllSummaryView.getProgramBusinessId(),
						programAllSummaryView.getProgramBusinessName(), programAllSummaryView.getProgramTopSeq(),
						programAllSummaryView.getProgramTopId(), programAllSummaryView.getProgramTopName(),
						programAllSummaryView.getProgramBottomSeq(), programAllSummaryView.getProgramBottomId(),
						programAllSummaryView.getProgramBottomName(), programAllSummaryView.getProgramTopBottomId(),
						programAllSummaryView.getEtcParticipant(), programAllSummaryView.getNote(),
						programAllSummaryView.getUseClass(), programAllSummaryView.getInserted(),
						programAllSummaryView.getInsertedId(), programAllSummaryView.getInsertedIp(),
						programAllSummaryView.getUpdated(), programAllSummaryView.getUpdatedId(),
						programAllSummaryView.getUpdatedIp(),programAllSummaryView.getTotalAmount(), 
						programAllSummaryView.getBudgetPlanSeq(),
						programAllSummaryView.getBudgetPlanDetailSeq(), programAllSummaryView.getProgramBudgetSeq(),
						programAllSummaryView.getProgramBudgetName(),
						programAllSummaryView.getProgramBudgetAmount(), programAllSummaryView.getProgramReportSeq(),
						programAllSummaryView.getReportType(), programAllSummaryView.getReportTypeName(),
						programAllSummaryView.getDegree(), programAllSummaryView.getProgramContent(),
						programAllSummaryView.getReportTotalAmount(), programAllSummaryView.getDetailSeq(),
						programAllSummaryView.getDetaiNo(), programAllSummaryView.getDetailName(),
						programAllSummaryView.getType(), programAllSummaryView.getTypeName(),
						programAllSummaryView.getAwardApplyOrganization(),
						programAllSummaryView.getAwardApplyName(), programAllSummaryView.getAwardApplyPhone(),
						programAllSummaryView.getAwardApplyStatus(),
						programAllSummaryView.getAwardApplyStatusName(),
						programAllSummaryView.getAwardApplyBusinessTeam(),
						programAllSummaryView.getAwardApplyTotalAmount(),
						programAllSummaryView.getAwardApplyDetailUniversityName(),
						programAllSummaryView.getAwardApplyDetailCourseName(),
						programAllSummaryView.getAwardApplyDetailDepartmentName(),
						programAllSummaryView.getAwardApplyDetailStudentName(),
						programAllSummaryView.getAwardApplyDetailStudentNo(),
						programAllSummaryView.getAwardApplyDetailPhone(),
						programAllSummaryView.getAwardApplyDetailEmail(),
						programAllSummaryView.getAwardApplyDetailBank(),
						programAllSummaryView.getAwardApplyDetailAccount(), programAllSummaryView.getGub(),
						programAllSummaryView.getGubName(), programAllSummaryView.getClassification(),
						programAllSummaryView.getClassificationName(), programAllSummaryView.getBudgetSeq(),
						programAllSummaryView.getBudgetName(), programAllSummaryView.getAmount(),
						programAllSummaryView.getProgramReviewCount(), programAllSummaryView.getSatisfactionCount(),
						programAllSummaryView.getData());
				list2.add(dto);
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
		
}
