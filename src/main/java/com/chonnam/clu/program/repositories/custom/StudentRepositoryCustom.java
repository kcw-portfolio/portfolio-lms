package com.chonnam.clu.program.repositories.custom;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.utils.SearchParam;

public interface StudentRepositoryCustom {

	public <T>T findAll(SearchParam searchParam, Map<String, String> parameters);
	public List<String> checkDeletable(List<Long> seqList);
	public Integer deleteForce(List<Long> seqList);
}
