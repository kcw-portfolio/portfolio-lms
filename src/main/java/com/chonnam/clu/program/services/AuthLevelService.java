package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.AuthLevelDto;
import com.chonnam.clu.program.models.AuthLevel;
import com.chonnam.clu.utils.SearchParam;

public interface AuthLevelService {
	
	public AuthLevelDto insert(AuthLevel authLevel);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public AuthLevelDto getOneBySeq(Long seq);
	public AuthLevelDto getOneById(String id);
	public AuthLevelDto update(AuthLevel authLevel);
	public AuthLevelDto update(String id, AuthLevel authLevel);
	public void delete(List<Long> seqList);
	public List<AuthLevel> getAuthLevels();
	public AuthLevel findById(Long seq);

}
