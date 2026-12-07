package com.chonnam.clu.budget.services.Impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.budget.dto.BudgetPlanDto;
import com.chonnam.clu.budget.models.BudgetPlan;
import com.chonnam.clu.budget.repositories.BudgetPlanRepository;
import com.chonnam.clu.budget.services.BudgetPlanService;
import com.chonnam.clu.utils.DateUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class BudgetPlanServiceImpl implements BudgetPlanService {
	
	private final Logger LOG = LogManager.getLogger(BudgetPlanServiceImpl.class);

	@Autowired
	private BudgetPlanRepository budgetPlanRepository;

	
	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = budgetPlanRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public BudgetPlanDto getOneBySeq(Long seq) {
		BudgetPlan budgetPlan =  budgetPlanRepository.getOne(seq);
		BudgetPlanDto dto = null;
		
		if(budgetPlan!=null) {
		
			dto = new BudgetPlanDto(budgetPlan.getSeq(), budgetPlan.getAnnual(),
					budgetPlan.getUniversity(), budgetPlan.getCourse(), budgetPlan.getStaff(),
					budgetPlan.getStaffJobTitle(), budgetPlan.getStaffName(), budgetPlan.getName(),
					budgetPlan.getStatus(), budgetPlan.getBudgetAmount(), budgetPlan.getBudgetRemain(),
					budgetPlan.getBudgetTotalAmount(), budgetPlan.getBudgetTotalRemain(), budgetPlan.getNote(),
					budgetPlan.getUseClass(), budgetPlan.getInserted(), budgetPlan.getInsertedId(),
					budgetPlan.getInsertedIp(), budgetPlan.getUpdated(), budgetPlan.getUpdatedId(),
					budgetPlan.getUpdatedIp());
		}
		
		return dto;
	}
	
	@Override
	public BudgetPlanDto insert(BudgetPlan budgetPlan) {
		budgetPlan.setUseClass(1);
		budgetPlan.setInserted(new Date());
		budgetPlan.setStatus(0);

		budgetPlan = budgetPlanRepository.save(budgetPlan);
		budgetPlanRepository.refresh(budgetPlan);
		
		BudgetPlanDto dto = new BudgetPlanDto(budgetPlan.getSeq(), budgetPlan.getAnnual(),
				budgetPlan.getUniversity(), budgetPlan.getCourse(), budgetPlan.getStaff(),
				budgetPlan.getStaffJobTitle(), budgetPlan.getStaffName(), budgetPlan.getName(),
				budgetPlan.getStatus(), budgetPlan.getBudgetAmount(), budgetPlan.getBudgetRemain(),
				budgetPlan.getBudgetTotalAmount(), budgetPlan.getBudgetTotalRemain(), budgetPlan.getNote(),
				budgetPlan.getUseClass(), budgetPlan.getInserted(), budgetPlan.getInsertedId(),
				budgetPlan.getInsertedIp(), budgetPlan.getUpdated(), budgetPlan.getUpdatedId(),
				budgetPlan.getUpdatedIp());
		return dto;
	}


	@Override
	public BudgetPlanDto update(BudgetPlan budgetPlan) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		BudgetPlan existing = budgetPlanRepository.getOne(budgetPlan.getSeq());
		existing.setUpdated(new Date());

		updateUtil.copyNonNullProperties(budgetPlan, existing);
		// dynamic update end
		budgetPlan =  budgetPlanRepository.save(existing);
		budgetPlanRepository.refresh(budgetPlan);
		
		BudgetPlanDto dto = new BudgetPlanDto(budgetPlan.getSeq(), budgetPlan.getAnnual(),
				budgetPlan.getUniversity(), budgetPlan.getCourse(), budgetPlan.getStaff(),
				budgetPlan.getStaffJobTitle(), budgetPlan.getStaffName(), budgetPlan.getName(),
				budgetPlan.getStatus(), budgetPlan.getBudgetAmount(), budgetPlan.getBudgetRemain(),
				budgetPlan.getBudgetTotalAmount(), budgetPlan.getBudgetTotalRemain(), budgetPlan.getNote(),
				budgetPlan.getUseClass(), budgetPlan.getInserted(), budgetPlan.getInsertedId(),
				budgetPlan.getInsertedIp(), budgetPlan.getUpdated(), budgetPlan.getUpdatedId(),
				budgetPlan.getUpdatedIp());
		return dto;
	}

	@Override
	public void delete(List<Long> seqList) {
		budgetPlanRepository.delete(seqList);
	}

	@Override
	public Boolean existsBudgetPlan(Long seq, Long annualSeq, Long universitySeq, Long courseSeq) {
		return budgetPlanRepository.existsBudgetPlan(seq, annualSeq, universitySeq, courseSeq);
	}	
}
