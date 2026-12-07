package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.AnnualDto;
import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.utils.SearchParam;

public interface AnnualService {
	
	public AnnualDto insert(Annual annual);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public AnnualDto getOneBySeq(Long seq);
	public AnnualDto getOneById(String id);	
	public AnnualDto update(Annual annual);
	public AnnualDto update(String id, Annual annual);
	public void delete(List<Long> seqList);
	public Annual findById(Long id);

}
