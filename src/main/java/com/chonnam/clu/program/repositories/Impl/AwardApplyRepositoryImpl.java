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
import javax.transaction.Transactional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.chonnam.clu.program.dto.AwardApplyDto;
import com.chonnam.clu.program.models.AwardApply;
import com.chonnam.clu.program.repositories.AwardApplyRepository;
import com.chonnam.clu.program.repositories.custom.AwardApplyRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class AwardApplyRepositoryImpl implements AwardApplyRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(AwardApplyRepositoryImpl.class);
	
	
	@Autowired
	private AwardApplyRepository awardApplyRepository;
	
	@PersistenceContext
	private EntityManager em;
	
	@Override
	public <T> T findAll(Long programSeq, SearchParam searchParam, Map<String, String> parameters) {
		T t = getAll(programSeq, searchParam, parameters);
		return t;
	}

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = getAllDownload(searchParam, parameters);
		return t;
	}

	private <T> T getAllDownload(SearchParam searchParam, Map<String, String> parameters) {
		// TODO Auto-generated method stub
		T t = null;
		List<AwardApply> list = null;//
		List<AwardApplyDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			Date startDate = null;
			Date endDate = null;

//			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
//			if(programSeq != null) {
//				andMap.put("program.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, programSeq);
//			}
			//연차
			if(parameters.get("annual") != null && !"".equalsIgnoreCase(parameters.get("annual"))) {				
				andMap.put("program.annual.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("annual"));
			}
			//대학교
			if(parameters.get("university") != null && !"".equalsIgnoreCase(parameters.get("university"))) {				
				andMap.put("program.university.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("university"));
			}
			//트랙
			if(parameters.get("course") != null && !"".equalsIgnoreCase(parameters.get("course"))) {
				andMap.put("program.course.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("course"));
			}
			if(parameters.get("programname") != null && !"".equalsIgnoreCase(parameters.get("programname"))) {				
				andMap.put("program.name" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("programname"));
			}			
			//지원기관
			if(parameters.get("organization") != null && !"".equalsIgnoreCase(parameters.get("organization"))) {
				andMap.put("organization" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("organization"));
			}
			//대학/담당자
			if(parameters.get("applyname") != null && !"".equalsIgnoreCase(parameters.get("applyname"))) {
				andMap.put("applyName" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("applyname"));				
			}
			//연락처
			if(parameters.get("applyphone") != null && !"".equalsIgnoreCase(parameters.get("applyphone"))) {
				andMap.put("applyPhone" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("applyphone"));				
			}
			//신청자
			if(parameters.get("staff") != null && !"".equalsIgnoreCase(parameters.get("staff"))) {
				andMap.put("staff.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("staff"));			
			}

			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, AwardApply.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, AwardApply.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) {
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				AwardApply awardApply = list.get(i);

				AwardApplyDto dto = new AwardApplyDto(awardApply.getSeq(), awardApply.getId(), awardApply.getName(),
						awardApply.getNameEn(), awardApply.getOrganization(), awardApply.getApplyName(),
						awardApply.getApplyPhone(), awardApply.getBusinessTeam(), awardApply.getTotalAmount(),
						awardApply.getStatus(), awardApply.getStatusName(), awardApply.getProgram(),
						awardApply.getApplyDate(), awardApply.getStaff(), awardApply.getApproveDate(),
						awardApply.getApproveStaff(), awardApply.getApproveDescription(), awardApply.getReceiptDate(),
						awardApply.getReceiptStaff(), awardApply.getReceiptDescription(), awardApply.getBudget(),
						awardApply.getType(), awardApply.getTypeName(),
						awardApply.getNote(), awardApply.getUseClass(), awardApply.getInserted(),
						awardApply.getInsertedId(), awardApply.getInsertedIp(), awardApply.getUpdated(),
						awardApply.getUpdatedId(), awardApply.getUpdatedIp(), awardApply.getAwardApplyFiles());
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

	private <T> T getAll(Long programSeq, SearchParam searchParam, Map<String, String> parameters) {
		// TODO Auto-generated method stub
		T t = null;
		List<AwardApply> list = null;//
		List<AwardApplyDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");		
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			Date startDate = null;
			Date endDate = null;
			
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			if(programSeq != null) {
				andMap.put("program.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, programSeq);
			}
			//연차
			if(parameters.get("annual") != null && !"".equalsIgnoreCase(parameters.get("annual"))) {				
				andMap.put("program.annual.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("annual"));
			}
			//대학교
			if(parameters.get("university") != null && !"".equalsIgnoreCase(parameters.get("university"))) {				
				andMap.put("program.university.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("university"));
			}
			//트랙
			if(parameters.get("course") != null && !"".equalsIgnoreCase(parameters.get("course"))) {
				andMap.put("program.course.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("course"));
			}
			if(parameters.get("programname") != null && !"".equalsIgnoreCase(parameters.get("programname"))) {				
				andMap.put("program.name" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("programname"));
			}			
			//지원기관
			if(parameters.get("organization") != null && !"".equalsIgnoreCase(parameters.get("organization"))) {
				andMap.put("organization" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("organization"));
			}
			//대학/담당자
			if(parameters.get("applyname") != null && !"".equalsIgnoreCase(parameters.get("applyname"))) {
				andMap.put("applyName" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("applyname"));				
			}
			//연락처
			if(parameters.get("applyphone") != null && !"".equalsIgnoreCase(parameters.get("applyphone"))) {
				andMap.put("applyPhone" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("applyphone"));				
			}
			//신청자
			if(parameters.get("staff") != null && !"".equalsIgnoreCase(parameters.get("staff"))) {
				andMap.put("staff.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("staff"));			
			}
			
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, AwardApply.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, AwardApply.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();

			for (int i = 0; i < list.size(); i++) {
				AwardApply awardApply = list.get(i);

				AwardApplyDto dto = new AwardApplyDto(awardApply.getSeq(), awardApply.getId(), awardApply.getName(),
						awardApply.getNameEn(), awardApply.getOrganization(), awardApply.getApplyName(),
						awardApply.getApplyPhone(), awardApply.getBusinessTeam(), awardApply.getTotalAmount(),
						awardApply.getStatus(), awardApply.getStatusName(), awardApply.getProgram(),
						awardApply.getApplyDate(), awardApply.getStaff(), awardApply.getApproveDate(),
						awardApply.getApproveStaff(), awardApply.getApproveDescription(), awardApply.getReceiptDate(),
						awardApply.getReceiptStaff(), awardApply.getReceiptDescription(), awardApply.getBudget(),
						awardApply.getType(), awardApply.getTypeName(),
						awardApply.getNote(), awardApply.getUseClass(), awardApply.getInserted(),
						awardApply.getInsertedId(), awardApply.getInsertedIp(), awardApply.getUpdated(),
						awardApply.getUpdatedId(), awardApply.getUpdatedIp(), awardApply.getAwardApplyFiles());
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
	
	
	//프로그램 조건 -장학금 신청내역 삭제
	@Override
	@Transactional
	public Integer deleteByProgram(Long programSeq) {
		Integer rowsDeleted = null;
		try {
			
			//장학프로그램 신청서 파일 정보 삭제
			Query query = em.createQuery(
					" delete AwardApplyFile aaf where aaf.awardApply.seq in ( select aa.seq from AwardApply aa where aa.seq=aaf.awardApply.seq and aa.program.seq =:programSeq ) ");
			query.setParameter("programSeq", programSeq);
			rowsDeleted = query.executeUpdate();
			LOG.debug("AwardApplyFile entities deleted: " + rowsDeleted);
			
			
			//장학프로그램 신청서 상세 정보 삭제
			query = em.createQuery(
					" delete AwardApplyDetail aad where aad.awardApply.seq in ( select aa.seq from AwardApply aa where aa.seq=aad.awardApply.seq and aa.program.seq =:programSeq ) ");
			query.setParameter("programSeq", programSeq);
			rowsDeleted = query.executeUpdate();
			LOG.debug("AwardApplyDetail entities deleted: " + rowsDeleted);
			//장학프로그램 신청서 삭제
			query = em.createQuery(" delete AwardApply aa where aa.program.seq =:programSeq " );
			query.setParameter("programSeq", programSeq);
			rowsDeleted = query.executeUpdate();
			LOG.debug("AwardApply entities deleted: " + rowsDeleted);
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error(" delete programApply error : "  + e.getMessage());
		} finally {			
			em.close();
		}
		return rowsDeleted;
	}
	
	//장학금 신청 내역 삭제-상세 내역과 함께 삭제
	@Override
	@Transactional
	public Integer delete(List<Long> seqList) {
		Integer rowsDeleted = null;
		Integer count = 0;
		try {
			
			for (int i = 0; i < seqList.size(); i++) {
				AwardApply awardApply = awardApplyRepository.findBySeq(seqList.get(i));
				if(awardApply != null) {					
					//장학금 신청 파일 첨부 내역 삭제
					Query query = em.createQuery(
							" delete AwardApplyFile aad where aad.awardApply.seq =:awardApplySeq ");
					query.setParameter("awardApplySeq", awardApply.getSeq());
					rowsDeleted = query.executeUpdate();
					LOG.debug("awardApplyFile entities deleted: " + rowsDeleted);
					
					//장학금 신청 상세 내역 삭제
					query = em.createQuery(
							" delete AwardApplyDetail aad where aad.awardApply.seq =:awardApplySeq ");
					query.setParameter("awardApplySeq", awardApply.getSeq());
					rowsDeleted = query.executeUpdate();
					LOG.debug("awardApplyDetail entities deleted: " + rowsDeleted);
					
					//장학금 신청 내역 삭제
					query = em.createQuery(
							" delete AwardApply aa where aa.seq =:awardApplySeq ");
					query.setParameter("awardApplySeq", awardApply.getSeq());
					rowsDeleted = query.executeUpdate();
					LOG.debug("awardApply entities deleted: " + rowsDeleted);
									
					count++;
				}				
			}

			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error(" deleteForce awardApply error : "  + e.getMessage());
		} finally {			
			em.close();
		}
		return count;
		
	}

}
