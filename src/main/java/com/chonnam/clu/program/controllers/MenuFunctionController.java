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
import com.chonnam.clu.program.dto.MenuFunctionDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.MenuFunction;
import com.chonnam.clu.program.services.MenuFunctionService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/menufunctions")
public class MenuFunctionController {

	private final Logger LOG = LogManager.getLogger(MenuFunctionController.class);

	@Autowired
	MenuFunctionService menuFunctionService;

	
	// 메뉴 프로그램 기능  목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null);
			t = menuFunctionService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	// 메뉴 프로그램 기능 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	public MenuFunctionDto getOneBySeq(@PathVariable Long seq) {
		return menuFunctionService.getOneBySeq(seq);
	}	
	
	// 메뉴 프로그램 기능  입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public MenuFunctionDto insert(HttpServletRequest req, @RequestBody MenuFunction menuFunction) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		menuFunction.setInsertedIp(clientIp);
		return menuFunctionService.insert(menuFunction);
	}


	// 메뉴 프로그램 기능  개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public MenuFunctionDto update(HttpServletRequest req, @RequestBody MenuFunction menuFunction) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		menuFunction.setUpdatedIp(clientIp);
		return menuFunctionService.update(menuFunction);
	}


	// 메뉴 프로그램 기능  개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		menuFunctionService.delete(seqList);
	}	
}
