package com.chonnam.clu.program.services;


import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import com.chonnam.clu.program.dto.NoticeDto;
import com.chonnam.clu.program.models.Notice;
import com.chonnam.clu.utils.SearchParam;

public interface NoticeService {
	
	public NoticeDto insert(Notice notice);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public NoticeDto getOneBySeq(Long seq);
	public NoticeDto getOneById(String id);	
	public NoticeDto update(Notice notice);
	public NoticeDto update(String id, Notice notice);
	public void delete(List<Long> seqList);
	public Map<String,Object> findByStartDateAndEndDate(Specification<Notice> noticeSpecification, Pageable pageable);
	public void countUpdate(Long seq);
}
