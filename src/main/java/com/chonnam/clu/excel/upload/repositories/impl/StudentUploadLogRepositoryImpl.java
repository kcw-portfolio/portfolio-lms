package com.chonnam.clu.excel.upload.repositories.impl;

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

import com.chonnam.clu.excel.upload.dto.StudentUploadLogDto;
import com.chonnam.clu.excel.upload.models.StudentUploadLog;
import com.chonnam.clu.excel.upload.repositories.custom.StudentUploadLogRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class StudentUploadLogRepositoryImpl implements StudentUploadLogRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(StudentUploadLogRepositoryImpl.class);
	
	@PersistenceContext
	private EntityManager em;

	@Override
	public <T> T findAll(SearchParam searchParam,Map<String, String> parameters) {
		T t = getAll(searchParam, parameters);
		return t;
	}

	private <T> T getAll(SearchParam searchParam, Map<String, String> parameters) {
		// TODO Auto-generated method stub
		T t = null;
		List<StudentUploadLog> list = null;//
		List<StudentUploadLogDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");		
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			Date startDate = null;
			Date endDate = null;
			
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, StudentUploadLog.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, StudentUploadLog.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				StudentUploadLog studentUploadLog = list.get(i);

				StudentUploadLogDto dto = new StudentUploadLogDto(studentUploadLog.getSeq(),
						studentUploadLog.getStudentUploadSeq(), studentUploadLog.getOriginalSeq(),
						studentUploadLog.getUniversitySeq(), studentUploadLog.getUniversityCode(),
						studentUploadLog.getUniversityName(), studentUploadLog.getCourseSeq(),
						studentUploadLog.getCourseCode(), studentUploadLog.getCourseName(),
						studentUploadLog.getDepartmentSeq(), studentUploadLog.getDepartmentName(),
						studentUploadLog.getMajorName(), studentUploadLog.getId(), studentUploadLog.getPassword(),
						studentUploadLog.getName(), studentUploadLog.getNameEn(), studentUploadLog.getGrade(),
						studentUploadLog.getStudentNo(), studentUploadLog.getPhone(), studentUploadLog.getEmail(),
						studentUploadLog.getRegistrationNo(), studentUploadLog.getGender(),
						studentUploadLog.getGenderName(), studentUploadLog.getMilitary(),
						studentUploadLog.getMilitaryName(), studentUploadLog.getPasswordStatus(),
						studentUploadLog.getPasswordLastUpdated(), studentUploadLog.getCertificationStatus(),
						studentUploadLog.getCertificationLastUpdated(), studentUploadLog.getProgramCount(),
						studentUploadLog.getAnnualSeq(),
						studentUploadLog.getErrorCode(), studentUploadLog.getErrorMessage());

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
