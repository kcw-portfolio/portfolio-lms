package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import com.chonnam.clu.program.dto.PDSPrivateDto;
import com.chonnam.clu.program.models.PDSPrivate;
import com.chonnam.clu.utils.SearchParam;

public interface PDSPrivateService {
	
	public PDSPrivateDto insert(PDSPrivate pDSPrivate);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public PDSPrivateDto getOneBySeq(Long seq);
	public PDSPrivateDto getOneById(String id);	
	public PDSPrivateDto update(PDSPrivate pDSPrivate);
	public PDSPrivateDto update(String id, PDSPrivate pDSPrivate);
	public void delete(List<Long> seqList);
	public Map<String, Object> findByTitleOrIdOrUpdated(Specification<PDSPrivate> pdsPrivateSpecification, Pageable pageable);
	public void countUpdate(Long seq);
}
