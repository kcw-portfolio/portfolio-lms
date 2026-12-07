package com.chonnam.clu.program.repositories.Impl;

import java.lang.reflect.Field;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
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
import javax.persistence.criteria.ParameterExpression;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.chonnam.clu.program.dto.StaffMenuDto;
import com.chonnam.clu.program.models.StaffMenu;
import com.chonnam.clu.program.repositories.custom.StaffMenuRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class StaffMenuRepositoryImpl implements StaffMenuRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(StaffMenuRepositoryImpl.class);
	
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
		List<StaffMenu> list = null;//
		List<StaffMenuDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");		
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			Date startDate = null;
			Date endDate = null;
			
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			//시작일자(start) 시간 부분 채우기
			if(parameters.get("start") != null && !"".equalsIgnoreCase(parameters.get("start"))) {
				try {
					startDate =  transFormat.parse(parameters.get("start") + " 00:00:00");
				} catch (ParseException e) {
					e.printStackTrace();
				}
			}
			
			//종료일자(end) 시간 부분 채우기
			if(parameters.get("end") != null && !"".equalsIgnoreCase(parameters.get("end"))) {
				try {
					endDate =  transFormat.parse(parameters.get("end") + " 00:00:00");
				} catch (ParseException e) {
					e.printStackTrace();
				}
			}
			
			if(parameters.get("start") != null && !"".equalsIgnoreCase(parameters.get("start")) && parameters.get("end") != null && !"".equalsIgnoreCase(parameters.get("end"))) {
				andMap.put("startDate" + QueryBuilder.SPLIT_KEY + QueryBuilder.LESS_THAN_EQUAL, endDate);
				andMap.put("endDate" + QueryBuilder.SPLIT_KEY + QueryBuilder.GREATER_THAN_EQUAL, startDate);

				/*
				- start 일자와 end 일자가 전체 기간(DB의 startdate와 enddate)을 포함
				andPredicates.add(
						criteriaBuilder.greaterThanOrEqualTo(root.get("startDate"), startDate));
				andPredicates.add(
						criteriaBuilder.lessThanOrEqualTo(root.get("endDate"), endDate));
				*/	
				//수정필요
				//날짜 조건
				/*
				//1)start 일자와 end 일자가 DB의  startdate 사이에 있음
				ParameterExpression<Date> startDate1 = criteriaBuilder.parameter(Date.class);
				Predicate exp1 = criteriaBuilder.greaterThan(root.get("endDate"), endDate);
				ParameterExpression<Date> endDate1 = criteriaBuilder.parameter(Date.class);
				Predicate exp2 = criteriaBuilder.lessThanOrEqualTo(root.get("startDate"), endDate);
				Predicate and1 = criteriaBuilder.and(exp1, exp2);
				
				//2)start 일자와 end 일자가 DB의  enddate 사이에 있음
				ParameterExpression<Date> startDate2 = criteriaBuilder.parameter(Date.class);
				Predicate exp3 = criteriaBuilder.greaterThan(root.get("endDate"), startDate);
				ParameterExpression<Date> endDate2 = criteriaBuilder.parameter(Date.class);
				Predicate exp4 = criteriaBuilder.lessThanOrEqualTo(root.get("startDate"), startDate);
				Predicate and2 = criteriaBuilder.and(exp3, exp4);
				
				//3)start 일자와 end 일자가 전체 기간(DB의 startdate와 enddate)을 포함
				ParameterExpression<Date> startDate3 = criteriaBuilder.parameter(Date.class);
				Predicate exp5 = criteriaBuilder.greaterThanOrEqualTo(root.get("startDate"), startDate);
				ParameterExpression<Date> endDate3 = criteriaBuilder.parameter(Date.class);
				Predicate exp6 = criteriaBuilder.lessThanOrEqualTo(root.get("endDate"), endDate);
				Predicate and3 = criteriaBuilder.and(exp5, exp6);
				
				//각 조건 결합
				andPredicates.add(criteriaBuilder.or(and1, and2, and3));
				*/
				
			} else {
				
				if(parameters.get("start") != null && !"".equalsIgnoreCase(parameters.get("start"))){					
					//start 일자가 기간(DB의 startdate와 enddate) 내에 있음
					/*
					andPredicates.add(
							criteriaBuilder.lessThanOrEqualTo(root.get("startDate"), startDate));
					andPredicates.add(
							criteriaBuilder.greaterThanOrEqualTo(root.get("endDate"), startDate));
					*/					
					andMap.put("startDate" + QueryBuilder.SPLIT_KEY + QueryBuilder.LESS_THAN_EQUAL, startDate);		//사전모집시작일시
					andMap.put("endDate" + QueryBuilder.SPLIT_KEY + QueryBuilder.GREATER_THAN_EQUAL, startDate);	//사전모집종료일시
					
				} else if(parameters.get("end") != null && !"".equalsIgnoreCase(parameters.get("end"))){					
					//end 일자가 기간(DB의 startdate와 enddate) 내에 있음
					/*
					andPredicates.add(
							criteriaBuilder.lessThanOrEqualTo(root.get("startDate"), endDate));
					andPredicates.add(
							criteriaBuilder.greaterThanOrEqualTo(root.get("endDate"), endDate));
					*/
					andMap.put("startDate" + QueryBuilder.SPLIT_KEY + QueryBuilder.LESS_THAN_EQUAL, endDate);		//사전모집시작일시
					andMap.put("endDate" + QueryBuilder.SPLIT_KEY + QueryBuilder.GREATER_THAN_EQUAL, endDate);		//사전모집종료일시
				}
			}
			
			
			
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, StaffMenu.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, StaffMenu.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				StaffMenu staffMenu = list.get(i);

				StaffMenuDto dto = new StaffMenuDto(staffMenu.getSeq(), staffMenu.getStaff(),
						staffMenu.getMenuFunction(), staffMenu.getValue(), staffMenu.getNote(), staffMenu.getUseClass(),
						staffMenu.getInserted(), staffMenu.getInsertedId(), staffMenu.getInsertedIp(),
						staffMenu.getUpdated(), staffMenu.getUpdatedId(), staffMenu.getUpdatedIp());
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
