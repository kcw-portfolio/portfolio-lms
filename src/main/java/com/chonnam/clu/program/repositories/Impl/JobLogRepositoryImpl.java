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
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.chonnam.clu.program.dto.JobLogDto;
import com.chonnam.clu.program.dto.JobLogDto;
import com.chonnam.clu.program.models.JobLog;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.JobLog;
import com.chonnam.clu.program.repositories.custom.JobLogRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class JobLogRepositoryImpl implements JobLogRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(JobLogRepositoryImpl.class);
	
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
		List<JobLog> list = null;//
		List<JobLogDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");		
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			Date startDate = null;
			Date endDate = null;
			Date currentDatetime = new Date();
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
				andMap.put("inserted" + QueryBuilder.SPLIT_KEY + QueryBuilder.GREATER_THAN_EQUAL, startDate);
				andMap.put("inserted" + QueryBuilder.SPLIT_KEY + QueryBuilder.LESS_THAN_EQUAL, endDate);
				
			} else {
				
				//JobLog 등록일시 (start~ 현재시간)
				if(parameters.get("start") != null && !"".equalsIgnoreCase(parameters.get("start"))){					
					andMap.put("inserted" + QueryBuilder.SPLIT_KEY + QueryBuilder.GREATER_THAN_EQUAL, startDate);	
					andMap.put("inserted" + QueryBuilder.SPLIT_KEY + QueryBuilder.LESS_THAN_EQUAL, currentDatetime);
					
					//JobLog 등록일시 (현재시간~end)
				} else if(parameters.get("end") != null && !"".equalsIgnoreCase(parameters.get("end"))){					
					andMap.put("inserted" + QueryBuilder.SPLIT_KEY + QueryBuilder.GREATER_THAN_EQUAL, currentDatetime);
					andMap.put("inserted" + QueryBuilder.SPLIT_KEY + QueryBuilder.LESS_THAN_EQUAL, endDate);		
				}
			}
			
			//테이블 비교
			if(parameters.get("table") != null && !"".equalsIgnoreCase(parameters.get("table"))) {
				andMap.put("tableName" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("table").toUpperCase());	
			}
			
			//작업 종류(CRUD)
			if(parameters.get("kind") != null && !"".equalsIgnoreCase(parameters.get("kind"))) {
				andMap.put("jobKind" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("kind").toUpperCase());	
			}
			
			//등록자 비교
			if(parameters.get("id") != null && !"".equalsIgnoreCase(parameters.get("id"))) {
				andMap.put("insertedId" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("id"));	
			}
			
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, JobLog.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, JobLog.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				JobLog jobLog = list.get(i);

				JobLogDto dto = new JobLogDto(jobLog.getSeq(), jobLog.getTableName(), jobLog.getJobKind(),
						jobLog.getJsonLogData(), jobLog.getLogData(), jobLog.getInserted(), jobLog.getInsertedId(),
						jobLog.getInsertedIp());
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
