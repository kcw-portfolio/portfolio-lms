package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.UniversityDto;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.utils.SearchParam;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

public interface UniversityService {
	
	public UniversityDto insert(University university);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters, Staff staff);
	public UniversityDto getOneBySeq(Long seq);
	public UniversityDto getOneById(String id);
	public UniversityDto update(University university);
	public UniversityDto update(String id, University university);
	public void delete(List<Long> seqList);
	public Map<String, Object> findByIdOrNameOrUseClass(Specification<University> universitySpecification, Pageable pageable);
	public Boolean chkId (University university);
	public Boolean chkName (University university);
	public University findBySeq(Long seq);
	public List<University> findAllUniversity();
}
