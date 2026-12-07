package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.chonnam.clu.program.dto.AuthLevelMenuDto;
import com.chonnam.clu.program.models.AuthLevelMenu;
import com.chonnam.clu.utils.SearchParam;

public interface AuthLevelMenuService {
	
	public AuthLevelMenuDto insert(AuthLevelMenu authLevelMenu);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public AuthLevelMenuDto getOneBySeq(Long seq);
	public <T> ResponseEntity<?> findByLevelIdAndFunctionId(Long levelId, String functionId );	
	public <T> ResponseEntity<?> findByLevelIdAndMenuIdAndFunctionId(Long levelId, String menuId, String functionId );
	public AuthLevelMenuDto update(AuthLevelMenu authLevelMenu);
	public void delete(List<Long> seqList);

}
