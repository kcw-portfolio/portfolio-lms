package com.chonnam.clu.file.controllers;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.chonnam.clu.file.models.*;
import com.chonnam.clu.file.services.*;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.enums.Auth;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.chonnam.clu.utils.JsonUtil;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/files")
public class FileController {

    private static final Logger LOG = LoggerFactory.getLogger(FileController.class);

    @Autowired
    NoticeFileService noticeFileService;

	@Autowired
	ReportFileService reportFileService;
    
    @Autowired
    ProgramOnlineFileService programOnlineFileService;
    
    @Autowired
    ProgramPlanFileService programPlanFileService;
    
    @Autowired
    PDSPrivateFileService pDSPrivateFileService;
    
    @Autowired
    PDSPublicFileService pDSPublicFileService;
    
    @Autowired
    AwardApplyFileService awardApplyFileService;

    @Autowired
    FileTemporaryService fileTemporaryService;

    @Autowired
    ProgramReportFileService programReportFileService;

	@Autowired
	ProgramChangeFileService programChangeFileService;


    @GetMapping(path = "/{boardId}", produces = "application/json")
    public <T> ResponseEntity<?> findAll(@PathVariable String boardId, @RequestParam Map<String, String> parameters, Pageable pageable, HttpServletRequest request) {
    	LOG.debug("findAll boardId : " + boardId);
        SearchParam searchParam = null;
        SearchParameterSet searchParameterSet = new SearchParameterSet();
        T result = null;
        String message = null;

        try {

            searchParam = searchParameterSet.setParams(parameters, null);
            int page = 0;
            if (searchParam != null && searchParam.getLimit() != null) {
            	page = 1;
            }

            String filter = null;
            
            if (searchParam != null && searchParam.getFilter() != null && !"".equals(searchParam.getFilter())) {
            	filter = searchParam.getFilter();
            }
            
            //String filterJsonString = JsonUtil.getFilterJsonString(result.getBody(), filter == null ? NoticeFile.DEFAULT_FILTER : filter, page);
            
            String filterJsonString ="";
            switch (boardId) {
			case "notices":
				result = (T) noticeFileService.findAll(searchParam, null);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? NoticeFile.DEFAULT_FILTER : filter, page);
				break;
				
			case "pdsprivates":
				result = (T) pDSPrivateFileService.findAll(searchParam, null);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? PDSPrivateFile.DEFAULT_FILTER : filter, page);
				break;
				
			case "pdspublics":
				result = (T) pDSPublicFileService.findAll(searchParam, null);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? PDSPublicFile.DEFAULT_FILTER : filter, page);
				break;

