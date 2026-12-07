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
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.StaffContactDto;
import com.chonnam.clu.program.models.StaffContact;
import com.chonnam.clu.program.repositories.custom.StaffContactRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

@Service
public class StaffContactRepositoryImpl implements StaffContactRepositoryCustom {
	
	private final Logger LOG = LogManager.getLogger(StaffContactRepositoryImpl.class);
	
	@PersistenceContext
	private EntityManager em;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		// TODO Auto-generated method stub
		return getAll(searchParam, parameters);
	}
	
	private <T> T getAll(SearchParam searchParam, Map<String, String> parameters) {
		return getAllT(searchParam, parameters);
	};

	private <T> T getAllT(SearchParam searchParam, Map<String, String> parameters) {
		// TODO Auto-generated method stub
		T t = null;
		List<StaffContact> list = null;//
		List<StaffContactDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {
				CriteriaBuilder criteriaBuilder = em.getCriteriaBuilder();
				CriteriaQuery criteriaQuery = criteriaBuilder.createQuery();
				Root<StaffContact> root = criteriaQuery.from(StaffContact.class);//

				// Where 조건 Multi
				List<Predicate> joinAndPredicates = new ArrayList<Predicate>();
				List<Predicate> joinOrPredicates = new ArrayList<Predicate>();
				
				Map<String, Object> andMap = new HashMap<>();
				Map<String, Object> orMap = new HashMap<>();
				
				//사용여부 조건 - equal
				andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);	
				//구분 조건-equal
				andMap.put("affiliationId" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("affiliationid"));
				//대학교 조건-equal
				andMap.put(/*"major.department.university.seq"*/"university.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("university"));
				//트랙 조건-equal
				andMap.put("department.course.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("course"));
				//학과 조건-equal
				andMap.put(/*"major.department.seq"*/"department.seq" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("department"));
				//부서 조건-equal
				andMap.put("departmentName" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("departmentname"));
				//직급 조건-equal
				andMap.put(/*"major.department.seq"*/"jobTitleId" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("jobtitleid"));
				//전화번호 조건-equal
				andMap.put(/*"major.department.seq"*/"phone" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, parameters.get("phone"));
				//성명-name-like
				andMap.put("name" + QueryBuilder.SPLIT_KEY + QueryBuilder.LIKE, parameters.get("name"));
								
				//프로그램 이름 - like
				//수정 필요
//				if(parameters.get("program") != null && !"".equalsIgnoreCase(parameters.get("program"))) {
//					LOG.info("program : "+parameters.get("program"));
//					andPredicates.add(
//							criteriaBuilder.like(root.get("program"), parameters.get("program")));
//				}

				Query queryCount = em.createQuery(QueryBuilder.getCount(criteriaBuilder, criteriaQuery, root, searchParam, andMap, orMap, joinAndPredicates, joinOrPredicates));
				Long countResults = 0L;
				try {
					countResults = (Long) queryCount.getSingleResult();
				} catch (NoResultException nre) {
					System.out.println("No CountResults...");
				}

				// 2)Data Query 반환-------------------------------------------------
				Query q = em.createQuery(QueryBuilder.getList(criteriaBuilder, criteriaQuery, root,  searchParam, andMap, orMap, joinAndPredicates, joinOrPredicates));
				if (searchParam.getLimit() != null) { // for paging
					int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
					q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
				} else { // got not paging
					q.setFirstResult(0);
				}

				list = q.getResultList();
				for (int i = 0; i < list.size(); i++) {
					StaffContact staffContact = list.get(i);

					StaffContactDto dto = new StaffContactDto(staffContact.getSeq(), staffContact.getId(), staffContact.getName(), staffContact.getNameEn(), staffContact.getPhone(), staffContact.getMobile(), staffContact.getEmail(), staffContact.getAffiliationId(), staffContact.getAffiliationName(), staffContact.getJobTitleId(), staffContact.getJobTitleName(), staffContact.getDepartmentName(), staffContact.getUniversity(), staffContact.getDepartment(), staffContact.getNote(), staffContact.getUseClass(),
							staffContact.getInserted(), staffContact.getInsertedId(), staffContact.getInsertedIp(), staffContact.getUpdated(), staffContact.getUpdatedId(), staffContact.getUpdatedIp());

					list2.add(i, dto);
				}
				// -----------------------------------------------------------------

				rdt.setTotal(Long.parseLong(countResults.toString()));
				rdt.setData(list2);

				if (searchParam.getLimit() != null) {
					t = (T) rdt;
				} else {
					t = (T) list2;
				}

//				t = (T) rdt;

		} catch (NoResultException e) {
			System.out.println("NoResultException");
			// LOG.warn("NoResultException", e);
			return null;

		} catch (IllegalArgumentException | IllegalStateException | PersistenceException e) {
			System.out.println("Exception");
			e.printStackTrace();
			// LOG.error("Exception", e);
			return null;
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return t;
	}
}
