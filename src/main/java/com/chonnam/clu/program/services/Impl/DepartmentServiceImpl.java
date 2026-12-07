package com.chonnam.clu.program.services.Impl;

import java.util.*;

import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.program.repositories.CourseRepository;
import com.chonnam.clu.program.repositories.UniversityRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.DepartmentDto;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.repositories.DepartmentRepository;
import com.chonnam.clu.program.services.DepartmentService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;

import javax.swing.text.html.Option;

import static java.util.Objects.nonNull;


@Service
public class DepartmentServiceImpl implements DepartmentService {
	
	private final Logger LOG = LogManager.getLogger(DepartmentServiceImpl.class);

	@Autowired
	private DepartmentRepository departmentRepository;
	@Autowired
	private UniversityRepository universityRepository;
	@Autowired
	private CourseRepository courseRepository;

	@Override
	public Department findBySeq (Long seq) {
		return departmentRepository.findBySeq(seq);
	}

	@Override
	public Boolean chkName (Department department) {
		Department originDepartment = findBySeq(department.getSeq());

		if (nonNull(originDepartment)) {
			if (originDepartment.getCourse().getSeq().equals(department.getCourse().getSeq()) && originDepartment.getUniversity().getSeq().equals(department.getUniversity().getSeq())) {
				return false;
			} else {
				List<Department> departmentList = new ArrayList<>();
				if (nonNull(department.getUniversity()) && nonNull(department.getCourse())) {
					departmentList = departmentRepository.findByUniversitySeqAndCourseSeqAndName(department.getUniversity().getSeq(), department.getName(), department.getCourse().getSeq());
				}

				return departmentList.size() > 0;
			}
		} else {
			List<Department> departmentList = new ArrayList<>();
			if (nonNull(department.getUniversity()) && nonNull(department.getCourse())) {
				departmentList = departmentRepository.findByUniversitySeqAndCourseSeqAndName(department.getUniversity().getSeq(), department.getName(), department.getCourse().getSeq());
			}

			return departmentList.size() > 0;
		}
	}

	@Override
	public Map<String, Object> findByUniversitySeqOrCourseSeqOrNameOrUseClassOrKind(Specification<Department> departmentSpecification, Pageable pageable) {
		Page<Department> departments = departmentRepository.findAll(departmentSpecification, pageable);
		Map<String, Object> returnPageData = new HashMap<>();

		returnPageData.put("total", departments.getTotalElements());
		returnPageData.put("data", departments.getContent());

		return returnPageData;
	}
	
	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = departmentRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public DepartmentDto getOneById(String id) {
		Department department =  departmentRepository.findById(id);
		
		DepartmentDto dto = new DepartmentDto(department.getSeq(), department.getId(), department.getName(),
				department.getNameEn(), department.getDisplayOrder(), department.getUniversity(), department.getKind(),
				department.getKindName(), department.getCourse(), department.getNote(), department.getUseClass(),
				department.getInserted(), department.getInsertedId(), department.getInsertedIp(),
				department.getUpdated(), department.getUpdatedId(), department.getUpdatedIp());
		return dto;
	}
	

	@Override
	public DepartmentDto getOneBySeq(Long seq) {
		Department department =  departmentRepository.getOne(seq);
		DepartmentDto dto = null;
		
		if(department!=null) {
			
			dto = new DepartmentDto(department.getSeq(), department.getId(), department.getName(),
					department.getNameEn(), department.getDisplayOrder(), department.getUniversity(), department.getKind(),
					department.getKindName(), department.getCourse(), department.getNote(), department.getUseClass(),
					department.getInserted(), department.getInsertedId(), department.getInsertedIp(),
					department.getUpdated(), department.getUpdatedId(), department.getUpdatedIp());
		}
		
		return dto;
	}
	
	@Override
	public List<DepartmentDto> getListByUniversitySeq(Long universitySeq) {
		
		List<Department> list = departmentRepository.findByUniversitySeq(universitySeq);
		
		List<DepartmentDto> dtolist = new ArrayList<DepartmentDto>();
		
		for (int i = 0; i < list.size(); i++) {
			Department department = list.get(i);
			DepartmentDto dto = new DepartmentDto(department.getSeq(), department.getId(), department.getName(),
					department.getNameEn(), department.getDisplayOrder(), department.getUniversity(), department.getKind(),
					department.getKindName(), department.getCourse(), department.getNote(), department.getUseClass(),
					department.getInserted(), department.getInsertedId(), department.getInsertedIp(),
					department.getUpdated(), department.getUpdatedId(), department.getUpdatedIp());
			dtolist.add(dto);
		}
		
		return dtolist;
		
		
	}
	
