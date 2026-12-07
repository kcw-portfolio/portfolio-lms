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

import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.repositories.custom.StaffRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class StaffRepositoryImpl implements StaffRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(StaffRepositoryImpl.class);
	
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
		List<Staff> list = null;//
		List<StaffDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			
			//권한 등급조건
			if(parameters.get("level") != null && !"".equals(parameters.get("level"))){					
				andMap.put("level.id" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("level"));
			}
			
			//대학교 조건
			if(parameters.get("university") != null && !"".equals(parameters.get("university"))){					
				andMap.put("university.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("university"));
			}
			
			//트랙조건
			if(parameters.get("course") != null && !"".equals(parameters.get("course"))){					
				andMap.put("course.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("course"));
			}
			
			//학부/학과 조건
			if(parameters.get("department") != null && !"".equals(parameters.get("department"))){					
				andMap.put("department.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("department"));
			}
			
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, Staff.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, Staff.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				Staff staff = list.get(i);
				StaffDto dto = new StaffDto(staff.getSeq(), staff.getId(), staff.getPassword(), staff.getName(), 
						staff.getNameEn(), staff.getEmployeeNo(), staff.getPhone(), staff.getEmail(),				
						staff.getLevel(), staff.getNote(),
						staff.getUseClass(), staff.getInserted(), staff.getInsertedId(), staff.getInsertedIp(),
						staff.getUpdated(), staff.getUpdatedId(), staff.getUpdatedIp(),staff.getImageSign(),
						staff.getDepartment(),staff.getPositionName(),staff.getPositionCode(),staff.getInsertedPosition(),staff.getUniversity(),staff.getCourse());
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
