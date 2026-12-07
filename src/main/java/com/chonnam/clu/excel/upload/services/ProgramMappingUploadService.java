package com.chonnam.clu.excel.upload.services;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.chonnam.clu.excel.upload.dto.ProgramMappingUploadDto;
import com.chonnam.clu.excel.upload.models.ProgramMappingUpload;
import com.chonnam.clu.utils.SearchParam;

public interface ProgramMappingUploadService {
	
	public ResponseEntity<?> uploadExcelFile(MultipartFile file);
	public ProgramMappingUploadDto insert(ProgramMappingUpload programMappingUpload);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public ProgramMappingUploadDto getOneBySeq(Long seq);
	public ProgramMappingUploadDto findByNewProgramCode(String newProgramCode);
//	public ProgramMappingDto getOneById(String id);
	public ProgramMappingUploadDto update(ProgramMappingUpload programMappingUpload);
//	public ProgramMappingDto update(String id, ProgramMapping programMapping);
	public void delete(List<Long> seqList);

}
