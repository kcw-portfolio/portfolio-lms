package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import com.chonnam.clu.program.dto.StudentHopeProgramDto;
import com.chonnam.clu.program.models.StudentHopeProgram;
import com.chonnam.clu.utils.SearchParam;

public interface StudentHopeProgramService {
	
	public StudentHopeProgramDto insert(StudentHopeProgram studentHopeProgram);
	public List<StudentHopeProgramDto> insertMultiByStudent(Long studentSeq, List<StudentHopeProgram> studentHopePrograms);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public List<StudentHopeProgramDto> findAllByStudentSeq(Long studentSeq);
	public StudentHopeProgramDto getOneBySeq(Long seq);
	public StudentHopeProgramDto update(StudentHopeProgram studentHopeProgram);
	public StudentHopeProgramDto update(Long seq, StudentHopeProgram studentHopeProgram);
	public void delete(List<Long> seqList);

}
