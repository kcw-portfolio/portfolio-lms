package com.chonnam.clu.file.services;

import com.chonnam.clu.file.models.ImageFile;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import javax.ws.rs.core.Response;

public interface ImageFileService {
    ImageFile insert(String boardId, MultipartFile[] files);
    Resource download(Long seq);
    ResponseEntity<?> deleteImageFileBySeq(Long seq);
}
