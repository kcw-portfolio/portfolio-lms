package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import com.chonnam.clu.program.dto.ReportDto;
import com.chonnam.clu.program.models.Report;
import com.chonnam.clu.utils.SearchParam;

public interface ReportService {
	
	public ReportDto insert(Report report);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public ReportDto getOneBySeq(Long seq);
	public ReportDto getOneById(String id);
	public ReportDto update(Report report);
	public ReportDto update(String id, Report report);
	public void delete(List<Long> seqList);
	public Map<String, Object> findByTitleOrIdOrUpdated(Specification<Report> reportSpecification, Pageable pageable);
	public void countUpdate(Long seq);
}
