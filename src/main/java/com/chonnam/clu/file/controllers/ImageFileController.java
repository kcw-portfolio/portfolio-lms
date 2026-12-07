package com.chonnam.clu.file.controllers;

import com.chonnam.clu.file.models.ImageFile;
import com.chonnam.clu.file.models.dto.ImageFileDto;
import com.chonnam.clu.file.models.dto.UploadErrorDto;
import com.chonnam.clu.file.services.ImageFileService;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.enums.Auth;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

@RestController
@RequestMapping("/api/images")
public class ImageFileController {
    private static final Logger LOG = LoggerFactory.getLogger(ImageFileController.class);

    @Autowired
    ImageFileService imageFileService;

    @IsAuth(isAuth = Auth.AUTH)
    @PostMapping("/{boardId}")
    public ResponseEntity<?> imageFileSave(@PathVariable("boardId") String boardId, @RequestParam("upload") MultipartFile[] files) {
        ImageFile imageFile = null;
        LOG.debug("image file save.................");
        imageFile = imageFileService.insert(boardId, files);
        ImageFileDto imageFileDto = new ImageFileDto(imageFile.getUploaded(), imageFile.getName(),
                "/api/images/" + imageFile.getSeq(), new UploadErrorDto(imageFile.getError()));
        return new ResponseEntity<Object>(imageFileDto, HttpStatus.OK);
    }

    @GetMapping("/{seq}")
    public ResponseEntity<Resource> downloadRoutingFilebyPath(@PathVariable("seq") Long seq,
                                                              HttpServletRequest request) throws IOException {
        Resource resource = imageFileService.download(seq);
        String contentType = getContentType(request, resource);
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }

    @IsAuth(isAuth = Auth.AUTH)
    @DeleteMapping("/{seq}")
    public ResponseEntity<?> deleteFileByKey(@PathVariable("seq") Long seq) {
        ResponseEntity<?> result = null;
        result = imageFileService.deleteImageFileBySeq(seq);
        return result;
    }

    private String getContentType(HttpServletRequest request, Resource resource) {
        String contentType = null;
        try {
            contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());            
        } catch (Exception ex) {
            LOG.error("Could not determine file type.");
        }
        if (contentType == null) {
            contentType = "application/octet-stream";
        }
        LOG.debug("getFileName : " + resource.getFilename());
        return contentType;
    }
}
