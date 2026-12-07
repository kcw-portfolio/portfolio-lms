package com.chonnam.clu.budget.repositories.Impl;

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

import com.chonnam.clu.budget.dto.BudgetPlanDetailDto;
import com.chonnam.clu.budget.models.BudgetPlanDetail;
import com.chonnam.clu.budget.repositories.custom.BudgetPlanDetailRepositoryCustom;
import com.chonnam.clu.utils.QueryBuilder;
import com.chonnam.clu.utils.ResultDataOriginTable;
import com.chonnam.clu.utils.SearchParam;

public class BudgetPlanDetailRepositoryImpl implements BudgetPlanDetailRepositoryCustom {

	private final Logger LOG = LogManager.getLogger(BudgetPlanDetailRepositoryImpl.class);
	
    @PersistenceContext
    private EntityManager em;

    @Override
    public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
        T t = getAll(searchParam, parameters);
        return t;
    }

    private <T> T getAll(SearchParam searchParam, Map<String, String> parameters) {
        T t = null;
        List<BudgetPlanDetail> list = null;//
        List<BudgetPlanDetailDto> list2 = new ArrayList<>();
        ResultDataOriginTable rdt = new ResultDataOriginTable();
        try {
            Map<String, Object> andMap = new HashMap<>();
            Map<String, Object> orMap = new HashMap<>();
            andMap.put("useClass" + QueryBuilder.SPLIT_KEY + QueryBuilder.EQUAL, 1);
            Query queryCount = em.createQuery(QueryBuilder.getCount(em, BudgetPlanDetail.class, searchParam, andMap, orMap));
            Long countResults = 0L;
            try {
                countResults = (Long) queryCount.getSingleResult();
            } catch (NoResultException nre) {
                System.out.println("No CountResults...");
                // LOG.debug("No CountResults...");
            }
            // ---------------------------------------------------------------

            // 2)Data Query 반환-------------------------------------------------
            Query q = em.createQuery(QueryBuilder.getList(em, BudgetPlanDetail.class, searchParam, andMap, orMap));

            // 3)for Paging
            if (searchParam.getLimit() != null) {
                int offset = (Integer.parseInt(searchParam.getPage()) - 1) * Integer.parseInt(searchParam.getLimit());
                q.setFirstResult(offset).setMaxResults(Integer.parseInt(searchParam.getLimit()));
            } else { // got not paging
                q.setFirstResult(0);
            }

            list = q.getResultList();
            for (int i = 0; i < list.size(); i++) {
                BudgetPlanDetail budgetPlanDetail = list.get(i);

                BudgetPlanDetailDto dto = new BudgetPlanDetailDto(budgetPlanDetail.getSeq(),
                        budgetPlanDetail.getBudgetPlan(), budgetPlanDetail.getProgramBudget(), 
                        budgetPlanDetail.getBudgetAmount(), budgetPlanDetail.getBudgetRemain(),
                        budgetPlanDetail.getNote(), budgetPlanDetail.getUseClass(), budgetPlanDetail.getInserted(),
                        budgetPlanDetail.getInsertedId(), budgetPlanDetail.getInsertedIp(),
                        budgetPlanDetail.getUpdated(), budgetPlanDetail.getUpdatedId(),
                        budgetPlanDetail.getUpdatedIp());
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
        } catch (Exception e) {
            e.printStackTrace();
        }
        return t;
    }
}
