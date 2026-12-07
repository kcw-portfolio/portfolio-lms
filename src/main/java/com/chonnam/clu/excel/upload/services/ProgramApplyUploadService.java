package com.chonnam.clu.excel.upload.services;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.chonnam.clu.excel.upload.dto.ProgramApplyUploadDto;
import com.chonnam.clu.excel.upload.models.ProgramApplyUpload;
import com.chonnam.clu.utils.SearchParam;

public interface ProgramApplyUploadService {
	public ResponseEntity<?> uploadExcelFile(MultipartFile file);
	public ProgramApplyUploadDto insert(ProgramApplyUpload programApplyUpload);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public ProgramApplyUploadDto getOneBySeq(Long seq);
//	public ProgramApplyUploadDto getOneById(String id);
	public ProgramApplyUploadDto update(ProgramApplyUpload programApplyUpload);
//	public ProgramApplyUploadDto update(String id, ProgramApplyUpload programApplyUpload);
	public void delete(List<Long> seqList);

}
