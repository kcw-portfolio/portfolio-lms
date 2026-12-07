package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.chonnam.clu.program.models.views.ProgramView;
import com.chonnam.clu.program.views.dto.ProgramViewDto;
import com.chonnam.clu.utils.SearchParam;

public interface ProgramIndivisualViewService {
	
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public <T> ResponseEntity<?> getListByProgramSeq(Long programSeq);	
	public <T> ResponseEntity<?> getListByProgramCode(String programCode);
}
