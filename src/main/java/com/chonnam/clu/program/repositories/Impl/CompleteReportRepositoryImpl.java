package com.chonnam.clu.program.repositories.Impl;

import java.util.ArrayList;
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

import com.chonnam.clu.program.dto.ProgramReportDto;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ReportType;
import com.chonnam.clu.program.repositories.custom.ProgressReportRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class CompleteReportRepositoryImpl implements ProgressReportRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(CompleteReportRepositoryImpl.class);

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
		List<ProgramReport> list = null;//
		List<ProgramReportDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			//사용여부 조건 - equal
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			
			//최종보고서만 대상
			//andMap.put("reportType" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			ReportType reportType=null;
			if(parameters.get("reporttype") != null && !"".equalsIgnoreCase(parameters.get("reporttype"))) {
				reportType = (Integer.parseInt(parameters.get("reporttype").toString()) == 0 ? ReportType.PROGRESS : ReportType.COMPLETE);
				andMap.put("reportType" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, reportType);
			}
			
			//차년도 조건-equal
			if(parameters.get("annual") != null && !"".equalsIgnoreCase(parameters.get("annual"))) {
				andMap.put("program.annual.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("annual"));
			}
			
			//대학교 조건-equal
			if(parameters.get("university") != null && !"".equalsIgnoreCase(parameters.get("university"))) {
				andMap.put("program.university.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("university"));
			}
			//지원과정(트랙) 조건 - equal
			if(parameters.get("course") != null && !"".equalsIgnoreCase(parameters.get("course"))) {
				andMap.put("program.course.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("course"));
			}
			
			//개설자 조건
			if(parameters.get("staff") != null && !"".equalsIgnoreCase(parameters.get("staff"))) {
				andMap.put("program.staff.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("staff"));
			}
			
			//개설자 이름 조건
			if(parameters.get("staffname") != null && !"".equalsIgnoreCase(parameters.get("staffname"))) {
				andMap.put("program.staff.name" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("staffname"));
			}
			
			//프로그램이름-name-like
			if(parameters.get("name") != null && !"".equalsIgnoreCase(parameters.get("name"))) {
				andMap.put("program.name" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("name"));				
			}
			
			//프로그램 상태 - equal
			if(parameters.get("status") != null && !"".equalsIgnoreCase(parameters.get("status"))) {
				andMap.put("program.programStatus" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("status"));				
			}
			
			
			//차수-degree-like(중간보고서인 경우만 적용)
			if(parameters.get("reporttype") == null || "0".equalsIgnoreCase(parameters.get("reporttype"))) {				
				if(parameters.get("degree") != null && !"".equalsIgnoreCase(parameters.get("degree"))) {
					andMap.put("degree" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("degree"));				
				}
			}

			//레포트용 목록 조회여부 체크
			List<Integer> programStatusList = new ArrayList<Integer>();
			if(parameters.get("report") != null && "1".equalsIgnoreCase(parameters.get("report"))) {
				programStatusList.add(5);		//상태-접수(5), 진행중(12)
				programStatusList.add(12);			
				andMap.put("program.programStatus" + QueryBuilder.SPLIT_KEY + QueryBuilder.IN_LONG, programStatusList);
			}			
			
			//프로그램 활동 수기용 조회조건 - 활동수기 테이블에 자료가 있는 자료만 표시
			if(parameters.get("review") != null && "1".equalsIgnoreCase(parameters.get("review"))) {
				andMap.put("program.reviewStudentCount" + QueryBuilder.SPLIT_KEY + QueryBuilder.NUMBER_GREATER_THAN, 0);				
			}
			
			//프로그램  만족도 조회조건 - 만족도 테이블에 자료가 있는 자료만 표시
			if(parameters.get("satisfaction") != null && "1".equalsIgnoreCase(parameters.get("satisfaction"))) {
				andMap.put("program.satisfactionCount" + QueryBuilder.SPLIT_KEY + QueryBuilder.NUMBER_GREATER_THAN, 0);				
			}
			
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, ProgramReport.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, ProgramReport.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				ProgramReport programReport = list.get(i);

				ProgramReportDto dto = new ProgramReportDto(programReport.getSeq(), programReport.getId(),
						programReport.getName(), programReport.getNameEn(), programReport.getSubmitDate(),
						programReport.getSender(), programReport.getSenderGroup(), programReport.getSenderPhone(),
						programReport.getSenderPosition(), programReport.getReportType(), programReport.getDegree(),
						programReport.getFlag(), programReport.getContent(), programReport.getProgram(),
						programReport.getProgramReportCosts(), programReport.getImages(),
						programReport.getProgramReportFiles(), programReport.getNote(), programReport.getUseClass(),
						programReport.getInserted(), programReport.getInsertedId(), programReport.getInsertedIp(),
						programReport.getUpdated(), programReport.getUpdatedId(), programReport.getUpdatedIp());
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
	
}
