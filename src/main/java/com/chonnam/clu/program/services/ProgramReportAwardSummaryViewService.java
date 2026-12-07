package com.chonnam.clu.program.services;

import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.chonnam.clu.utils.SearchParam;

public interface ProgramReportAwardSummaryViewService {
	
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public <T> ResponseEntity<?> getListByProgramSeq(Long programSeq);	
	public <T> ResponseEntity<?> getListByProgramCode(String programCode);
}
