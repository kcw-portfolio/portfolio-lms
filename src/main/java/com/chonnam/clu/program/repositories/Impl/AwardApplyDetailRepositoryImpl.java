package com.chonnam.clu.program.repositories.Impl;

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

import com.chonnam.clu.program.dto.AwardApplyDetailDto;
import com.chonnam.clu.program.models.AwardApplyDetail;
import com.chonnam.clu.program.repositories.custom.AwardApplyDetailRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class AwardApplyDetailRepositoryImpl implements AwardApplyDetailRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(AwardApplyDetailRepositoryImpl.class);
	
	@PersistenceContext
	private EntityManager em;

	@Override
	public <T> T findAll(Long porgramSeq, Long awardApplySeq, SearchParam searchParam, Map<String, String> parameters) {
		T t = getAll(porgramSeq, awardApplySeq, searchParam, parameters);
		return t;
	}

	private <T> T getAll(Long porgramSeq, Long awardApplySeq, SearchParam searchParam, Map<String, String> parameters) {
		// TODO Auto-generated method stub
		T t = null;
		List<AwardApplyDetail> list = null;//
		List<AwardApplyDetailDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");		
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			Date startDate = null;
			Date endDate = null;
			
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			if(porgramSeq != null) {
				andMap.put("awardApply.program.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, porgramSeq);
			}
			
			if(awardApplySeq != null) {
				andMap.put("awardApply.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, awardApplySeq);
			}
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, AwardApplyDetail.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, AwardApplyDetail.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				AwardApplyDetail awardApplyDetail = list.get(i);

				AwardApplyDetailDto dto = new AwardApplyDetailDto(awardApplyDetail.getSeq(), awardApplyDetail.getId(),
						awardApplyDetail.getName(), awardApplyDetail.getNameEn(), awardApplyDetail.getClassification(),
						awardApplyDetail.getClassificationName(), awardApplyDetail.getUniversityName(),
						awardApplyDetail.getCourseName(), awardApplyDetail.getDepartmentName(),
						awardApplyDetail.getStudentName(), awardApplyDetail.getStudentNo(), awardApplyDetail.getPhone(),
						awardApplyDetail.getEmail(), awardApplyDetail.getBank(), awardApplyDetail.getAccount(),
						awardApplyDetail.getAmount(), awardApplyDetail.getAwardApply(), awardApplyDetail.getNote(),
						awardApplyDetail.getUseClass(), awardApplyDetail.getInserted(),
						awardApplyDetail.getInsertedId(), awardApplyDetail.getInsertedIp(),
						awardApplyDetail.getUpdated(), awardApplyDetail.getUpdatedId(),
						awardApplyDetail.getUpdatedIp());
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
