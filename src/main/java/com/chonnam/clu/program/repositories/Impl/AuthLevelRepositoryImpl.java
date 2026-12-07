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

import com.chonnam.clu.program.dto.AuthLevelDto;
import com.chonnam.clu.program.dto.AuthLevelDto;
import com.chonnam.clu.program.models.AuthLevel;
import com.chonnam.clu.program.models.AuthLevel;
import com.chonnam.clu.program.repositories.custom.AuthLevelRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class AuthLevelRepositoryImpl implements AuthLevelRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(AuthLevelRepositoryImpl.class);
	
	@PersistenceContext
	private EntityManager em;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = getAll(searchParam, parameters);
		return t;
	}

	private <T> T getAllOld(SearchParam searchParam) {
		// TODO Auto-generated method stub
		T t = null;
		List<AuthLevel> list = null;//
		List<AuthLevelDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {

			CriteriaBuilder criteriaBuilder = em.getCriteriaBuilder();
			CriteriaQuery criteriaQuery = criteriaBuilder.createQuery();

			Root root = criteriaQuery.from(AuthLevel.class);//

			// Where 조건 Multi
			List<Predicate> andPredicates = new ArrayList<Predicate>();
			List<Predicate> orPredicates = new ArrayList<Predicate>();

			if (searchParam != null) {
				if (searchParam.getTarget().length > 0 && searchParam.getTarget()[0] != null
						&& searchParam.getKeyword() != null && !"".equals(searchParam.getKeyword())
						&& !"".equals(searchParam.getTarget()[0].trim())) {

					for (int i = 0; i < searchParam.getTarget().length; i++) {
						Field field = null;
						try {

							if (!searchParam.getTarget()[i].trim().contains(".")) {
								field = AuthLevel.class.getDeclaredField(searchParam.getTarget()[i].trim());//
								// LOG.debug("key " + searchParam.getTarget()[i].trim() + ", seq field type " +
								// field.getType());
								if (field.getType().equals(int.class) || field.getType().equals(java.lang.Integer.class)
										|| field.getType().equals(java.lang.Integer.TYPE)
										|| field.getType().equals(long.class)
										|| field.getType().equals(java.lang.Long.class)
										|| field.getType().equals(java.lang.Long.TYPE)) {
									orPredicates.add(criteriaBuilder.equal(root.get(searchParam.getTarget()[i].trim()),
											searchParam.getKeyword().toLowerCase()));
								} else {
									orPredicates.add(criteriaBuilder.like(
											criteriaBuilder.lower(root.get(searchParam.getTarget()[i].trim())),
											"%" + searchParam.getKeyword().toLowerCase() + "%"));
								}

								// 객체내 객체조건 처리(.포함)
							} else {

								String[] conditions = searchParam.getTarget()[i].trim().split("\\.");
								// 추후 확인 필요 - 오류 여부 확인 해야함
								field = AuthLevel.class.getDeclaredField(searchParam.getTarget()[i].trim());
								// LOG.debug("key " + searchParam.getTarget()[i].trim() + ", seq field type " +
								// field.getType());
								if (field.getType().equals(int.class) || field.getType().equals(java.lang.Integer.class)
										|| field.getType().equals(java.lang.Integer.TYPE)
										|| field.getType().equals(long.class)
										|| field.getType().equals(java.lang.Long.class)
										|| field.getType().equals(java.lang.Long.TYPE)) {
									orPredicates.add(criteriaBuilder.equal(
											criteriaBuilder.lower(root.get(conditions[0]).get(conditions[1])),
											searchParam.getKeyword().toLowerCase()));
								} else {
									orPredicates.add(criteriaBuilder.like(
											criteriaBuilder.lower(
													criteriaBuilder.lower(root.get(conditions[0]).get(conditions[1]))),
											"%" + searchParam.getKeyword().toLowerCase() + "%"));
								}
							}
						} catch (NoSuchFieldException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} catch (SecurityException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}

					}
				}
			}
			criteriaQuery.select(criteriaBuilder.count(root));

			if (andPredicates.size() > 0 && orPredicates.size() > 0) {
				criteriaQuery.where(criteriaBuilder.and(andPredicates.toArray(new Predicate[] {})),
						criteriaBuilder.or(orPredicates.toArray(new Predicate[] {})));
			} else if (andPredicates.size() > 0 && orPredicates.size() <= 0) {
				criteriaQuery.where(criteriaBuilder.and(andPredicates.toArray(new Predicate[] {})));
			} else if (andPredicates.size() <= 0 && orPredicates.size() > 0) {
				criteriaQuery.where(criteriaBuilder.or(orPredicates.toArray(new Predicate[] {})));
			}
			Query queryCount = em.createQuery(criteriaQuery);

			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				System.out.println("No CountResults...");
				// LOG.debug("No CountResults...");
			}
			// ---------------------------------------------------------------

			// 2)Data Query 반환-------------------------------------------------
			CriteriaBuilder builder = em.getCriteriaBuilder();
			CriteriaQuery<AuthLevel> query = builder.createQuery(AuthLevel.class);
			root = query.from(AuthLevel.class);

			if (andPredicates.size() > 0 && orPredicates.size() > 0) {
				query.where(builder.and(andPredicates.toArray(new Predicate[] {})),
						builder.or(orPredicates.toArray(new Predicate[] {})));
			} else if (andPredicates.size() > 0 && orPredicates.size() <= 0) {
				query.where(builder.and(andPredicates.toArray(new Predicate[] {})));
			} else if (andPredicates.size() <= 0 && orPredicates.size() > 0) {
				query.where(builder.or(orPredicates.toArray(new Predicate[] {})));
			}
			Iterator<String> keys = searchParam.getSort().keySet().iterator();
			String key = "";
			while (keys.hasNext()) {
				key = keys.next();
			}
			// System.out.println("key : " + root.get(key)+"-------------------------");
			/*
			if ("desc".equals(searchParam.getSort().get(key))) {
				query.orderBy(builder.desc(root.get(key)));
			} else {
				query.orderBy(builder.asc(root.get(key)));
			}
			*/
			query.orderBy(builder.desc(root.get("id")));

			Query q = em.createQuery(query);
			if (searchParam.getLimit() != null) { // for paging
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}

			list = q.getResultList();
			for (int i = 0; i < list.size(); i++) {
				AuthLevel authLevel = list.get(i);
				
				//AuthLevelDto dto = new AuthLevelDto()
				AuthLevelDto dto = new AuthLevelDto(authLevel.getId(), authLevel.getName(), 
						authLevel.getName_en(), authLevel.getRights(), authLevel.getNote(),
						authLevel.getUseClass(), authLevel.getInserted(), authLevel.getInsertedId(), authLevel.getInsertedIp(),
						authLevel.getUpdated(), authLevel.getUpdatedId(), authLevel.getUpdatedIp());
				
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
		}
		return t;
	}

	private <T> T getAll(SearchParam searchParam, Map<String, String> parameters) {
		// TODO Auto-generated method stub
		T t = null;
		List<AuthLevel> list = null;//
		List<AuthLevelDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, AuthLevel.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, AuthLevel.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				AuthLevel authLevel = list.get(i);

				AuthLevelDto dto = new AuthLevelDto(authLevel.getId(), authLevel.getName(), 
						authLevel.getName_en(), authLevel.getRights(), authLevel.getNote(),
						authLevel.getUseClass(), authLevel.getInserted(), authLevel.getInsertedId(), authLevel.getInsertedIp(),
						authLevel.getUpdated(), authLevel.getUpdatedId(), authLevel.getUpdatedIp());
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
