package com.chonnam.clu.excel.upload.repositories.impl;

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

import com.chonnam.clu.excel.upload.dto.ProgramMappingUploadDto;
import com.chonnam.clu.excel.upload.models.ProgramMappingUpload;
import com.chonnam.clu.excel.upload.repositories.custom.ProgramMappingUploadRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class ProgramMappingUploadRepositoryImpl implements ProgramMappingUploadRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(ProgramMappingUploadRepositoryImpl.class);
	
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
		List<ProgramMappingUpload> list = null;//
		List<ProgramMappingUploadDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");		
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			Date startDate = null;
			Date endDate = null;
			
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);

			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, ProgramMappingUpload.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, ProgramMappingUpload.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				ProgramMappingUpload programMappingUpload = list.get(i);

				ProgramMappingUploadDto dto = new ProgramMappingUploadDto(programMappingUpload.getSeq(), programMappingUpload.getOldUniversitySeq(),
						programMappingUpload.getOldUniversityCode(), programMappingUpload.getOldUniversityName(),
						programMappingUpload.getOldCourseSeq(), programMappingUpload.getOldCourseCode(),
						programMappingUpload.getOldCourseName(), programMappingUpload.getOldYearMonth(),
						programMappingUpload.getOldNum(), programMappingUpload.getOldPeriod(),
						programMappingUpload.getOldProgramCode(), programMappingUpload.getOldProgramCodePeriod(),
						programMappingUpload.getOldProgramName(), programMappingUpload.getNewProgramName(),
						programMappingUpload.getNewUniversitySeq(), programMappingUpload.getNewUniversityCode(),
						programMappingUpload.getNewUniversityName(), programMappingUpload.getNewCourseSeq(),
						programMappingUpload.getNewCourseCode(), programMappingUpload.getNewCourseName(),
						programMappingUpload.getNewTopProgramSeq(), programMappingUpload.getNewTopProgramCode(),
						programMappingUpload.getNewTopProgramName(), programMappingUpload.getNewBottomProgramSeq(),
						programMappingUpload.getNewBottomProgramCode(), programMappingUpload.getNewBottomProgramName(),
						programMappingUpload.getNewYearMonth(), programMappingUpload.getNewYearMonthDate(),
						programMappingUpload.getNewProgramSeq(), programMappingUpload.getNewNum(),
						programMappingUpload.getNewProgramCode());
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
