package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.MenuDto;
import com.chonnam.clu.program.models.Menu;
import com.chonnam.clu.utils.SearchParam;

public interface MenuService {
	
	public MenuDto insert(Menu menu);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public MenuDto getOneBySeq(Long seq);
	public MenuDto getOneById(String id);	
	public MenuDto update(Menu menu);
	public MenuDto update(String id, Menu menu);
	public void delete(List<Long> seqList);

}
