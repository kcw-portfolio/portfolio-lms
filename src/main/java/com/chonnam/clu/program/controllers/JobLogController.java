package com.chonnam.clu.program.controllers;

import com.chonnam.clu.config.ServiceModeProperties;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.JobLogDto;
import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.CommonSpec;
import com.chonnam.clu.program.models.JobLog;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.program.repositories.JobLogRepository;
import com.chonnam.clu.program.repositories.StaffRepository;
import com.chonnam.clu.program.services.JobLogService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static java.util.Objects.nonNull;

@RestController
@RequestMapping("/api/joblogs")
public class JobLogController {

	private final Logger LOG = LogManager.getLogger(JobLogController.class);

	@Autowired
	JobLogService jobLogService;

	@Autowired
	JobLogRepository jobLogRepository;
	
	@Autowired
	StaffRepository staffRepository;
	
	@Autowired
	ServiceModeProperties serviceModeProperties;
	
	// 작업 로그 목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> ResponseEntity<?> findAll(HttpServletRequest req,@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;		
		try {			
			searchParam = searchParameterSet.setParams(parameters, null, JobLog.DEFAULT_ORDER_STRING);
			t = jobLogService.findAll(searchParam, parameters);

			return new ResponseEntity<Object>(t, HttpStatus.OK);
		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
		//return t;
	}
	
	// 작업 로그 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	public JobLogDto getOneBySeq(@PathVariable Long seq) {
		return jobLogService.getOneBySeq(seq);
	}
	
}
