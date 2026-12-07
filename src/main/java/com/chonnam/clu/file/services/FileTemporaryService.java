package com.chonnam.clu.file.services;

import com.chonnam.clu.file.models.FileTemporary;
import org.springframework.web.multipart.MultipartFile;
import javax.ws.rs.core.Response;

import java.util.List;

public interface FileTemporaryService {
    List<FileTemporary> insert(String boardId, MultipartFile[] files);
    FileTemporary getFileTemporaryOne(/* long seq, */String key);
    Response deleteTempFileByKey(String key);
}