			case "reports":
				result = (T) reportFileService.findAll(searchParam, null);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? ReportFile.DEFAULT_FILTER : filter, page);
				break;

			case "programonlines":
				result = (T) programOnlineFileService.findAll(searchParam, null);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? ProgramOnlineFile.DEFAULT_FILTER : filter, page);
				break;
				
			case "programplans":
				result = (T) programPlanFileService.findAll(searchParam, null);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? ProgramPlanFile.DEFAULT_FILTER : filter, page);
				break;
			case "awardapplies":
				result = (T) awardApplyFileService.findAll(searchParam, null);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? AwardApplyFile.DEFAULT_FILTER : filter, page);
				break;
            case "programreports":
                result = (T) programReportFileService.findAll(searchParam, null);
                filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? ProgramReportFile.DEFAULT_FILTER : filter, page);
                break;
			case "programchanges":
				result = (T) programChangeFileService.findAll(searchParam, null);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? ProgramChangeFile.DEFAULT_FILTER : filter, page);
				break;	
				
				
			default:
				break;
			}

            LOG.info("background : " + filterJsonString);
            return new ResponseEntity<>(filterJsonString, HttpStatus.OK);
            

        } catch (Exception e) {
            e.printStackTrace();
            message = e.getMessage();
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }

    }
    
    @GetMapping(path = "/{boardId}/{boardSeq}", produces = "application/json")
    public <T> ResponseEntity<?> findAll(@PathVariable String boardId, @PathVariable Long boardSeq, @RequestParam Map<String, String> parameters, Pageable pageable, HttpServletRequest request) {
    	LOG.debug("findAll boardId : " + boardId + ", seq : " + boardSeq);
        SearchParam searchParam = null;
        SearchParameterSet searchParameterSet = new SearchParameterSet();
        T result = null;
        String message = null;

        try {

            searchParam = searchParameterSet.setParams(parameters, null);
            int page = 0;
            if (searchParam != null && searchParam.getLimit() != null) {
            	page = 1;
            }

            String filter = null;
            
            if (searchParam != null && searchParam.getFilter() != null && !"".equals(searchParam.getFilter())) {
            	filter = searchParam.getFilter();
            }
            
            //String filterJsonString = JsonUtil.getFilterJsonString(result.getBody(), filter == null ? NoticeFile.DEFAULT_FILTER : filter, page);
            
            String filterJsonString ="";
            switch (boardId) {
			case "notices":
				result = (T) noticeFileService.findAll(searchParam, boardSeq);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? NoticeFile.DEFAULT_FILTER : filter, page);
				break;
				
			case "pdsprivates":
				result = (T) pDSPrivateFileService.findAll(searchParam, boardSeq);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? PDSPrivateFile.DEFAULT_FILTER : filter, page);
				break;
				
			case "pdspublics":
				result = (T) pDSPublicFileService.findAll(searchParam, boardSeq);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? PDSPublicFile.DEFAULT_FILTER : filter, page);
				break;

			case "reports":
				result = (T) reportFileService.findAll(searchParam, boardSeq);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? ReportFile.DEFAULT_FILTER : filter, page);
				break;
				
			case "programonlines":
				result = (T) programOnlineFileService.findAll(searchParam, boardSeq);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? ProgramOnlineFile.DEFAULT_FILTER : filter, page);
				break;
				
			case "programplans":
				result = (T) programPlanFileService.findAll(searchParam, boardSeq);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? ProgramPlanFile.DEFAULT_FILTER : filter, page);
				break;
				
			case "awardapplies":
				result = (T) awardApplyFileService.findAll(searchParam, boardSeq);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? AwardApplyFile.DEFAULT_FILTER : filter, page);
				break;
            case "programreports":
                result = (T) programReportFileService.findAll(searchParam, boardSeq);
                filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? ProgramReportFile.DEFAULT_FILTER : filter, page);
                break;

			case "programchanges":
				result = (T) programChangeFileService.findAll(searchParam,boardSeq);
				filterJsonString = JsonUtil.getFilterJsonString(result, filter == null ? ProgramChangeFile.DEFAULT_FILTER : filter, page);
				break;		

				default:
				break;
			}
            
           
            LOG.info("background : " + filterJsonString);
            return new ResponseEntity<>(filterJsonString, HttpStatus.OK);
            

        } catch (Exception e) {
            e.printStackTrace();
            message = e.getMessage();
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }

    }

    @IsAuth(isAuth = Auth.AUTH)
    @PostMapping("/{boardId}/attach")
    public ResponseEntity<?> attach(@PathVariable String boardId, @RequestParam("file") MultipartFile[] files) {
    	 LOG.debug("attach boardId : " + boardId);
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

    @IsAuth(isAuth = Auth.AUTH)
    @PostMapping("/{boardId}/{boardSeq}")
    public ResponseEntity<?> save(@PathVariable("boardId") String boardId,@PathVariable("boardSeq") Long boardSeq, @RequestBody Map<String, String> map) {
        ResponseEntity<?> file = null;
        LOG.debug("save boardId : " + boardId + ", seq : " + boardSeq);
        try {       	
        	switch (boardId) {
			case "notices":
				file = noticeFileService.transfer(boardSeq, map);				
				break;
				
			case "pdsprivates":
				file = pDSPrivateFileService.transfer(boardSeq, map);				
				break;
				
			case "pdspublics":
				file = pDSPublicFileService.transfer(boardSeq, map);				
				break;

			case "reports":
				file = reportFileService.transfer(boardSeq, map);
				break;
				
			case "programonlines":
				file = programOnlineFileService.transfer(boardSeq, map);				
				break;
				
			case "programplans":
				file = programPlanFileService.transfer(boardSeq, map);				
				break;
				
			case "awardapplies":
				file = awardApplyFileService.transfer(boardSeq, map);				
				break;
            case "programreports":
                file = programReportFileService.transfer(boardSeq, map);
                break;
			case "programchanges":
				file = programChangeFileService.transfer(boardSeq, map);
				break;		
			default:
				break;
			}
			
        	
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
        return file;
    }

    @GetMapping("/{boardId}/keys/{key}")
    public ResponseEntity<Resource> downloadRoutingFilebyPath(@PathVariable("boardId") String boardId,@PathVariable("key") String key,
                                                              HttpServletRequest request) throws IOException {
    	LOG.debug("downloadRoutingFilebyPath boardId : " + boardId + ", key : " + key);
        Resource resource = null;
        switch (boardId) {
		case "notices":
			resource = noticeFileService.download(key, true);				
			break;
			
		case "pdsprivates":
			resource = pDSPrivateFileService.download(key, true);					
			break;
			
		case "pdspublics":
			resource = pDSPublicFileService.download(key, true);					
			break;

		case "reports":
			resource = reportFileService.download(key, true);
			break;
			
		case "programonlines":
			resource = programOnlineFileService.download(key, true);					
			break;
			
		case "programplans":
			resource = programPlanFileService.download(key, true);					
			break;
			
		case "awardapplies":
			resource = awardApplyFileService.download(key, true);					
			break;
        case "programreports":
            resource = programReportFileService.download(key, true);
            break;
		case "programchanges":
			resource = programChangeFileService.download(key,true);
			break;		


		default:
			break;
		}        
        String contentType = getContentType(request, resource);
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }

    @GetMapping("/{boardId}/keys/{key}/download")
    public ResponseEntity<Resource> downloadFilebyPath(@PathVariable("boardId") String boardId,@PathVariable("key") String key, HttpServletRequest request)
            throws IOException {

    	LOG.debug("downloadFilebyPath boardId : " + boardId + ", key : " + key);
        Resource resource = null;
        
        switch (boardId) {
		case "notices":
			resource = noticeFileService.download(key, false);			
			break;

		case "pdsprivates":
			resource = pDSPrivateFileService.download(key, false);					
			break;
			
		case "pdspublics":
			resource = pDSPublicFileService.download(key, false);					
			break;

		case "reports":
			resource = reportFileService.download(key, false);
			break;

		case "programonlines":
			resource = programOnlineFileService.download(key, false);					
			break;
			
		case "programplans":
			resource = programPlanFileService.download(key, false);					
			break;

		case "awardapplies":
			resource = awardApplyFileService.download(key, false);					
			break;
        case "programreports":
            resource = programReportFileService.download(key, false);
            break;
		case "programchanges":
			resource = programChangeFileService.download(key, false);
			break;		
			
		default:
			break;
		}
        
        String contentType = getContentType(request, resource);
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + URLEncoder.encode(resource.getFilename(), "UTF-8") + "\"")
                .body(resource);
    }

    @IsAuth(isAuth = Auth.AUTH)
    @DeleteMapping("/{boardId}/keys/{key}")
    public ResponseEntity<?> deleteFileByKey(@PathVariable("boardId") String boardId, @PathVariable("key") String key) {
    	LOG.debug("deleteFileByKey boardId : " + boardId + ", key : " + key);
        ResponseEntity<?> result = null;
        if (key == null || "".equals(key)) {
            return new ResponseEntity<>("INVALID PARAMETER", HttpStatus.NOT_FOUND);
        } else {
        	
        	switch (boardId) {
    		case "notices":
    			result = noticeFileService.deleteFileByKey(key);		
    			break;
    			
    		case "pdsprivates":
    			result = pDSPrivateFileService.deleteFileByKey(key);			
    			break;
    			
    		case "pdspublics":
    			result = pDSPublicFileService.deleteFileByKey(key);					
    			break;

			case "reports":
				result = reportFileService.deleteFileByKey(key);
				break;
    			
    		case "programonlines":
    			result = programOnlineFileService.deleteFileByKey(key);				
    			break;
    			
    		case "programplans":
    			result = programPlanFileService.deleteFileByKey(key);				
    			break;
    			
    		case "awardapplies":
    			result = awardApplyFileService.deleteFileByKey(key);				
    			break;
            case "programreports":
                result = programReportFileService.deleteFileByKey(key);
                break;

			case "programchanges":
				result = programChangeFileService.deleteFileByKey(key);
				break;		
				
    		default:
    			break;
    		}
        	
            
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

}
