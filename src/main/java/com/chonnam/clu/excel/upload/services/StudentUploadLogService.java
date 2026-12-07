package com.chonnam.clu.excel.upload.services;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.chonnam.clu.excel.upload.dto.StudentUploadLogDto;
import com.chonnam.clu.excel.upload.models.StudentUploadLog;
import com.chonnam.clu.utils.SearchParam;

public interface StudentUploadLogService {
	public StudentUploadLogDto insert(StudentUploadLog studentUploadLog);
	public <T> T findAll(SearchParam searchParam,Map<String, String> parameters);
	public StudentUploadLogDto getOneBySeq(Long seq);
	public StudentUploadLogDto update(StudentUploadLog studentUploadLog);
	public void delete(List<Long> seqList);

}
