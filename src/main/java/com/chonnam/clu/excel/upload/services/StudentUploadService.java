package com.chonnam.clu.excel.upload.services;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.chonnam.clu.excel.upload.dto.StudentUploadDto;
import com.chonnam.clu.excel.upload.models.StudentUpload;
import com.chonnam.clu.utils.SearchParam;

public interface StudentUploadService {
	public ResponseEntity<?> uploadExcelFile(MultipartFile file, Long annualSeq);
	public StudentUploadDto insert(StudentUpload studentUpload);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public StudentUploadDto getOneBySeq(Long seq);
	public StudentUploadDto getOneById(String id);
	public StudentUploadDto getOneByEmail(String email);
	public StudentUploadDto update(StudentUpload studentUpload);
	public void delete(List<Long> seqList);

}
