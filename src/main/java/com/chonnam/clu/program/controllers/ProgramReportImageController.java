package com.chonnam.clu.program.controllers;

import com.chonnam.clu.program.dto.ProgramReportImageDto;
import com.chonnam.clu.program.models.ProgramReportImage;
import com.chonnam.clu.program.services.ProgramReportImageService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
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
import java.util.List;

@RequestMapping("/api/programreport/images")
@RestController
public class ProgramReportImageController {


    @Autowired
    private ProgramReportImageService programReportImageService;

    private static Logger LOG = LogManager.getLogger(ProgramReportImageController.class);

    @RequestMapping(method = RequestMethod.POST)
    @ResponseStatus(value = HttpStatus.OK)
    public ProgramReportImage save(ProgramReportImageDto.req fileInfo){
        LOG.info("start to file upload");
        return programReportImageService.insert(fileInfo);
    };


    @RequestMapping(method = RequestMethod.GET,value = "/{seq}")
    public ResponseEntity<Resource> downloadRoutingFilebyPath(@PathVariable("seq") Long seq,
                                                              HttpServletRequest request) throws IOException {
        Resource resource = programReportImageService.download(seq);
        String contentType = getContentType(request, resource);
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }

    @RequestMapping(method=RequestMethod.PUT,value="/{seq}")
    public ProgramReportImage update(@RequestParam("file1") MultipartFile multipartFile,@PathVariable final Long seq){
//
        return null;
    }




    private String getContentType(HttpServletRequest request, Resource resource) {
        String contentType = null;
        try {
            contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
            LOG.info("contentType : " + contentType);
        } catch (Exception ex) {
            LOG.info("Could not determine file type.");
        }
        if (contentType == null) {
            contentType = "application/octet-stream";
        }
        LOG.debug("getFileName : " + resource.getFilename());
        return contentType;
    }

    @RequestMapping(method = RequestMethod.DELETE,value="/{seq}")
    @ResponseStatus(value = HttpStatus.OK)
    public boolean delete(@PathVariable final Long seq){
        return programReportImageService.delete(seq);
    }

}
