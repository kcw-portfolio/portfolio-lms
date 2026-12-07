package com.chonnam.clu.budget.repositories.Impl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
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

import com.chonnam.clu.budget.dto.BudgetPlanDto;
import com.chonnam.clu.budget.models.BudgetPlan;
import com.chonnam.clu.budget.repositories.custom.BudgetPlanRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class BudgetPlanRepositoryImpl implements BudgetPlanRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(BudgetPlanRepositoryImpl.class);
	
	@PersistenceContext
	private EntityManager em;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = getAll(searchParam, parameters);
		return t;
	}

	private <T> T getAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = null;
		List<BudgetPlan> list = null;//
		List<BudgetPlanDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");		
		
		try {
			Date startDate = null;
			Date endDate = null;
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			andMap.put("useClass", 1);
			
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
			
			//신청자 조건
			if(parameters.get("staff") != null && !"".equalsIgnoreCase(parameters.get("staff"))) {
				andMap.put("staff.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("staff"));
			}
			
			//사업이름
			if(parameters.get("name") != null && !"".equalsIgnoreCase(parameters.get("name"))) {
				andMap.put("name" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("name"));
			}
			
			//신청자 이름 조건
			if(parameters.get("staffname") != null && !"".equalsIgnoreCase(parameters.get("staffname"))) {
				//andMap.put("staff.name" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("staffname"));
				andMap.put("staffName" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("staffname"));
			}
			
			//총사업비 지급 신청서 상태
			if(parameters.get("status") != null && !"".equalsIgnoreCase(parameters.get("status"))) {
				andMap.put("status" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("status"));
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
				andMap.put("annual.startDate" + QueryBuilder.SPLIT_KEY + QueryBuilder.LESS_THAN_EQUAL, endDate);
				andMap.put("annual.endDate" + QueryBuilder.SPLIT_KEY + QueryBuilder.GREATER_THAN_EQUAL, startDate);
			}
			
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, BudgetPlan.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				System.out.println("No CountResults...");
				// LOG.debug("No CountResults...");
			}
			// ---------------------------------------------------------------

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, BudgetPlan.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}

			list = q.getResultList();
			for (int i = 0; i < list.size(); i++) {
				BudgetPlan budgetPlan = list.get(i);

				BudgetPlanDto dto = new BudgetPlanDto(budgetPlan.getSeq(), budgetPlan.getAnnual(),
						budgetPlan.getUniversity(), budgetPlan.getCourse(), budgetPlan.getStaff(),
						budgetPlan.getStaffJobTitle(), budgetPlan.getStaffName(), budgetPlan.getName(),
						budgetPlan.getStatus(), budgetPlan.getBudgetAmount(), budgetPlan.getBudgetRemain(),
						budgetPlan.getBudgetTotalAmount(), budgetPlan.getBudgetTotalRemain(), budgetPlan.getNote(),
						budgetPlan.getUseClass(), budgetPlan.getInserted(), budgetPlan.getInsertedId(),
						budgetPlan.getInsertedIp(), budgetPlan.getUpdated(), budgetPlan.getUpdatedId(),
						budgetPlan.getUpdatedIp());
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
