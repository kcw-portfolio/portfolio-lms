package com.chonnam.clu.excel.upload.services;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.chonnam.clu.excel.upload.dto.ProgramUploadLogDto;
import com.chonnam.clu.excel.upload.models.ProgramUploadLog;
import com.chonnam.clu.utils.SearchParam;

public interface ProgramUploadLogService {
	public ProgramUploadLogDto insert(ProgramUploadLog programUploadLog);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public ProgramUploadLogDto getOneBySeq(Long seq);
	public ProgramUploadLogDto update(ProgramUploadLog programUploadLog);
	public void delete(List<Long> seqList);

}
