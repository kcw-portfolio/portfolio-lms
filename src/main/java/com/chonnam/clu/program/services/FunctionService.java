package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.FunctionDto;
import com.chonnam.clu.program.models.Function;
import com.chonnam.clu.utils.SearchParam;

public interface FunctionService {
	
	public FunctionDto insert(Function function);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public FunctionDto getOneBySeq(Long seq);
	public FunctionDto getOneById(String id);	
	public FunctionDto update(Function function);
	public FunctionDto update(String id, Function function);
	public void delete(List<Long> seqList);

}
