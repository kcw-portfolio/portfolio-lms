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

import com.chonnam.clu.program.dto.DepartmentDto;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.repositories.custom.DepartmentRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class DepartmentRepositoryImpl implements DepartmentRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(DepartmentRepositoryImpl.class);
	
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
		List<Department> list = null;//
		List<DepartmentDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			
			andMap.put("university.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("university"));
			andMap.put("course.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("course"));
			andMap.put("name" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("name"));

			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, Department.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, Department.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				Department department = list.get(i);
				
				DepartmentDto dto = new DepartmentDto(department.getSeq(), department.getId(), department.getName(),
						department.getNameEn(), department.getDisplayOrder(), department.getUniversity(), department.getKind(),
						department.getKindName(), department.getCourse(), department.getNote(), department.getUseClass(),
						department.getInserted(), department.getInsertedId(), department.getInsertedIp(),
						department.getUpdated(), department.getUpdatedId(), department.getUpdatedIp());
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
