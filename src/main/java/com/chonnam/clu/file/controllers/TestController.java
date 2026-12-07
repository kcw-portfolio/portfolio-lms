package com.chonnam.clu.file.controllers;

import com.chonnam.clu.file.models.FileTemporary;
import com.chonnam.clu.file.models.ImageFile;
import com.chonnam.clu.file.models.NoticeFile;
import com.chonnam.clu.file.services.FileTemporaryService;
import com.chonnam.clu.file.services.ImageFileService;
import com.chonnam.clu.file.services.NoticeFileService;
import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.utils.JsonUtil;
import com.chonnam.clu.utils.Login;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
//@RequestMapping("/api/test/boards")
public class TestController {

    private static final Logger LOG = LoggerFactory.getLogger(TestController.class);

    @Autowired
    NoticeFileService noticeFileService;
    @Autowired
    FileTemporaryService fileTemporaryService;

    @GetMapping(path = "/files", produces = "application/json")
    public <T> ResponseEntity<?> findAll(@RequestParam Map<String, String> parameters, Pageable pageable, HttpServletRequest request) {

        SearchParam searchParam = null;
        SearchParameterSet searchParameterSet = new SearchParameterSet();
        //ResponseEntity<?> result = null;
        T result = null;
        String message = null;

        try {

            searchParam = searchParameterSet.setParams(parameters, null);
            result = (T) noticeFileService.findAll(searchParam, null);

        } catch (Exception e) {
            e.printStackTrace();
            message = e.getMessage();
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }

        int page = 0;
        if (searchParam != null && searchParam.getLimit() != null) {
            page = 1;
        }

        String filter = null;

        if (searchParam != null && searchParam.getFilter() != null && !"".equals(searchParam.getFilter())) {
            filter = searchParam.getFilter();
        }
        String filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? NoticeFile.DEFAULT_FILTER : filter, page);
        LOG.info("background : " + filterJsonString);
        return new ResponseEntity<>(filterJsonString, HttpStatus.OK);
    }

    @PostMapping("/{boardId}/attach")
    public ResponseEntity<?> attach(@PathVariable String boardId, @RequestParam("file") MultipartFile[] files) {

        Map<String, String> result = new HashMap<>();
        List<FileTemporary> fileTemporary = null;
        if (boardId == null || "".equals(boardId)) {
            return new ResponseEntity<>("null", HttpStatus.NOT_FOUND);
        }
        LOG.debug("attach.................");

        fileTemporary = fileTemporaryService.insert(boardId, files);
        for (FileTemporary fileTemporary2 : fileTemporary) {
            result.put(fileTemporary2.getParamName(), fileTemporary2.getKey());
        }
        return new ResponseEntity<Object>(result, HttpStatus.OK);
    }


    @PostMapping("/notice/{noticeSeq}/files")
    public ResponseEntity<?> save(@PathVariable("noticeSeq") Long boardSeq, @RequestBody Map<String, String> map) {
        ResponseEntity<?> file = null;
        try {
            file = noticeFileService.transfer(boardSeq, map);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
        return file;
    }

    @GetMapping("/files/{key}")
    public ResponseEntity<Resource> downloadRoutingFilebyPath(@PathVariable("key") String key,
                                                              HttpServletRequest request) throws IOException {
        LOG.debug("key : " + key);
        Resource resource = noticeFileService.download(key, true);
        String contentType = getContentType(request, resource);
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }

    @GetMapping("/files/{key}/download")
    public ResponseEntity<Resource> downloadFilebyPath(@PathVariable("key") String key, HttpServletRequest request)
            throws IOException {
        LOG.debug("key : " + key);
        Resource resource = noticeFileService.download(key, false);
        String contentType = getContentType(request, resource);
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + URLEncoder.encode(resource.getFilename(), "UTF-8") + "\"")
                .body(resource);
    }

    @DeleteMapping("/files/{key}")
    public ResponseEntity<?> deleteFileByKey(@PathVariable("key") String key) {
        ResponseEntity<?> result = null;
        if (key == null || "".equals(key)) {
            return new ResponseEntity<>("INVALID PARAMETER", HttpStatus.NOT_FOUND);
        } else {
            result = noticeFileService.deleteFileByKey(key);
        }
        return result;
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

    @GetMapping("budget/{type}/{index}/download")
    public ResponseEntity<Resource> downloadFile(@PathVariable("type") String type,@PathVariable("index")Long index,HttpServletRequest request) throws MalformedURLException, UnsupportedEncodingException {

        String budget1 ="c:"+File.separator+"excel"+File.separator+"예산 내역 대학교.xlsx";
        String budget1All ="c:"+File.separator+"excel"+File.separator+"예산 내역 대학교_All.xlsx";
        String budget2 = "c:"+File.separator+"excel"+File.separator+"프로그램 비목.xlsx";
        String budget2All="c:"+File.separator+"excel+"+File.separator+"프로그램비목_All.xlsx";


        Resource resource=null;
        Path path = null;;

        if(type.equals("budget1")){

            if(index==-1){
                //down all
                path = Paths.get(budget1All);
            }else{
                //다운 전대
                path = Paths.get(budget1);
            }
        }else{
            if(index==-1){
                //다운 올
                path = Paths.get(budget2All);
            }else{
                //다운 전대
                path = Paths.get(budget2);
            }
        }

        resource = new UrlResource(path.toUri());
        LOG.info("path: "+path.toAbsolutePath().toString());
        File file = new File(path.toAbsolutePath().toString());
        String mimeType = URLConnection.guessContentTypeFromName(file.getName());
        if (mimeType == null) {
            mimeType = "application/octet-stream";
        }
        HttpHeaders headers = new HttpHeaders();
//        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() +"xlsx" + "\"");
//        headers.setCacheControl("no-cache");
//        headers.setContentType(MediaType.parseMediaType(mimeType));
//        ResponseEntity<Resource> result = new ResponseEntity<>(resource, headers, HttpStatus.OK);


        String contentType = getContentType(request, resource);
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(mimeType))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + URLEncoder.encode(resource.getFilename(), "UTF-8") + "\"")
                .body(resource);

//        return result;

    }


}
