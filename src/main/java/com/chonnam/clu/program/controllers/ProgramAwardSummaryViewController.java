package com.chonnam.clu.program.controllers;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.views.ProgramAwardSummaryView;
import com.chonnam.clu.program.services.ProgramAwardSummaryViewService;
import com.chonnam.clu.program.views.dto.ProgramAwardSummaryViewDto;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/programawardsummaryviews")
public class ProgramAwardSummaryViewController {

	private final Logger LOG = LogManager.getLogger(ProgramAwardSummaryViewController.class);

	@Autowired
	ProgramAwardSummaryViewService programAwardSummaryViewService;
	
	// 프로그램 view  목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, ProgramAwardSummaryView.DEFAULT_ORDER_STRING);
			t = programAwardSummaryViewService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	// 프로그램 view   개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/programs/{programSeq}")
	public <T> ResponseEntity<?> getListByProgramSeq(@PathVariable Long programSeq) {
		return programAwardSummaryViewService.getListByProgramSeq(programSeq);
	}
		
	// 프로그램 view   개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/programs/codes/{programCode}")
	public <T> ResponseEntity<?> getListByProgramCode(@PathVariable String programCode) {
		return programAwardSummaryViewService.getListByProgramCode(programCode);
	}

}
