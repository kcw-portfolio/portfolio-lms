package com.chonnam.clu.excel.controllers;

import java.util.Iterator;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.chonnam.clu.config.FilePathProperties;
import com.chonnam.clu.excel.upload.dto.ProgramMappingUploadDto;
import com.chonnam.clu.excel.upload.dto.ProgramUploadDto;
import com.chonnam.clu.excel.upload.services.ProgramApplyUploadService;
import com.chonnam.clu.excel.upload.services.ProgramMappingUploadService;
import com.chonnam.clu.excel.upload.services.ProgramUploadService;
import com.chonnam.clu.excel.upload.services.StudentUploadService;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.enums.Auth;


@RestController
@RequestMapping("/api/excel/upload")
public class ExcelUplodController {

	private final Logger LOG = LogManager.getLogger(ExcelUplodController.class);
	
	//final String STUDENT_UPLOAD_LOGLIST_FILE = "학생등록오류목록";
	
//	@Autowired
//	private ApplicationProperty applicationProperty;
	
//	@Autowired
//	StudentUploadLogService studentUploadLogService;
	
	@Autowired
	ProgramMappingUploadService programMappingUploadService;
	
	@Autowired
	StudentUploadService studentUploadService;
	
	@Autowired
	ProgramUploadService programUploadService;
	
	@Autowired
	ProgramApplyUploadService programApplyUploadService;
	
	@IsAuth(isAuth = Auth.AUTH)
	@ResponseBody
	@PostMapping("/programmappings")
    public ResponseEntity<?> excelUploadProgramMapping(MultipartHttpServletRequest request)  throws Exception{
		LOG.info(" programMapping Excel Upload Start >>>>>>>>>>>>>>>>>>>>>>>> ");
		MultipartFile file = null;
        Iterator<String> iterator = request.getFileNames();
        if(iterator.hasNext()) {
            file = request.getFile(iterator.next());
        }
        ResponseEntity<?> rtnResponseEntity  =  programMappingUploadService.uploadExcelFile(file);
        return rtnResponseEntity;
    }
	
	@IsAuth(isAuth = Auth.AUTH)
	@ResponseBody
	@PostMapping("/students/annuals/{annualSeq}")
    public ResponseEntity<?> excelUploadStedent(MultipartHttpServletRequest request, @PathVariable Long annualSeq)  throws Exception{

		LOG.info(" Student Excel Upload Start [" + annualSeq + " 차년도] >>>>>>>>>>>>>>>>>>>>>>>> ");
		MultipartFile file = null;
        Iterator<String> iterator = request.getFileNames();
        if(iterator.hasNext()) {
            file = request.getFile(iterator.next());
        }
        ResponseEntity<?> rtnResponseEntity  = studentUploadService.uploadExcelFile(file, annualSeq);
        return rtnResponseEntity;
        
    }
	
	@IsAuth(isAuth = Auth.AUTH)
	@ResponseBody
	@PostMapping("/programs/annuals/{annualSeq}")
    public ResponseEntity<?> excelUploadProgram(MultipartHttpServletRequest request, @PathVariable Long annualSeq)  throws Exception{

		LOG.info(" Program Excel Upload Start [" + annualSeq + " 차년도] >>>>>>>>>>>>>>>>>>>>>>>> ");
		MultipartFile file = null;
        Iterator<String> iterator = request.getFileNames();
        if(iterator.hasNext()) {
            file = request.getFile(iterator.next());
        }
        ResponseEntity<?> rtnResponseEntity  =  programUploadService.uploadExcelFile(file, annualSeq);
        return rtnResponseEntity;
    }
	
	//프로그램 학생 신청 정보
	@IsAuth(isAuth = Auth.AUTH)
	@ResponseBody
	@PostMapping("/programapplies")
    public ResponseEntity<?> excelUploadProgramApply(MultipartHttpServletRequest request)  throws Exception{

		LOG.info(" ProgramApply Excel Upload Start >>>>>>>>>>>>>>>>>>>>>>>> ");
		MultipartFile file = null;
        Iterator<String> iterator = request.getFileNames();
        if(iterator.hasNext()) {
            file = request.getFile(iterator.next());
        }
        //List<ProgramApplyUploadDto> list = programApplyUploadService.uploadExcelFile(file);
        ResponseEntity<?> rtnResponseEntity  = programApplyUploadService.uploadExcelFile(file);
        return rtnResponseEntity;
    }
}
