package com.chonnam.clu.excel.upload.services;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.chonnam.clu.excel.upload.dto.ProgramApplyUploadLogDto;
import com.chonnam.clu.excel.upload.models.ProgramApplyUploadLog;
import com.chonnam.clu.utils.SearchParam;

public interface ProgramApplyUploadLogService {
	public ProgramApplyUploadLogDto insert(ProgramApplyUploadLog programApplyUploadLog);
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters);
	public ProgramApplyUploadLogDto getOneBySeq(Long seq);
	public ProgramApplyUploadLogDto update(ProgramApplyUploadLog programApplyUploadLog);
	public void delete(List<Long> seqList);

}
