package com.chonnam.clu.program.repositories.Impl;

import com.chonnam.clu.budget.dto.BudgetPlanDto;
import com.chonnam.clu.budget.models.BudgetPlan;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;
import org.springframework.core.GenericTypeResolver;
import org.springframework.data.jpa.repository.support.JpaEntityInformation;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.chonnam.clu.program.repositories.CustomRepository;

import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomRepositoryImpl<T, ID extends Serializable> extends SimpleJpaRepository<T, ID>
		implements CustomRepository<T, ID> {

	private final EntityManager entityManager;

	public CustomRepositoryImpl(JpaEntityInformation entityInformation, EntityManager entityManager) {
		super(entityInformation, entityManager);
		this.entityManager = entityManager;
	}

	@Override
	@Transactional
	public void refresh(T t) {
		entityManager.refresh(t);
	}

	@Override
	public <T> T findAllWithSearchParam(Map<String, String> parameters, Class<T> tClass) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T satisfactionTemplates= null;
		try {
			searchParam = searchParameterSet.setParams(parameters, null);
		} catch (Exception e) {
			e.printStackTrace();
		}
		T t = null;
		//Class<T>[] tClass = (Class<T>[]) GenericTypeResolver.resolveTypeArguments(getClass(), CustomRepositoryImpl.class);
		List<T> list = null;//
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			andMap.put("useClass", 1);
			Query queryCount = entityManager.createQuery(QueryBuilder.getCount(entityManager,
					tClass, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				System.out.println("No CountResults...");
				// LOG.debug("No CountResults...");
			}
			// ---------------------------------------------------------------
			// 2)Data Query 반환-------------------------------------------------
			Query q = entityManager.createQuery(QueryBuilder.getList(entityManager, tClass, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) {
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();
			// -----------------------------------------------------------------
			// LOG.debug("AreaList Result list.size() : " + list.size());
			rdt.setTotal(Long.parseLong(countResults.toString()));
			rdt.setData(list);

			if (searchParam.getLimit() != null) {
				t = (T) rdt;
			} else {
				t = (T) list;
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