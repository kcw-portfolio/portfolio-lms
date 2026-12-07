package com.chonnam.clu.excel.upload.services;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.chonnam.clu.excel.upload.dto.ProgramMappingUploadLogDto;
import com.chonnam.clu.excel.upload.models.ProgramMappingUploadLog;
import com.chonnam.clu.utils.SearchParam;

public interface ProgramMappingUploadLogService {
	public ProgramMappingUploadLogDto insert(ProgramMappingUploadLog programMappingUploadLog);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public ProgramMappingUploadLogDto getOneBySeq(Long seq);
	public ProgramMappingUploadLogDto update(ProgramMappingUploadLog programMappingUploadLog);
	public void delete(List<Long> seqList);

}
