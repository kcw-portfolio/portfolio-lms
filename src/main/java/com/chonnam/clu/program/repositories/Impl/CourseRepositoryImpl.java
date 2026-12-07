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

import com.chonnam.clu.program.dto.CourseDto;
import com.chonnam.clu.program.dto.CourseDto;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.repositories.custom.CourseRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class CourseRepositoryImpl implements CourseRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(CourseRepositoryImpl.class);
	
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
		List<Course> list = null;//
		List<CourseDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			
			//트랙관리자 여부 체크-해당 트랙 만 사용 
			if(staff != null) {
				if(staff.getLevel().getId() == 301) {
					if(staff.getDepartment()!= null && staff.getDepartment() !=null && staff.getDepartment().getCourse()!=null){						
						//학부/학과 or 트랙 정보 없는 경우 오류 방지를 위해 null 데이터 반환을 위함
						andMap.put("seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, staff.getDepartment().getCourse().getSeq());
					} else {
						andMap.put("seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, -9999);
					}
				} else if(staff.getLevel().getId() == 501) {
					if(staff.getCourse() != null){						
						andMap.put("seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, staff.getCourse().getSeq());
					} else {
						//트랙 정보 없는 경우 오류 방지를 위해 null 데이터 반환을 위함
						andMap.put("seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, -9999);
					}
				}
			}	
			//학생 시스템 사용여부 체크-공통 항목이 빠져야함
			if(parameters.get("student") != null && "1".equals(parameters.get("student"))){					
				andMap.put("name" + QueryBuilder.SPLIT_KEY + QueryBuilder.NOT_EQUAL, "공통" );
			} else {
				andMap.put("name" + QueryBuilder.SPLIT_KEY + QueryBuilder.NOT_EQUAL, "기타" );
			}
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, Course.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, Course.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				Course course = list.get(i);

				CourseDto dto = new CourseDto(course.getSeq(), course.getId(), course.getName(), 
						course.getNameEn(), course.getDisplayOrder(), course.getNote(),
						course.getUseClass(), course.getInserted(), course.getInsertedId(), course.getInsertedIp(),
						course.getUpdated(), course.getUpdatedId(), course.getUpdatedIp());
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
