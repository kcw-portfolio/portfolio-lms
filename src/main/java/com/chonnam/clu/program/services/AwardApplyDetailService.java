package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.AwardApplyDetailDto;
import com.chonnam.clu.program.models.AwardApplyDetail;
import com.chonnam.clu.utils.SearchParam;

public interface AwardApplyDetailService {
	
	public List<AwardApplyDetailDto> insertMulti(List<AwardApplyDetail> awardApplyDetails);	
	public AwardApplyDetailDto insert(AwardApplyDetail awardApplyDetail);
	public <T> T findAll(Long porgramSeq, Long awardApplySeq, SearchParam searchParam, Map<String, String> parameters);
	public List<AwardApplyDetailDto> getListByAwardApply(Long awardApplySeq);
	public AwardApplyDetailDto getOneBySeq(Long seq);
	public AwardApplyDetailDto update(AwardApplyDetail awardApplyDetail);
	public void deleteByAwardApply(Long awardApplySeq);	
	public void delete(List<Long> seqList);

}
