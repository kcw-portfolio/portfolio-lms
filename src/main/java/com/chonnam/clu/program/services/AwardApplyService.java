package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import org.springframework.core.io.Resource;

import com.chonnam.clu.program.dto.AwardApplyDto;
import com.chonnam.clu.program.models.AwardApply;
import com.chonnam.clu.utils.SearchParam;

public interface AwardApplyService {
	
	public AwardApplyDto insert(AwardApply awardApply);
	public <T> T findAll(Long programSeq, SearchParam searchParam, Map<String, String> parameters);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public AwardApplyDto getOneBySeq(Long seq);
	public AwardApplyDto update(AwardApply awardApply);
	public AwardApplyDto update2(AwardApply awardApply, Integer statusCode);
	public void deleteByProgram(Long programSeq);
	public Integer delete(List<Long> seqList);
	public Resource excelPrint(Long seq);//
	public Boolean existsAwardApply(Long seq, Long programSeq);
}
