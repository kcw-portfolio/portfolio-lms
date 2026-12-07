package com.chonnam.clu.program.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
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
import com.chonnam.clu.program.dto.AuthLevelMenuDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.AuthLevelMenu;
import com.chonnam.clu.program.services.AuthLevelMenuService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/authlevelmenus")
public class AuthLevelMenuController {

	private final Logger LOG = LogManager.getLogger(AuthLevelMenuController.class);

	@Autowired
	AuthLevelMenuService authLevelMenuService;

	
	// 권한별 메뉴  목록 조회
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null);
			t = authLevelMenuService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	// 권한별 메뉴 개별 조회
	@GetMapping("/{seq}")
	public AuthLevelMenuDto getOneBySeq(@PathVariable Long seq) {
		return authLevelMenuService.getOneBySeq(seq);
	}
	
	// 특정 권한별 메뉴 전체 조회
	@GetMapping("/levels/{levelId}")
	public <T> ResponseEntity<?> findByLevelId(@PathVariable Long levelId) {
		//return authLevelMenuService.findByLevelIdAndFunctionId(levelId, null);
		return authLevelMenuService.findByLevelIdAndFunctionId(levelId, "f000001");	//임시수정		
	}
	
	// 특정 권한+특정 기능ID별 메뉴 전체 조회
	@GetMapping("/levels/{levelId}/functions/{functionId}")
	public <T> ResponseEntity<?> findByLevelIdAndFunctionId(@PathVariable Long levelId, @PathVariable String functionId) {
		return authLevelMenuService.findByLevelIdAndFunctionId(levelId, functionId);
	}
	
	// 특정 권한+특정 기능ID별 메뉴 전체 조회
	@GetMapping("/levels/{levelId}/menus/{menuId}/functions/{functionId}")
	public <T> ResponseEntity<?> findByLevelIdAndMenuIdAndFunctionId(@PathVariable Long levelId, @PathVariable String menuId, @PathVariable String functionId) {
		return authLevelMenuService.findByLevelIdAndMenuIdAndFunctionId(levelId, menuId, functionId);
	}

	// 권한별 메뉴  입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public AuthLevelMenuDto insert(HttpServletRequest req, @RequestBody AuthLevelMenu authLevelMenu) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		authLevelMenu.setInsertedIp(clientIp);
		return authLevelMenuService.insert(authLevelMenu);
	}


	// 직원 메뉴  개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public AuthLevelMenuDto update(HttpServletRequest req, @RequestBody AuthLevelMenu authLevelMenu) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		authLevelMenu.setUpdatedIp(clientIp);
		return authLevelMenuService.update(authLevelMenu);
	}

	// 권한별 메뉴  개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		authLevelMenuService.delete(seqList);
	}	
}
