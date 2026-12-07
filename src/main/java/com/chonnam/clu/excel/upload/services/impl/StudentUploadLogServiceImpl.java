package com.chonnam.clu.excel.upload.services.impl;

import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.excel.upload.dto.StudentUploadLogDto;
import com.chonnam.clu.excel.upload.models.StudentUpload;
import com.chonnam.clu.excel.upload.models.StudentUploadLog;
import com.chonnam.clu.excel.upload.repositories.StudentUploadLogRepository;
import com.chonnam.clu.excel.upload.services.StudentUploadLogService;
import com.chonnam.clu.program.dto.DepartmentDto;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class StudentUploadLogServiceImpl implements StudentUploadLogService {
	
	private final Logger LOG = LogManager.getLogger(StudentUploadLogServiceImpl.class);

	@Autowired
	private StudentUploadLogRepository studentUploadLogRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = studentUploadLogRepository.findAll(searchParam, parameters);
		return t;
	}
	@Override
	public StudentUploadLogDto getOneBySeq(Long seq) {
		StudentUploadLog studentUploadLog =  studentUploadLogRepository.getOne(seq);
		StudentUploadLogDto dto = null;

		if (studentUploadLog != null) {
			dto = new StudentUploadLogDto(studentUploadLog.getSeq(), studentUploadLog.getStudentUploadSeq(),
					studentUploadLog.getOriginalSeq(), studentUploadLog.getUniversitySeq(),
					studentUploadLog.getUniversityCode(), studentUploadLog.getUniversityName(),
					studentUploadLog.getCourseSeq(), studentUploadLog.getCourseCode(), studentUploadLog.getCourseName(),
					studentUploadLog.getDepartmentSeq(), studentUploadLog.getDepartmentName(),
					studentUploadLog.getMajorName(), studentUploadLog.getId(), studentUploadLog.getPassword(),
					studentUploadLog.getName(), studentUploadLog.getNameEn(), studentUploadLog.getGrade(),
					studentUploadLog.getStudentNo(), studentUploadLog.getPhone(), studentUploadLog.getEmail(),
					studentUploadLog.getRegistrationNo(), studentUploadLog.getGender(),
					studentUploadLog.getGenderName(), studentUploadLog.getMilitary(),
					studentUploadLog.getMilitaryName(), studentUploadLog.getPasswordStatus(),
					studentUploadLog.getPasswordLastUpdated(), studentUploadLog.getCertificationStatus(),
					studentUploadLog.getCertificationLastUpdated(), studentUploadLog.getProgramCount(),
					studentUploadLog.getAnnualSeq(),
					studentUploadLog.getErrorCode(), studentUploadLog.getErrorMessage());
		}
		
		return dto;
	}


	@Override
	public StudentUploadLogDto insert(StudentUploadLog studentUploadLog) {
		studentUploadLog = studentUploadLogRepository.save(studentUploadLog);
		studentUploadLogRepository.refresh(studentUploadLog);
		StudentUploadLogDto dto = new StudentUploadLogDto(studentUploadLog.getSeq(),
				studentUploadLog.getStudentUploadSeq(), studentUploadLog.getOriginalSeq(),
				studentUploadLog.getUniversitySeq(), studentUploadLog.getUniversityCode(),
				studentUploadLog.getUniversityName(), studentUploadLog.getCourseSeq(), studentUploadLog.getCourseCode(),
				studentUploadLog.getCourseName(), studentUploadLog.getDepartmentSeq(),
				studentUploadLog.getDepartmentName(), studentUploadLog.getMajorName(), studentUploadLog.getId(),
				studentUploadLog.getPassword(), studentUploadLog.getName(), studentUploadLog.getNameEn(),
				studentUploadLog.getGrade(), studentUploadLog.getStudentNo(), studentUploadLog.getPhone(),
				studentUploadLog.getEmail(), studentUploadLog.getRegistrationNo(), studentUploadLog.getGender(),
				studentUploadLog.getGenderName(), studentUploadLog.getMilitary(), studentUploadLog.getMilitaryName(),
				studentUploadLog.getPasswordStatus(), studentUploadLog.getPasswordLastUpdated(),
				studentUploadLog.getCertificationStatus(), studentUploadLog.getCertificationLastUpdated(),
				studentUploadLog.getProgramCount(), studentUploadLog.getAnnualSeq(),studentUploadLog.getErrorCode(),
				studentUploadLog.getErrorMessage());
		return dto;
	}

	
	@Override
	public StudentUploadLogDto update(StudentUploadLog studentUploadLog) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		StudentUploadLog existing = studentUploadLogRepository.getOne(studentUploadLog.getSeq());
		updateUtil.copyNonNullProperties(studentUploadLog, existing);
		// dynamic update end
		studentUploadLog =  studentUploadLogRepository.save(existing);
		studentUploadLogRepository.refresh(studentUploadLog);
		StudentUploadLogDto dto = new StudentUploadLogDto(studentUploadLog.getSeq(),
				studentUploadLog.getStudentUploadSeq(), studentUploadLog.getOriginalSeq(),
				studentUploadLog.getUniversitySeq(), studentUploadLog.getUniversityCode(),
				studentUploadLog.getUniversityName(), studentUploadLog.getCourseSeq(), studentUploadLog.getCourseCode(),
				studentUploadLog.getCourseName(), studentUploadLog.getDepartmentSeq(),
				studentUploadLog.getDepartmentName(), studentUploadLog.getMajorName(), studentUploadLog.getId(),
				studentUploadLog.getPassword(), studentUploadLog.getName(), studentUploadLog.getNameEn(),
				studentUploadLog.getGrade(), studentUploadLog.getStudentNo(), studentUploadLog.getPhone(),
				studentUploadLog.getEmail(), studentUploadLog.getRegistrationNo(), studentUploadLog.getGender(),
				studentUploadLog.getGenderName(), studentUploadLog.getMilitary(), studentUploadLog.getMilitaryName(),
				studentUploadLog.getPasswordStatus(), studentUploadLog.getPasswordLastUpdated(),
				studentUploadLog.getCertificationStatus(), studentUploadLog.getCertificationLastUpdated(),
				studentUploadLog.getProgramCount(), studentUploadLog.getAnnualSeq(),studentUploadLog.getErrorCode(),
				studentUploadLog.getErrorMessage());
		return dto;
	}
	
	@Override
	public void delete(List<Long> seqList) {
		studentUploadLogRepository.delete(seqList);
	}

}
