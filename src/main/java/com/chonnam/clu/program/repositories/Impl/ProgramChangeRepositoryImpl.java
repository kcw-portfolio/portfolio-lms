package com.chonnam.clu.program.repositories.Impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Expression;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.chonnam.clu.program.dto.ProgramChangeDto;
import com.chonnam.clu.program.enums.ChangeStatus;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramChange;
import com.chonnam.clu.program.repositories.custom.ProgramChangeRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class ProgramChangeRepositoryImpl implements ProgramChangeRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(ProgramChangeRepositoryImpl.class);
		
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
		List<ProgramChange> list = null;//
		List<ProgramChangeDto> list2 = new ArrayList<>();
		ResultDataOriginTable rdt = new ResultDataOriginTable();
		try {
			Map<String, Object> andMap = new HashMap<>();
			Map<String, Object> orMap = new HashMap<>();
			andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
			// 1)Count Query 반환-------------------------------------------------
			Query queryCount = em.createQuery(QueryBuilder.getCount(em, ProgramChange.class, searchParam, andMap, orMap));
			Long countResults = 0L;
			try {
				countResults = (Long) queryCount.getSingleResult();
			} catch (NoResultException nre) {
				LOG.warn("No CountResults...");
			}

			// 2)Data Query 반환-------------------------------------------------
			Query q = em.createQuery(QueryBuilder.getList(em, ProgramChange.class, searchParam, andMap, orMap));

			// 3)for Paging
			if (searchParam.getLimit() != null) { 
				int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
				q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
			} else { // got not paging
				q.setFirstResult(0);
			}
			list = q.getResultList();
			
			
			list2 = list.stream().map(x->x.toDto()).collect(Collectors.toList());
			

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

	@Override
	public Integer findNextDegreeByProgram(Program program) {
		
		CriteriaBuilder builder = em.getCriteriaBuilder();
		CriteriaQuery<Integer> query = builder.createQuery(Integer.class);
		Root<ProgramChange> root  =query.from(ProgramChange.class);
		Predicate sameProgram = sameProgram(builder, program, root);

		
		query.select(selectMaxDegree(builder, root))
					.where(sameProgram);
		
		Integer degree = em.createQuery(query).getSingleResult();
		if(degree == null) {
			return 1;
		}else {
			return degree + 1;
		}
		
		
	
	}
	
	public Predicate sameProgram(CriteriaBuilder builder,Program program,Root root) {
		return builder.equal(root.get("program").get("seq"),program.getSeq());
	}
	
	public Expression<Integer> selectMaxDegree(CriteriaBuilder builder,Root<ProgramChange> from) {
		return builder.max(from.get("degree"));
	}

	@Override
	public ProgramChange findLimit1ByProgram(Program program) {
		
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<ProgramChange> query = cb.createQuery(ProgramChange.class);
		Root<ProgramChange> root = query.from(ProgramChange.class);
		
		
		
		Predicate sameProgram = sameProgram(cb, program, root);
		Predicate changeStatusPredicate = isSameStatus(cb, root);
		Predicate sameProgramAndStatusIsAllow = cb.and(sameProgram,changeStatusPredicate);
		
		Predicate statusIsNull = statusIsNull(cb, root);
		Predicate sameProgramAndStatusIsNull = cb.and(sameProgram,statusIsNull);
		
		Predicate orPredicate = cb.or(sameProgramAndStatusIsAllow,sameProgramAndStatusIsNull);
		Predicate degreePredicate = cb.notEqual(root.get("degree"),1);
		Predicate finalPredicate = cb.and(orPredicate,degreePredicate);
		
		
		
		query.where(finalPredicate);
		query.orderBy(cb.desc(root.get("seq")));
		
		
		List<ProgramChange> programChanges = em.createQuery(query).getResultList();
		
		if(programChanges.size()>0) {
			return programChanges.get(0);
		}
		return null;
		
	}
	
	public Predicate isSameStatus(CriteriaBuilder builder,Root root) {
		
		ChangeStatus status = ChangeStatus.allowStatus();
		return builder.equal(root.get("changeStatus"),status.getStatus());
	}
	
	public Predicate statusIsNull(CriteriaBuilder builder,Root root) {
		
		return builder.isNull(root.get("changeStatus"));
	}

	@Override
	public ProgramChange findLimit1ByProgramAndDegreeIsNot(Program program) {
		
		ProgramChange programChange = null;
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<ProgramChange> cq = cb.createQuery(ProgramChange.class);
		Root<ProgramChange> root = cq.from(ProgramChange.class);
		
		Predicate p = sameProgram(cb, program, root);
		Predicate p1 = notEqualDegree(cb, root,1);
		
		Predicate lastPredicate = cb.and(p,p1);
		
		cq.select(root);
		cq.where(lastPredicate);
		cq.orderBy(cb.desc(root.get("seq")));
		
		
		TypedQuery<ProgramChange> programChangeListQuery = em.createQuery(cq).setMaxResults(1);
		
		if(programChangeListQuery.getResultList().size()>0) {
			programChange =  programChangeListQuery.getSingleResult();
		}
		
		return programChange;
		
		
		
	}
	
	
	public Predicate notEqualDegree(CriteriaBuilder builder ,Root root,int degree) {
		return builder.notEqual(root.get("degree"),degree);
	}
	

	
	
	
	
	
	
	
	
	
	
}