	@Override
	public List<DepartmentDto> getListByUniversityId(String universityId) {
		
		List<Department> list = departmentRepository.findByUniversityId(universityId);
		
		List<DepartmentDto> dtolist = new ArrayList<DepartmentDto>();
		
		for (int i = 0; i < list.size(); i++) {

			Department department = list.get(i);
			DepartmentDto dto = new DepartmentDto(department.getSeq(), department.getId(), department.getName(),
					department.getNameEn(), department.getDisplayOrder(), department.getUniversity(), department.getKind(),
					department.getKindName(), department.getCourse(), department.getNote(), department.getUseClass(),
					department.getInserted(), department.getInsertedId(), department.getInsertedIp(),
					department.getUpdated(), department.getUpdatedId(), department.getUpdatedIp());
			dtolist.add(dto);
		}
		
		return dtolist;
		
		
	}
	
	@Override
	public List<DepartmentDto> getListByUniversitySeqAndKind(Long universitySeq, int kind) {
		
		List<Department> list = departmentRepository.findByUniversitySeqAndKind(universitySeq, kind);
		
		List<DepartmentDto> dtolist = new ArrayList<DepartmentDto>();
		
		for (int i = 0; i < list.size(); i++) {
			Department department = list.get(i);
			DepartmentDto dto = new DepartmentDto(department.getSeq(), department.getId(), department.getName(),
					department.getNameEn(), department.getDisplayOrder(), department.getUniversity(), department.getKind(),
					department.getKindName(), department.getCourse(), department.getNote(), department.getUseClass(),
					department.getInserted(), department.getInsertedId(), department.getInsertedIp(),
					department.getUpdated(), department.getUpdatedId(), department.getUpdatedIp());
			dtolist.add(dto);
		}
		
		return dtolist;
	}
	
	@Override
	public List<DepartmentDto> getListByUniversityIdAndKind(String universityId, int kind) {
		
		List<Department> list = departmentRepository.findByUniversityIdAndKind(universityId, kind);
		
		List<DepartmentDto> dtolist = new ArrayList<DepartmentDto>();
		
		for (int i = 0; i < list.size(); i++) {
			Department department = list.get(i);
			DepartmentDto dto = new DepartmentDto(department.getSeq(), department.getId(), department.getName(),
					department.getNameEn(), department.getDisplayOrder(), department.getUniversity(), department.getKind(),
					department.getKindName(), department.getCourse(), department.getNote(), department.getUseClass(),
					department.getInserted(), department.getInsertedId(), department.getInsertedIp(),
					department.getUpdated(), department.getUpdatedId(), department.getUpdatedIp());
			dtolist.add(dto);
		}
		
		return dtolist;
	}
	
	@Override
	public List<DepartmentDto> getListByCourseSeq(Long courseSeq) {
		
		List<Department> list = departmentRepository.findByCourseSeq(courseSeq);
		
		List<DepartmentDto> dtolist = new ArrayList<DepartmentDto>();
		
		for (int i = 0; i < list.size(); i++) {

			Department department = list.get(i);
			DepartmentDto dto = new DepartmentDto(department.getSeq(), department.getId(), department.getName(),
					department.getNameEn(), department.getDisplayOrder(), department.getUniversity(), department.getKind(),
					department.getKindName(), department.getCourse(), department.getNote(), department.getUseClass(),
					department.getInserted(), department.getInsertedId(), department.getInsertedIp(),
					department.getUpdated(), department.getUpdatedId(), department.getUpdatedIp());
			dtolist.add(dto);
		}
		
		return dtolist;
		
		
	}
	
	@Override
	public List<DepartmentDto> getListByCourseId(String courseId) {
		
		List<Department> list = departmentRepository.findByCourseId(courseId);
		
		List<DepartmentDto> dtolist = new ArrayList<DepartmentDto>();
		
		for (int i = 0; i < list.size(); i++) {

			Department department = list.get(i);
			DepartmentDto dto = new DepartmentDto(department.getSeq(), department.getId(), department.getName(),
					department.getNameEn(), department.getDisplayOrder(), department.getUniversity(), department.getKind(),
					department.getKindName(), department.getCourse(), department.getNote(), department.getUseClass(),
					department.getInserted(), department.getInsertedId(), department.getInsertedIp(),
					department.getUpdated(), department.getUpdatedId(), department.getUpdatedIp());
			dtolist.add(dto);
		}
		
		return dtolist;
		
		
	}
	
