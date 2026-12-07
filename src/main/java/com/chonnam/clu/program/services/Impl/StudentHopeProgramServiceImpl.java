package com.chonnam.clu.program.services.Impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chonnam.clu.program.dto.StudentHopeProgramDto;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.models.StudentHopeProgram;
import com.chonnam.clu.program.repositories.CommonCodeRepository;
import com.chonnam.clu.program.repositories.StudentHopeProgramRepository;
import com.chonnam.clu.program.repositories.StudentRepository;
import com.chonnam.clu.program.services.CommonCodeService;
import com.chonnam.clu.program.services.StudentHopeProgramService;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class StudentHopeProgramServiceImpl implements StudentHopeProgramService {
	
	private final Logger LOG = LogManager.getLogger(StudentHopeProgramServiceImpl.class);

	@Autowired
	private StudentHopeProgramRepository studentHopeProgramRepository;
	

	@Autowired
	private CommonCodeRepository commonCodeRepository;

	@Autowired
	private StudentRepository studentRepository;
	
	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = studentHopeProgramRepository.findAll(searchParam, parameters);
		return t;
	}	
	

	@Override
	public List<StudentHopeProgramDto> findAllByStudentSeq(Long studentSeq) {
		List<StudentHopeProgramDto> dtoList = new ArrayList<StudentHopeProgramDto>();
		
		List<StudentHopeProgram> studentHopeProgramList = studentHopeProgramRepository.findAllByStudentSeq(studentSeq);
		
		for (StudentHopeProgram studentHopeProgram : studentHopeProgramList) {

			/*
			StudentHopeProgramDto dto = new StudentHopeProgramDto(studentHopeProgram.getSeq(), studentHopeProgram.getStudent(),
					studentHopeProgram.getHopeProgram(), studentHopeProgram.getValue(), 
					studentHopeProgram.getNote(), studentHopeProgram.getUseClass(), studentHopeProgram.getInserted(),
					studentHopeProgram.getInsertedId(), studentHopeProgram.getInsertedIp(), studentHopeProgram.getUpdated(),
					studentHopeProgram.getUpdatedId(), studentHopeProgram.getUpdatedIp());
			*/
			StudentHopeProgramDto dto = new StudentHopeProgramDto(studentHopeProgram.getSeq(), studentHopeProgram.getStudent(),
					studentHopeProgram.getHopeProgram(), studentHopeProgram.getValue());
			dtoList.add(dto);
		}

		return dtoList;
	}


	@Override
	public StudentHopeProgramDto getOneBySeq(Long seq) {
		StudentHopeProgram studentHopeProgram =  studentHopeProgramRepository.findBySeq(seq);
		StudentHopeProgramDto dto = null;
		
		if(studentHopeProgram!=null) {			
			/*
			dto = new StudentHopeProgramDto(studentHopeProgram.getSeq(), studentHopeProgram.getStudent(),
					studentHopeProgram.getHopeProgram(), studentHopeProgram.getValue(), 
					studentHopeProgram.getNote(), studentHopeProgram.getUseClass(), studentHopeProgram.getInserted(),
					studentHopeProgram.getInsertedId(), studentHopeProgram.getInsertedIp(), studentHopeProgram.getUpdated(),
					studentHopeProgram.getUpdatedId(), studentHopeProgram.getUpdatedIp());
			*/
			
			dto = new StudentHopeProgramDto(studentHopeProgram.getSeq(), studentHopeProgram.getStudent(),
					studentHopeProgram.getHopeProgram(), studentHopeProgram.getValue());
		}
		
		return dto;
	}


	@Override
	public StudentHopeProgramDto insert(StudentHopeProgram studentHopeProgram) {
		//studentHopeProgram.setUseClass(1);
		//studentHopeProgram.setInserted(new Date());
		studentHopeProgram = studentHopeProgramRepository.save(studentHopeProgram);
		studentHopeProgramRepository.refresh(studentHopeProgram);
		/*
		StudentHopeProgramDto dto = new StudentHopeProgramDto(studentHopeProgram.getSeq(), studentHopeProgram.getStudent(),
				studentHopeProgram.getHopeProgram(), studentHopeProgram.getValue(), 
				studentHopeProgram.getNote(), studentHopeProgram.getUseClass(), studentHopeProgram.getInserted(),
				studentHopeProgram.getInsertedId(), studentHopeProgram.getInsertedIp(), studentHopeProgram.getUpdated(),
				studentHopeProgram.getUpdatedId(), studentHopeProgram.getUpdatedIp());
		*/
		StudentHopeProgramDto dto = new StudentHopeProgramDto(studentHopeProgram.getSeq(), studentHopeProgram.getStudent(),
				studentHopeProgram.getHopeProgram(), studentHopeProgram.getValue());
		return dto;
	}

	
	@Override
	public List<StudentHopeProgramDto> insertMultiByStudent(Long studentSeq, List<StudentHopeProgram> studentHopePrograms) {
		
		List<StudentHopeProgramDto> dtoList = new ArrayList<StudentHopeProgramDto>();
		
		studentHopeProgramRepository.delete(studentSeq);
		
		Student student = studentRepository.findBySeq(studentSeq);
		for (StudentHopeProgram studentHopeProgram : studentHopePrograms) {
			
			CommonCode hopeProgram2 = studentHopeProgram.getHopeProgram();
			
			CommonCode hopeProgram = commonCodeRepository.findBySeq(studentHopeProgram.getHopeProgram().getSeq());
			
			if(hopeProgram != null) {
				studentHopeProgram.setStudent(student);
				studentHopeProgram.setHopeProgram(hopeProgram);
				studentHopeProgram.setValue(studentHopeProgram.getValue());
				//studentHopeProgram.setUseClass(1);
				//studentHopeProgram.setInserted(new Date());
				studentHopeProgram = studentHopeProgramRepository.save(studentHopeProgram);
				studentHopeProgramRepository.refresh(studentHopeProgram);
				
				/*
				StudentHopeProgramDto dto = new StudentHopeProgramDto(studentHopeProgram.getSeq(), studentHopeProgram.getStudent(),
						studentHopeProgram.getHopeProgram(), studentHopeProgram.getValue(), 
						studentHopeProgram.getNote(), studentHopeProgram.getUseClass(), studentHopeProgram.getInserted(),
						studentHopeProgram.getInsertedId(), studentHopeProgram.getInsertedIp(), studentHopeProgram.getUpdated(),
						studentHopeProgram.getUpdatedId(), studentHopeProgram.getUpdatedIp());
				*/
				StudentHopeProgramDto dto = new StudentHopeProgramDto(studentHopeProgram.getSeq(), studentHopeProgram.getStudent(),
						studentHopeProgram.getHopeProgram(), studentHopeProgram.getValue());
				dtoList.add(dto);				
			}
		}

		return dtoList;
	}
	

	
	@Override
	public StudentHopeProgramDto update(StudentHopeProgram studentHopeProgram) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		StudentHopeProgram existing = studentHopeProgramRepository.findBySeq(studentHopeProgram.getSeq());
		//existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(studentHopeProgram, existing);
		// dynamic update end
		studentHopeProgram =  studentHopeProgramRepository.save(existing);
		studentHopeProgramRepository.refresh(studentHopeProgram);
		/*
		StudentHopeProgramDto dto = new StudentHopeProgramDto(studentHopeProgram.getSeq(), studentHopeProgram.getStudent(),
				studentHopeProgram.getHopeProgram(), studentHopeProgram.getValue(), 
				studentHopeProgram.getNote(), studentHopeProgram.getUseClass(), studentHopeProgram.getInserted(),
				studentHopeProgram.getInsertedId(), studentHopeProgram.getInsertedIp(), studentHopeProgram.getUpdated(),
				studentHopeProgram.getUpdatedId(), studentHopeProgram.getUpdatedIp());
		*/
		StudentHopeProgramDto dto = new StudentHopeProgramDto(studentHopeProgram.getSeq(), studentHopeProgram.getStudent(),
				studentHopeProgram.getHopeProgram(), studentHopeProgram.getValue());

		return dto;
	}

	@Override
	public StudentHopeProgramDto update(Long seq, StudentHopeProgram studentHopeProgram) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		StudentHopeProgram existing = studentHopeProgramRepository.findBySeq(seq);
		//existing.setUpdated(new Date());
		updateUtil.copyNonNullProperties(studentHopeProgram, existing);
		// dynamic update end
		studentHopeProgram =  studentHopeProgramRepository.save(existing);
		studentHopeProgramRepository.refresh(studentHopeProgram);
		/*
		StudentHopeProgramDto dto = new StudentHopeProgramDto(studentHopeProgram.getSeq(), studentHopeProgram.getStudent(),
				studentHopeProgram.getHopeProgram(), studentHopeProgram.getValue(), 
				studentHopeProgram.getNote(), studentHopeProgram.getUseClass(), studentHopeProgram.getInserted(),
				studentHopeProgram.getInsertedId(), studentHopeProgram.getInsertedIp(), studentHopeProgram.getUpdated(),
				studentHopeProgram.getUpdatedId(), studentHopeProgram.getUpdatedIp());
		*/
		StudentHopeProgramDto dto = new StudentHopeProgramDto(studentHopeProgram.getSeq(), studentHopeProgram.getStudent(),
				studentHopeProgram.getHopeProgram(), studentHopeProgram.getValue());

		return dto;
	}

	@Override
	public void delete(List<Long> seqList) {
		studentHopeProgramRepository.delete(seqList);
	}

}
