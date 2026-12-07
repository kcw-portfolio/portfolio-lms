package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.DepartmentDto;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.utils.SearchParam;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.PathVariable;

public interface DepartmentService {
	
	public DepartmentDto insert(Department department);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public DepartmentDto getOneBySeq(Long seq);
	public List<DepartmentDto> getListByUniversitySeq(Long universitySeq);	
	public List<DepartmentDto> getListByUniversityId(String universityId);
	public List<DepartmentDto> getListByUniversitySeqAndKind(Long universitySeq, int kind);
	public List<DepartmentDto> getListByUniversityIdAndKind(String universityId, int kind);
	public List<DepartmentDto> getListByCourseSeq(Long courseSeq);
	public List<DepartmentDto> getListByCourseId(String courseId);
	public List<DepartmentDto> getListByUniversitySeqAndCourseSeq(Long universitySeq, Long courseSeq);
	public List<DepartmentDto> getListByUniversityIdAndCourseId(String universityId, String courseId);
	public DepartmentDto getOneById(String id);
	public DepartmentDto update(Department department);
	public DepartmentDto update(String id, Department department);
	public void delete(List<Long> seqList);
	public Map<String, Object> findByUniversitySeqOrCourseSeqOrNameOrUseClassOrKind(Specification<Department> departmentSpecification, Pageable pageable);
	public Boolean chkName(Department department);
	public Department findBySeq(Long seq);
}
