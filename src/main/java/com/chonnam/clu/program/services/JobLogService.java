package com.chonnam.clu.program.services;

import java.util.Map;

import com.chonnam.clu.program.dto.JobLogDto;
import com.chonnam.clu.utils.SearchParam;

public interface JobLogService {
	
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public JobLogDto getOneBySeq(Long seq);

}
