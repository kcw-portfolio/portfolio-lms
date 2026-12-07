package com.chonnam.clu.program.services.Impl;

import static java.util.Objects.nonNull;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.CourseDto;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.repositories.CourseRepository;
import com.chonnam.clu.program.services.CourseService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class CourseServiceImpl implements CourseService {
	
	private final Logger LOG = LogManager.getLogger(CourseServiceImpl.class);

	@Autowired
	private CourseRepository courseRepository;

	@Override
	public Boolean chkId (Course course) {
		Course originCourse = courseRepository.findBySeq(course.getSeq());

		if (nonNull(originCourse)) {
			if (originCourse.getId().equalsIgnoreCase(course.getId())) {
				return false;
			} else
				return courseRepository.existsById(course.getId());
		} else
			return courseRepository.existsById(course.getId());
	}

	@Override
	public Boolean chkName (Course course) {
		Course originCourse = courseRepository.findBySeq(course.getSeq());

		if (nonNull(originCourse)) {
			if (originCourse.getName().equalsIgnoreCase(course.getName())) {
				return false;
			} else
				return courseRepository.existsByName(course.getName());
		} else {
			return courseRepository.existsByName(course.getName());
		}
	}

	@Override
	public Map<String, Object> findByIdOrNameOrUseClass(Specification<Course> courseSpecification, Pageable pageable) {
		Page<Course> courses = courseRepository.findAll(courseSpecification, pageable);
		Map<String, Object> returnPageData = new HashMap<>();

		returnPageData.put("total", courses.getTotalElements());
		returnPageData.put("data", courses.getContent());

		return returnPageData;
	}

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters, Staff staff) {
		T t = courseRepository.findAll(searchParam, parameters, staff);
		return t;
	}

	@Override
	public CourseDto getOneById(String id) {
		Course course =  courseRepository.findById(id);
		CourseDto dto = new CourseDto(course.getSeq(), course.getId(), course.getName(), 
				course.getNameEn(), course.getDisplayOrder(), course.getNote(),
				course.getUseClass(), course.getInserted(), course.getInsertedId(), course.getInsertedIp(),
				course.getUpdated(), course.getUpdatedId(), course.getUpdatedIp());
		return dto;
	}
	


	@Override
	public CourseDto getOneBySeq(Long seq) {
		Course course =  courseRepository.getOne(seq);
		CourseDto dto = null;
		
		if(course!=null) {			
			dto = new CourseDto(course.getSeq(), course.getId(), course.getName(), 
					course.getNameEn(), course.getDisplayOrder(), course.getNote(),
					course.getUseClass(), course.getInserted(), course.getInsertedId(), course.getInsertedIp(),
					course.getUpdated(), course.getUpdatedId(), course.getUpdatedIp());
		}
		
		return dto;
	}
	
	@Override
	public CourseDto getListByDepartment(Long departmentSeq) {
		
		Course course =  courseRepository.findByDepartment(departmentSeq);
		
		CourseDto dto = null;
		
		if(course!=null) {			
			dto = new CourseDto(course.getSeq(), course.getId(), course.getName(), 
					course.getNameEn(), course.getDisplayOrder(), course.getNote(),
					course.getUseClass(), course.getInserted(), course.getInsertedId(), course.getInsertedIp(),
					course.getUpdated(), course.getUpdatedId(), course.getUpdatedIp());
		}
		
		return dto;
	}

	@Override
	public CourseDto insert(Course course) {
		course.setUseClass(1);
		course.setInserted(new Date());
		course = courseRepository.save(course);
		courseRepository.refresh(course);
		CourseDto dto = new CourseDto(course.getSeq(), course.getId(), course.getName(), 
				course.getNameEn(), course.getDisplayOrder(), course.getNote(),
				course.getUseClass(), course.getInserted(), course.getInsertedId(), course.getInsertedIp(),
				course.getUpdated(), course.getUpdatedId(), course.getUpdatedIp());
		return dto;
	}

	
	@Override
	public CourseDto update(Course course) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		Course existing = courseRepository.getOne(course.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(course, existing);
		// dynamic update end
		course =  courseRepository.save(existing);
		courseRepository.refresh(course);
		CourseDto dto = new CourseDto(course.getSeq(), course.getId(), course.getName(), 
				course.getNameEn(), course.getDisplayOrder(), course.getNote(),
				course.getUseClass(), course.getInserted(), course.getInsertedId(), course.getInsertedIp(),
				course.getUpdated(), course.getUpdatedId(), course.getUpdatedIp());
		return dto;
	}

	@Override
	public CourseDto update(String id, Course course) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		Course existing = courseRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(course, existing);
		// dynamic update end
		course =  courseRepository.save(existing);
		courseRepository.refresh(course);
		CourseDto dto = new CourseDto(course.getSeq(), course.getId(), course.getName(), 
				course.getNameEn(), course.getDisplayOrder(), course.getNote(),
				course.getUseClass(), course.getInserted(), course.getInsertedId(), course.getInsertedIp(),
				course.getUpdated(), course.getUpdatedId(), course.getUpdatedIp());
		return dto;
	}

	
	
	@Override
	public void delete(List<Long> seqList) {
		courseRepository.delete(seqList);
	}

	@Override
	public Optional<Course> findBySeqOrigin(Long seq) {
		return courseRepository.findById(seq);
	}
	
	

}
