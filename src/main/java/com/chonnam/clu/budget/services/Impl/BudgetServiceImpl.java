package com.chonnam.clu.budget.services.Impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.chonnam.clu.budget.dto.BudgetPlanDto;
import com.chonnam.clu.budget.dto.BudgetStatisticsDto;
import com.chonnam.clu.budget.models.BudgetPlan;
import com.chonnam.clu.budget.repositories.BudgetPlanRepository;
import com.chonnam.clu.budget.repositories.BudgetRepository;
import com.chonnam.clu.budget.services.BudgetPlanService;
import com.chonnam.clu.budget.services.BudgetService;
import com.chonnam.clu.utils.DateUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class BudgetServiceImpl implements BudgetService {
	
	private final Logger LOG = LogManager.getLogger(BudgetServiceImpl.class);

	@Autowired
	private BudgetRepository budgetRepository;
	
	@Override
	public <T> ResponseEntity<?> findBudgetStatisticsByProgram(SearchParam searchParam, Map<String, String> parameters) {
			
		try {
			List<Object[]> objectList = budgetRepository.findBudgetStatisticsByProgram(searchParam, parameters);
			List<BudgetStatisticsDto> budgetStatisticsList = new ArrayList<BudgetStatisticsDto>();
			for (long i = 0; i < objectList.size(); i++) {
				Object[] o = objectList.get((int) i);
				BudgetStatisticsDto dto = new BudgetStatisticsDto(
						Long.parseLong(o[0].toString()),
						Integer.parseInt(o[1].toString()),
						Long.parseLong(o[2].toString()),
						o[3] == null ? "" : o[3].toString(),
						Long.parseLong(o[4].toString()),
						o[5] == null ? "" : o[5].toString(),
						o[6] == null ? "" : o[6].toString(),						
						Long.parseLong(o[7].toString()),
						o[8] == null ? "" : o[8].toString(),
						o[9] == null ? "" : o[9].toString(),
						Long.parseLong(o[10].toString()),
						o[11] == null ? "" : o[11].toString(),
						o[12] == null ? "" : o[12].toString(),
						Integer.parseInt(o[13].toString()),
						Long.parseLong(o[14].toString()),
						o[14] == null ? "" : o[15].toString(),
						Double.parseDouble(o[16].toString()),	
						Long.parseLong(o[17].toString()),
						o[18] == null ? "" : o[18].toString(),
						Double.parseDouble(o[19].toString()),
						0d,
						0d
						); 
				budgetStatisticsList.add(dto);
			}
			return new ResponseEntity<Object>(budgetStatisticsList, HttpStatus.OK);
			
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("findBudgetStatisticsByProgram error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		
		}
	}

	@Override
	public <T> ResponseEntity<?> findBudgetStatisticsByUniversity(SearchParam searchParam, Map<String, String> parameters) {
		try {
			List<Object[]> objectList = budgetRepository.findBudgetStatisticsByUniversity(searchParam, parameters);
			List<BudgetStatisticsDto> budgetStatisticsList = new ArrayList<BudgetStatisticsDto>();
			for (long i = 0; i < objectList.size(); i++) {
				Object[] o = objectList.get((int) i);
				BudgetStatisticsDto dto = new BudgetStatisticsDto(
						Long.parseLong(o[0].toString()),
						Integer.parseInt(o[1].toString()),
						Long.parseLong(o[2].toString()),
						o[3] == null ? "" : o[3].toString(),
						Long.parseLong(o[4].toString()),
						o[5] == null ? "" : o[5].toString(),
						o[6] == null ? "" : o[6].toString(),						
						Long.parseLong(o[7].toString()),
						o[8] == null ? "" : o[8].toString(),
						o[9] == null ? "" : o[9].toString(),
						Long.parseLong(o[10].toString()),
						o[11] == null ? "" : o[11].toString(),
						o[12] == null ? "" : o[12].toString(),
						Integer.parseInt(o[13].toString()),
						Long.parseLong(o[14].toString()),
						o[15] == null ? "" : o[15].toString(),
						Double.parseDouble(o[16].toString()),	
						Long.parseLong(o[17].toString()),
						o[18] == null ? "" : o[18].toString(),
						Double.parseDouble(o[19].toString()),				
						Double.parseDouble(o[20].toString()),
						Double.parseDouble(o[21].toString())
						); 
				budgetStatisticsList.add(dto);
			}
			return new ResponseEntity<Object>(budgetStatisticsList, HttpStatus.OK);
			
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("findBudgetStatisticsByProgram error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		
		}
	}

	@Override
	public <T> ResponseEntity<?> findBudgetStatisticsByCourse(SearchParam searchParam, Map<String, String> parameters) {
		try {
			List<Object[]> objectList = budgetRepository.findBudgetStatisticsByCourse(searchParam, parameters);
			List<BudgetStatisticsDto> budgetStatisticsList = new ArrayList<BudgetStatisticsDto>();
			for (long i = 0; i < objectList.size(); i++) {
				Object[] o = objectList.get((int) i);
				BudgetStatisticsDto dto = new BudgetStatisticsDto(
						Long.parseLong(o[0].toString()),
						Integer.parseInt(o[1].toString()),
						Long.parseLong(o[2].toString()),
						o[3] == null ? "" : o[3].toString(),
						Long.parseLong(o[4].toString()),
						o[5] == null ? "" : o[5].toString(),
						o[6] == null ? "" : o[6].toString(),						
						Long.parseLong(o[7].toString()),
						o[8] == null ? "" : o[8].toString(),
						o[9] == null ? "" : o[9].toString(),
						Long.parseLong(o[10].toString()),
						o[11] == null ? "" : o[11].toString(),
						o[12] == null ? "" : o[12].toString(),
						Integer.parseInt(o[13].toString()),
						Long.parseLong(o[14].toString()),
						o[15] == null ? "" : o[15].toString(),
						Double.parseDouble(o[16].toString()),	
						Long.parseLong(o[17].toString()),
						o[18] == null ? "" : o[18].toString(),
						Double.parseDouble(o[19].toString()),				
						Double.parseDouble(o[20].toString()),
						Double.parseDouble(o[21].toString())				
						); 
				budgetStatisticsList.add(dto);
			}
			return new ResponseEntity<Object>(budgetStatisticsList, HttpStatus.OK);
			
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("findBudgetStatisticsByProgram error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		
		}
	}	
}
