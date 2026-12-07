package com.chonnam.clu.file.services;

import com.chonnam.clu.file.models.FileAuditable;
import com.chonnam.clu.utils.SearchParam;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

public interface FileAuditableService<T extends FileAuditable> {
    public ResponseEntity<?> transfer(Long boardSeq, Map<String, String> map);
    public ResponseEntity<?> getTransFileOne(Long boardSeq, String key);
    public T getFileOne(String key);
    public <U> U findAll(SearchParam searchParam, Long boardSeq);
    public Resource download(String key, Boolean routing) throws IOException;
    public boolean fileExist(String key);
    public ResponseEntity<?> deleteFileByKey(String key);
}
