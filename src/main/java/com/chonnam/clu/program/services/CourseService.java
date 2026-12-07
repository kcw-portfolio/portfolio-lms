package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import com.chonnam.clu.program.dto.CourseDto;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.utils.SearchParam;

public interface CourseService {
	
	public CourseDto insert(Course course);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters, Staff staff);
	public CourseDto getOneBySeq(Long seq);
	public CourseDto getListByDepartment(Long departmentSeq);
	public CourseDto getOneById(String id);	
	public CourseDto update(Course course);
	public CourseDto update(String id, Course course);
	public void delete(List<Long> seqList);
	public Map<String, Object> findByIdOrNameOrUseClass(Specification<Course> courseSpecification, Pageable pageable);
	public Boolean chkId(Course course);
	public Boolean chkName(Course course);
	public Optional<Course> findBySeqOrigin(Long seq);
}
