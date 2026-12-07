package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import com.chonnam.clu.program.dto.PDSPublicDto;
import com.chonnam.clu.program.models.PDSPublic;
import com.chonnam.clu.utils.SearchParam;

public interface PDSPublicService {
	
	public PDSPublicDto insert(PDSPublic pDSPublic);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public PDSPublicDto getOneBySeq(Long seq);
	public PDSPublicDto getOneById(String id);	
	public PDSPublicDto update(PDSPublic pDSPublic);
	public PDSPublicDto update(String id, PDSPublic pDSPublic);
	public void countUpdate(Long seq);
	public void delete(List<Long> seqList);
	public Map<String, Object> findByTitleOrIdOrUpdated(Specification<PDSPublic> pdsPublicSpecification, Pageable pageable);
}
