package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import com.chonnam.clu.program.dto.ProgramReviewDto;
import com.chonnam.clu.program.models.ProgramReview;
import com.chonnam.clu.utils.SearchParam;

public interface ProgramReviewService {
	
	public ProgramReviewDto insert(ProgramReview programReview);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public ProgramReviewDto getOneBySeq(Long seq);
	public ProgramReviewDto update(ProgramReview programReview);
	public void delete(List<Long> seqList);
	public ProgramReviewDto findByProgramApplySeq(Long seq);
	public boolean checkIsWritten(Long seq);
	public Map<String, Object> findByUniversityNameOrCourseNameOrProgramName(Specification<ProgramReview> programReviewSpecification, Pageable pageable);
	public List<ProgramReviewDto> findByProgramApplySeqs(Long seq);
	public List<ProgramReviewDto> findByProgramSeq(Long programSeq);
	//kcw
	public List<ProgramReviewDto> findByProgramlistProgramSeqs(Long seq);
	public ProgramReview findById(Long seq);
}
