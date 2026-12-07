package com.chonnam.clu.program.services;

import java.util.List;
import java.util.Map;

import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;

import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.utils.SearchParam;

public interface StudentService {
	
	public StudentDto insert(Student student);
	public <T> T findAll(SearchParam searchParam,Map<String, String> parameters);
	public Boolean checkLogin(String id, String password);
	public StudentDto getOneBySeq(Long seq);
	public StudentDto getOneById(String id);
	public Resource excelPrint(Long seq);//
	public SXSSFWorkbook excelFileDownloadProcess(List<StudentDto> list); 
	public StudentDto chekcStudentInfo(String name, String phone, String email);
	public Boolean existsIfId(String id);
	public Boolean checkUserCertificationById(String id);
	public ResponseEntity<?> updateCertification(List<Long> seqList, Staff staff, Integer certificationStatus);
	public StudentDto update(Student student);
	public StudentDto update(String id, Student student);
	public StudentDto updates(Long seq, Student student);
	public ResponseEntity<?> updateOnlineCancel(Long seq, Long programSeq);
	public List<String> checkDeletable(List<Long> seqList);
	public void delete(List<Long> seqList);
	public Integer deleteForce(List<Long> seqList);
	public boolean checkUserPassword(StudentDto studentDto,String password);
	public boolean updateUserPassword(StudentDto studentDto,String password);
	public String findByNameAndEmail(String name,String email);
	public Student findByEmailAndNameAndPhone(Map<String,String> userInfo);
	public Student updatePassword(Student student);
	public StudentDto changeAgreementStatus(Long seq);
	public List<StudentDto> findByStudentSeqList(List<Long> seqList);
	public boolean checkUseClass(String id);
	
	
}
