package com.chonnam.clu.program.services;

import com.chonnam.clu.file.models.ImageFile;
import com.chonnam.clu.program.dto.ProgramReportImageDto;
import com.chonnam.clu.program.models.ProgramReportImage;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ProgramReportImageService {

    ProgramReportImage insert(ProgramReportImageDto.req images);
    Resource download(Long seq);
    ResponseEntity<?> deleteImageFileBySeq(Long seq);
    boolean delete(Long seq);
    void update(Long seq,MultipartFile multipartFile);
}
