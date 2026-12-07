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

import com.chonnam.clu.program.dto.UniversityDto;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.program.repositories.custom.UniversityRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class UniversityRepositoryImpl implements UniversityRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(UniversityRepositoryImpl.class);
	
	@PersistenceContext
	private EntityManager em;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters, Staff staff) {
		T t = getAll(searchParam, parameters, staff);
		return t;
	}

	private <T> T getAll(SearchParam searchParam, Map<String, String> parameters, Staff staff) {
		// TODO Auto-generated method stub
		T t = null;
		List<University> list = null;//
		List<UniversityDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			//총괄관리자 여부 체크-대학교 체크
			if(staff != null && staff.getLevel().getId() < 990) {
				andMap.put("seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, staff.getUniversity().getSeq());
			}
		
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, University.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, University.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				University university = list.get(i);

				UniversityDto dto = new UniversityDto(university.getSeq(), university.getId(), university.getName(), 
						university.getNameEn(), university.getNameAlias(), university.getNameEnAlias(), university.getDisplayOrder(), university.getNote(),
						university.getUseClass(), university.getInserted(), university.getInsertedId(), university.getInsertedIp(),
						university.getUpdated(), university.getUpdatedId(), university.getUpdatedIp());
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
