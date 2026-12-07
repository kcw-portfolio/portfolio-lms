package com.chonnam.clu.program.repositories.custom;

import java.util.Map;

import com.chonnam.clu.utils.SearchParam;

public interface AwardApplyDetailRepositoryCustom {

	public <T>T findAll(Long porgramSeq, Long awardApplySeq, SearchParam searchParam, Map<String, String> parameters);

}
