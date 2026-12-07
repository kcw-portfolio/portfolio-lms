package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.StaffMenuDto;
import com.chonnam.clu.program.models.StaffMenu;
import com.chonnam.clu.utils.SearchParam;

public interface StaffMenuService {
	
	public StaffMenuDto insert(StaffMenu staffMenu);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public StaffMenuDto getOneBySeq(Long seq);
	public StaffMenuDto update(StaffMenu staffMenu);
	public void delete(List<Long> seqList);

}
