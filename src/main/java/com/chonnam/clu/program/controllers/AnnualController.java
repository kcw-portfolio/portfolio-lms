package com.chonnam.clu.program.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.AnnualDto;
import com.chonnam.clu.program.dto.MajorDto;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.services.AnnualService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/annuals")
public class AnnualController {

	private final Logger LOG = LogManager.getLogger(AnnualController.class);

	@Autowired
	AnnualService annualService;

	
	// 연차관리  목록 조회
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, Annual.DEFAULT_ORDER_STRING);
			t = annualService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	// 연차관리 개별 조회
	@GetMapping("/{seq}")
	public AnnualDto getOneBySeq(@PathVariable Long seq) {
		return annualService.getOneBySeq(seq);
	}
	
	// 연차관리  개별 조회
	@GetMapping("/ids/{id}")
	public AnnualDto getOneById(@PathVariable String id) {
		return annualService.getOneById(id);
	}
	
	// 연차관리  입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public AnnualDto insert(HttpServletRequest req, @RequestBody Annual annual) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		annual.setInsertedIp(clientIp);
		return annualService.insert(annual);
	}


	// 연차관리  개별 수정
	@PutMapping()
	public AnnualDto update(HttpServletRequest req, @RequestBody Annual annual) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		annual.setUpdatedIp(clientIp);
		return annualService.update(annual);
	}
	
	// 연차관리  개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/ids/{id}")
	public  AnnualDto update(HttpServletRequest req, @PathVariable String id, @RequestBody Annual annual) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		annual.setUpdatedIp(clientIp);
		return annualService.update(id, annual);
	}

	// 연차관리  개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		annualService.delete(seqList);
	}	
}
