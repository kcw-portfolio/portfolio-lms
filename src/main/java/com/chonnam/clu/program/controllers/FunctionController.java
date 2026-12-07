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
import com.chonnam.clu.program.dto.FunctionDto;
import com.chonnam.clu.program.dto.MajorDto;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.Function;
import com.chonnam.clu.program.services.FunctionService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/functions")
public class FunctionController {

	private final Logger LOG = LogManager.getLogger(FunctionController.class);

	@Autowired
	FunctionService functionService;

	
	// 프로그램 기능  목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null);
			t = functionService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	// 프로그램 기능 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	public FunctionDto getOneBySeq(@PathVariable Long seq) {
		return functionService.getOneBySeq(seq);
	}
	
	// 프로그램 기능  개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/ids/{id}")
	public FunctionDto getOneById(@PathVariable String id) {
		return functionService.getOneById(id);
	}
	
	// 프로그램 기능  입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public FunctionDto insert(HttpServletRequest req, @RequestBody Function function) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		function.setInsertedIp(clientIp);
		return functionService.insert(function);
	}


	// 프로그램 기능  개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public FunctionDto update(HttpServletRequest req, @RequestBody Function function) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		function.setUpdatedIp(clientIp);
		return functionService.update(function);
	}
	
	// 프로그램 기능  개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/ids/{id}")
	public  FunctionDto update(HttpServletRequest req, @PathVariable String id, @RequestBody Function function) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		function.setUpdatedIp(clientIp);
		return functionService.update(id, function);
	}

	// 프로그램 기능  개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		functionService.delete(seqList);
	}	
}
