package com.chonnam.clu.excel.upload.services;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.chonnam.clu.excel.upload.dto.ProgramUploadDto;
import com.chonnam.clu.excel.upload.models.ProgramUpload;
import com.chonnam.clu.utils.SearchParam;

public interface ProgramUploadService {
	
	public ResponseEntity<?> uploadExcelFile(MultipartFile file, Long annualSeq);
	public ProgramUploadDto insert(ProgramUpload programUpload);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public ProgramUploadDto getOneBySeq(Long seq);
//	public ProgramUploadDto getOneById(String id);
	public ProgramUploadDto update(ProgramUpload programUpload);
//	public ProgramUploadDto update(String id, ProgramUpload programUpload);
	public void delete(List<Long> seqList);

}