	@Override
	public List<DepartmentDto> getListByUniversitySeqAndCourseSeq(Long universitySeq, Long courseSeq) {
		
		List<Department> list = departmentRepository.findListByUniversitySeqAndCourseSeq(universitySeq, courseSeq);
		
		List<DepartmentDto> dtolist = new ArrayList<DepartmentDto>();
		
		for (int i = 0; i < list.size(); i++) {

			Department department = list.get(i);
			DepartmentDto dto = new DepartmentDto(department.getSeq(), department.getId(), department.getName(),
					department.getNameEn(), department.getDisplayOrder(), department.getUniversity(), department.getKind(),
					department.getKindName(), department.getCourse(), department.getNote(), department.getUseClass(),
					department.getInserted(), department.getInsertedId(), department.getInsertedIp(),
					department.getUpdated(), department.getUpdatedId(), department.getUpdatedIp());
			dtolist.add(dto);
		}
		
		return dtolist;
		
		
	}
	
	@Override
	public List<DepartmentDto> getListByUniversityIdAndCourseId(String universityId, String courseId) {
		
		List<Department> list = departmentRepository.findListByUniversityIdAndCourseId(universityId, courseId);
		
		List<DepartmentDto> dtolist = new ArrayList<DepartmentDto>();
		
		for (int i = 0; i < list.size(); i++) {

			Department department = list.get(i);
			DepartmentDto dto = new DepartmentDto(department.getSeq(), department.getId(), department.getName(),
					department.getNameEn(), department.getDisplayOrder(), department.getUniversity(), department.getKind(),
					department.getKindName(), department.getCourse(), department.getNote(), department.getUseClass(),
					department.getInserted(), department.getInsertedId(), department.getInsertedIp(),
					department.getUpdated(), department.getUpdatedId(), department.getUpdatedIp());
			dtolist.add(dto);
		}
		
		return dtolist;
		
		
	}

	@Override
	public DepartmentDto insert(Department department) {
		Boolean isUseClass = Optional.ofNullable(department)
									.map(Department::getUseClass)
									.isPresent();
		
		Boolean isKind = Optional.ofNullable(department)
								.map(Department::getKind)
								.isPresent();

		if (!isUseClass) {
			department.setUseClass(1);	//	1: 사용함
		}
		
		if (!isKind) {
			department.setKind(1);	//	1: 학과
		}

		department.setInserted(new Date());
		department = departmentRepository.save(department);
		departmentRepository.refresh(department);

		DepartmentDto dto = new DepartmentDto(department.getSeq(), department.getId(), department.getName(),
				department.getNameEn(), department.getDisplayOrder(), department.getUniversity(), department.getKind(),
				department.getKindName(), department.getCourse(), department.getNote(), department.getUseClass(),
				department.getInserted(), department.getInsertedId(), department.getInsertedIp(),
				department.getUpdated(), department.getUpdatedId(), department.getUpdatedIp());
		return dto;
	}


	@Override
	public DepartmentDto update(Department department) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		Department existing = departmentRepository.getOne(department.getSeq());
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(department, existing);
		// dynamic update end
		department =  departmentRepository.save(existing);
		departmentRepository.refresh(department);
		
		DepartmentDto dto = new DepartmentDto(department.getSeq(), department.getId(), department.getName(),
				department.getNameEn(), department.getDisplayOrder(), department.getUniversity(), department.getKind(),
				department.getKindName(), department.getCourse(), department.getNote(), department.getUseClass(),
				department.getInserted(), department.getInsertedId(), department.getInsertedIp(),
				department.getUpdated(), department.getUpdatedId(), department.getUpdatedIp());
		return dto;
	}


	@Override
	public DepartmentDto update(String id, Department department) {
		UpdateUtil updateUtil = new UpdateUtil();
		Department existing = departmentRepository.findById(id);
		existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(department, existing);
		department =  departmentRepository.save(existing);
		departmentRepository.refresh(department);
		
		DepartmentDto dto = new DepartmentDto(department.getSeq(), department.getId(), department.getName(),
				department.getNameEn(), department.getDisplayOrder(), department.getUniversity(), department.getKind(),
				department.getKindName(), department.getCourse(), department.getNote(), department.getUseClass(),
				department.getInserted(), department.getInsertedId(), department.getInsertedIp(),
				department.getUpdated(), department.getUpdatedId(), department.getUpdatedIp());
		return dto;
	}

	
	@Override
	public void delete(List<Long> seqList) {
		departmentRepository.delete(seqList);
	}

}
