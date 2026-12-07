package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.MenuFunctionDto;
import com.chonnam.clu.program.models.MenuFunction;
import com.chonnam.clu.utils.SearchParam;

public interface MenuFunctionService {
	
	public MenuFunctionDto insert(MenuFunction menuFunction);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public MenuFunctionDto getOneBySeq(Long seq);
	public MenuFunctionDto update(MenuFunction menuFunction);
	public void delete(List<Long> seqList);

}
