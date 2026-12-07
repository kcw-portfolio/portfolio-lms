package com.chonnam.clu.excel.controllers;

import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.chonnam.clu.program.dto.*;
import com.chonnam.clu.program.repositories.AwardApplyDetailRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.simple.parser.JSONParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.chonnam.clu.budget.repositories.BudgetRepository;
import com.chonnam.clu.config.FilePathProperties;
import com.chonnam.clu.excel.constant.ExcelConstant;
import com.chonnam.clu.excel.download.awardapplies.AwardApplyExcelMake;
import com.chonnam.clu.excel.download.budgets.BudgetExcelMake;
import com.chonnam.clu.excel.download.commoncode.CommonCodeExcelMake;
import com.chonnam.clu.excel.download.programs.ProgramExcelMake;
import com.chonnam.clu.excel.download.programs.ProgramReportExcelMake;
import com.chonnam.clu.excel.download.staffs.StaffExcelMake;
import com.chonnam.clu.excel.download.upload.ExcelUploadExcelMake;
import com.chonnam.clu.excel.upload.dto.ProgramApplyUploadLogDto;
import com.chonnam.clu.excel.upload.dto.ProgramMappingUploadLogDto;
import com.chonnam.clu.excel.upload.dto.ProgramUploadLogDto;
import com.chonnam.clu.excel.upload.dto.StudentUploadLogDto;
import com.chonnam.clu.excel.upload.services.ProgramApplyUploadLogService;
import com.chonnam.clu.excel.upload.services.ProgramMappingUploadLogService;
import com.chonnam.clu.excel.upload.services.ProgramUploadLogService;
import com.chonnam.clu.excel.upload.services.StudentUploadLogService;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.AwardApply;
import com.chonnam.clu.program.models.AwardApplyDetail;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramReport;
import com.chonnam.clu.program.models.ReportType;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.StaffContact;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.models.views.ProgramAllSummaryView;
import com.chonnam.clu.program.models.views.ProgramAwardSummaryView;
import com.chonnam.clu.program.models.views.ProgramReportAwardSummaryView;
import com.chonnam.clu.program.repositories.AwardApplyRepository;
import com.chonnam.clu.program.services.AwardApplyService;
import com.chonnam.clu.program.services.CommonCodeService;
import com.chonnam.clu.program.services.CompleteReportService;
import com.chonnam.clu.program.services.ProgramAllSummaryViewService;
import com.chonnam.clu.program.services.ProgramAwardSummaryViewService;
import com.chonnam.clu.program.services.ProgramReportAwardSummaryViewService;
import com.chonnam.clu.program.services.ProgramService;
import com.chonnam.clu.program.services.ProgramIndivisualViewService;
import com.chonnam.clu.program.services.ProgressReportService;
import com.chonnam.clu.program.services.StaffContactService;
import com.chonnam.clu.program.services.StaffService;
import com.chonnam.clu.program.services.StudentService;
import com.chonnam.clu.program.views.dto.ProgramAllSummaryViewDto;
import com.chonnam.clu.program.views.dto.ProgramAwardSummaryViewDto;
import com.chonnam.clu.program.views.dto.ProgramReportAwardSummaryViewDto;
import com.chonnam.clu.program.views.dto.ProgramViewDto;
import com.chonnam.clu.utils.JsonUtil;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/excel/download")
public class ExcelDownloadController {

	private final Logger LOG = LogManager.getLogger(ExcelDownloadController.class);

	final String AWARDAPPLY_LIST_FILE = "장학금신청목록";
	final String AWARDAPPLY_STUDENT_LIST_FILE = "장학금수혜자목록";
	final String AWARDAPPLY_BY_PROGRAM_STUDENT_LIST_FILE = "프로그램별장학금수혜자목록";
	final String STUDENT_LIST_FILE = "학생목록";
	final String PROGRAM_LIST_FILE = "프로그램목록";
	
	final String STAFF_CONTACT_LIST_FILE = "연락망목록";
	
	final String STUDENT_UPLOAD_LOGLIST_FILE = "학생등록오류목록";
	final String PROGRAM_MAPPING_LOGLIST_FILE = "프로그램매핑등록오류목록";
	final String PROGRAM_LOGLIST_FILE = "프로그램등록오류목록";
	final String PROGRAM_APPLY_LOGLIST_FILE = "프로그램이수등록오류목록";
	final String UPLOAD_LOGLIST_FILE = "등록오류목록";
	final String BUDGET_PROGRAM_LIST_FILE = "예산_프로그램별";
	final String BUDGET_UNIVERSITY_LIST_FILE = "예산_대학별_프로그램비목별";
	final String BUDGET_COURSE_LIST_FILE = "예산_대학별_트랙별_프로그램비목별";
	final String REPORT_LIST_FILE="프로그램 보고서 목록";
	
	
	final String PROGRAM_VIEW_BUDGET_LIST_FILE="프로그램 총괄관리 목록(예산)";
	final String PROGRAM_VIEW_PROGRAM_LIST_FILE="프로그램 총괄관리 목록(프로그램)";
	final String PROGRAM_VIEW_RECEIPT_LIST_FILE="프로그램 총괄관리 목록(접수)";
	final String PROGRAM_VIEW_SUMMARY_LIST_FILE="프로그램 총괄관리 목록(합계)";
	final String PROGRAM_VIEW_INDIVISUAL_LIST_FILE="프로그램 총괄관리 목록(개별)";
	
	final String PROGRAM_REPORT_PROGRESS_LIST_FILE="프로그램 중간 보고서 목록";
	final String PROGRAM_REPORT_COMPLETE_LIST_FILE="프로그램 최종 보고서 목록";
	
	final String COMMON_CODE_LIST_FILE="통합 코드 목록";
	
	final String STAFF_LIST_FILE="관리자 회원 목록";
	
	@Autowired
	private FilePathProperties propFilePath;
	
	@Autowired
	StudentUploadLogService studentUploadLogService;
	@Autowired
	StaffService staffService;
	@Autowired
	StaffContactService staffContactService;
	@Autowired
	ProgramMappingUploadLogService programMappingUploadLogService;
	@Autowired
	ProgramUploadLogService programUploadLogService;
	@Autowired
	ProgramApplyUploadLogService programApplyUploadLogService;
	@Autowired
	ProgramService programService;
	@Autowired
	StudentService studentService;
	@Autowired
	AwardApplyService awardApplyService;

    @Autowired
    BudgetRepository budgetRepository;
    
    @Autowired
    AwardApplyRepository awardApplyRepository;

	@Autowired
	AwardApplyDetailRepository awardApplyDetailRepository;
    
    @Autowired
	ProgramAwardSummaryViewService programAwardSummaryViewService;
    
    @Autowired
	ProgramReportAwardSummaryViewService programReportAwardSummaryViewService;
    
    @Autowired
	ProgramAllSummaryViewService programAllSummaryViewService;
    
    @Autowired
 	ProgramIndivisualViewService programIndivisualViewService;
    
	/* 중간보고서 */
	@Autowired
	private ProgressReportService progressReportService;
	
    /* 최종보고서 */
    @Autowired
    private CompleteReportService completeReportService;
    
	@Autowired
	CommonCodeService commonCodeService;
    
    // 프로그램 중간 보고서 목록 - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/programreports/progress", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findAllProgressReportDownload(HttpServletRequest request, @RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {
			searchParam = searchParameterSet.setParams(parameters, null, ProgramReport.DEFAULT_ORDER_STRING);
 			
 			ReportType type = ProgramReport.progressReportTypeInstance();
 			
 			t = progressReportService.findAll(searchParam, parameters); 			
 			List<ProgramReportDto> programReportDtoList = (List<ProgramReportDto>) t;
 			
 			ProgramReportExcelMake programReportExcelMake = new ProgramReportExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + PROGRAM_REPORT_PROGRESS_LIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = programReportExcelMake.downloadExcelMakingProgramProgressReportList(request, programReportDtoList,filePath);
			return result;

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

    
    // 프로그램 최종 보고서 목록 - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/programreports/complete", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findAllCompleteReportDownload(HttpServletRequest request, @RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {
			searchParam = searchParameterSet.setParams(parameters, null, ProgramReport.DEFAULT_ORDER_STRING);
   			
   			ReportType type = ProgramReport.completeReportTypeInstance();
 			t = completeReportService.findAll(searchParam, parameters);
 			List<ProgramReportDto> programReportDtoList = (List<ProgramReportDto>) t;
 			
			ProgramReportExcelMake programReportExcelMake = new ProgramReportExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + PROGRAM_REPORT_COMPLETE_LIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = programReportExcelMake.downloadExcelMakingProgramCompleteReportList(request, programReportDtoList,filePath);
			return result;

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

    
	// 장학금 신청 목록 - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/awardapplies/simple", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findAllAwardApplyDownload(HttpServletRequest request, @RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {
			searchParam = searchParameterSet.setParams(parameters, null);
			t = awardApplyService.findAll(searchParam, parameters);

			int paging = 0;

			String filter = null;
			if (searchParam != null && searchParam.getFilter() != null && !"".equals(searchParam.getFilter())) {
				filter = searchParam.getFilter();
			}
			String filterJsonString = JsonUtil.getFilterJsonString(t,filter==null ? AwardApply.DEFAULT_FILTER : filter, paging);

			JSONParser parser = new JSONParser();
			Object obj = parser.parse(filterJsonString);
			List<AwardApplyDto> awardApplyDtoList = (List<AwardApplyDto>) t;

			AwardApplyExcelMake awardApplyExcelMake = new AwardApplyExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + AWARDAPPLY_LIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = awardApplyExcelMake.downloadExcelMakingAwardApplyList(request, awardApplyDtoList,filePath);
			return result;


		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// 장학금 수혜자 목록 - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/awardapplydetails/awardapplies/{awardappliySeq}", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findAllAwardApplyStudentDownload(HttpServletRequest request, @RequestParam Map<String, String> parameters, Pageable pageable, @PathVariable Long awardappliySeq) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {
			searchParam = searchParameterSet.setParams(parameters, null);
			AwardApply awardApply = awardApplyRepository.findBySeq(awardappliySeq);
			if(awardApply == null || awardApply.getAwardApplyDetails() == null) {
				return new ResponseEntity<>("장학금 신청정보나 장학금 수혜자 목록이 없습니다.", HttpStatus.INTERNAL_SERVER_ERROR);
			}			
			AwardApplyExcelMake awardApplyExcelMake = new AwardApplyExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + AWARDAPPLY_STUDENT_LIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = awardApplyExcelMake.downloadExcelMakingAwardApplyStudentList(request, awardApply,filePath);
			return result;

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// 장학금 수혜자 목록(프로그램별) - 엑셀 다운로드
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/awardapplydetails/programs/{programSeq}", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findAllAwardApplyByProgramStudentDownload(HttpServletRequest request, @RequestParam Map<String, String> parameters, Pageable pageable, @PathVariable Long programSeq) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, AwardApplyDetail.DEFAULT_ORDER_STRING);
			List<AwardApplyDetailDto> awardApplyDetailDtoList = awardApplyDetailRepository.findAll(programSeq, null, searchParam, parameters);	//0:NonStudentMode
			if(awardApplyDetailDtoList == null || awardApplyDetailDtoList.size() <=0) {
				return new ResponseEntity<>("장학금 신청 정보나 장학금 수혜자 목록이 없습니다.", HttpStatus.INTERNAL_SERVER_ERROR);
			}
			AwardApplyExcelMake awardApplyExcelMake = new AwardApplyExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + AWARDAPPLY_BY_PROGRAM_STUDENT_LIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = awardApplyExcelMake.downloadExcelMakingAwardApplyByProgramStudentList(request, awardApplyDetailDtoList,filePath);
			return result;

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// 프로그램 목록 - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/programs/simple", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findAllProgramDownload(HttpServletRequest request,@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, Program.DEFAULT_ORDER_STRING);
			t = programService.findAll(searchParam, parameters);

			int paging = 0;

			String filter = null;
			if (searchParam != null && searchParam.getFilter() != null && !"".equals(searchParam.getFilter())) {
				filter = searchParam.getFilter();
			}

			List<ProgramDto> programDtoList = (List<ProgramDto>) t;

			ProgramExcelMake programExcelMake = new ProgramExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + PROGRAM_LIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = programExcelMake.downloadExcelMakingProgramList(request, programDtoList,filePath);
			return result;


		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	//학생참여 신청서 엑셀출력-구버전
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/students/{seq}/routing")
	public ResponseEntity<?> printExcelRouting(@PathVariable Long seq) throws UnsupportedEncodingException {

		String contentType = null;
		
		try {
			Resource resource = studentService.excelPrint(seq);
			
			if(resource != null ) {
				LOG.debug(" resource.getFilename() " + URLEncoder.encode(resource.getFilename(), "UTF-8"));
				
				contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
//				contentType = "application/vnd.ms-excel"; //.xls				
				return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
						.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\""+ URLEncoder.encode(resource.getFilename(), "UTF-8") + "\"")
						.body(resource);
				
			} else {			
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).contentType(MediaType.APPLICATION_JSON)						
						.body("print excel error : makefile_error");
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("printExcelRouting error : " +e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON)						
					.body("printExcelRouting error : " +e.getMessage());
		}
	}
	
	//학생참여 신청서 엑셀출력-구버전
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/students/{seq}/print")
	public ResponseEntity<?> printExcelDownload(@PathVariable Long seq) throws UnsupportedEncodingException {
		
		String contentType = null;		
		try {
			Resource resource = studentService.excelPrint(seq);
			if(resource != null ) {
				LOG.debug(" resource.getFilename() " + URLEncoder.encode(resource.getFilename(), "UTF-8"));
				contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
//				contentType = "application/vnd.ms-excel";			
				return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
						.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + URLEncoder.encode(resource.getFilename(), "UTF-8") + "\"")
						.body(resource);
				
			} else {			
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).contentType(MediaType.APPLICATION_JSON)						
						.body("print excel error : makefile_error");
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("printExcelDownload error : " +e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON)						
					.body("printExcelDownload error : " +e.getMessage());
		}
		
	}
	
	// 학생 목록 - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/students/simple", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findAllSimpleDownload(HttpServletRequest request,@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null,Student.DEFAULT_ORDER_STRING);
			t = studentService.findAll(searchParam, parameters);
			
			int paging = 0;		
			
			String filter = null;		
			if (searchParam != null && searchParam.getFilter() != null && !"".equals(searchParam.getFilter())) {			
				filter = searchParam.getFilter();
			}
			String filterJsonString = JsonUtil.getFilterJsonString(t,filter==null ? Student.DEFAULT_FILTER : filter, paging);		
			
			JSONParser parser = new JSONParser();
			Object obj = parser.parse(filterJsonString);
			List<StudentDto> studentDtoList = (List<StudentDto>) t;
			
			ProgramExcelMake programExcelMake = new ProgramExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + STUDENT_LIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = programExcelMake.downloadExcelMakingStudentList(request, studentDtoList,filePath);
			return result;
			

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
    
	// 관리자 목록 - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/staff", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findAllStaffDownload(HttpServletRequest request,@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, Staff.DEFAULT_ORDER_STRING);
			t = staffService.findAll(searchParam, parameters);
			
			int paging = 0;		
			
			String filter = null;		
			if (searchParam != null && searchParam.getFilter() != null && !"".equals(searchParam.getFilter())) {			
				filter = searchParam.getFilter();
			}
			
			List<StaffDto> staffDtoList = (List<StaffDto>) t;			
			StaffExcelMake staffExcelMake = new StaffExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + STAFF_LIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = staffExcelMake.downloadExcelMakingStaffList(request, staffDtoList,filePath);
			return result;
			

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	
	
	// 연락망 목록 - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/staffcontacts/simple", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findAllSimpleDownload3(HttpServletRequest request,@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, StaffContact.DEFAULT_ORDER_STRING);
//				t = studentService.findAll(searchParam, parameters);
			t = staffContactService.findAll(searchParam, parameters);
			
			int paging = 0;		
			
			String filter = null;		
			if (searchParam != null && searchParam.getFilter() != null && !"".equals(searchParam.getFilter())) {			
				filter = searchParam.getFilter();
			}
			String filterJsonString = JsonUtil.getFilterJsonString(t,filter==null ? Student.DEFAULT_FILTER : filter, paging);		
			
			JSONParser parser = new JSONParser();
			Object obj = parser.parse(filterJsonString);
			List<StaffContactDto> staffContactDtoList = (List<StaffContactDto>) t;
			
			ProgramExcelMake programExcelMake = new ProgramExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + STAFF_CONTACT_LIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = programExcelMake.downloadExcelMakingStaffContactList(request, staffContactDtoList,filePath);
			return result;
			

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// 학생 등록 오류 목록 출력 - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/students/log", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findAllStudentUploadErrorDownload(HttpServletRequest request,@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {
			http://127.0.0.1:20400/api/excel/download/students/log
			searchParam = searchParameterSet.setParams(parameters, null);
			t = studentUploadLogService.findAll(searchParam, parameters);
			int paging = 0;
			String filter = null;		
			if (searchParam != null && searchParam.getFilter() != null && !"".equals(searchParam.getFilter())) {			
				filter = searchParam.getFilter();
			}
			String filterJsonString = JsonUtil.getFilterJsonString(t,filter==null ? Student.DEFAULT_FILTER : filter, paging);		
			
			JSONParser parser = new JSONParser();
			Object obj = parser.parse(filterJsonString);
			List<StudentUploadLogDto> sudentUploadLogList = (List<StudentUploadLogDto>) t;
			
			ExcelUploadExcelMake excelUploadExcelMake = new ExcelUploadExcelMake();
			String filePath = ExcelTempFolderMakeCheck()+File.separator + STUDENT_UPLOAD_LOGLIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = excelUploadExcelMake.downloadExcelMakingStudentUploadList(request, sudentUploadLogList,filePath);
			return result;
			

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// 프로그램 매핑  등록 오류 목록 출력 - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/programmappings/log", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findAllProgramMappingsUploadErrorDownload(HttpServletRequest request,@RequestParam Map<String, String> parameters) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {
			searchParam = searchParameterSet.setParams(parameters, null);
			t = programMappingUploadLogService.findAll(searchParam, parameters);
			List<ProgramMappingUploadLogDto> programMappingUploadLogDtos = (List<ProgramMappingUploadLogDto>) t;
			ExcelUploadExcelMake excelUploadExcelMake = new ExcelUploadExcelMake();
			String filePath = ExcelTempFolderMakeCheck()+File.separator + PROGRAM_MAPPING_LOGLIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = excelUploadExcelMake.downloadExcelMakingProgramMappingsUploadList(request, programMappingUploadLogDtos,filePath);
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// 프로그램 등록 오류 목록 출력 - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/programs/log", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findAllProgramsUploadErrorDownload(HttpServletRequest request,@RequestParam Map<String, String> parameters) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {
			searchParam = searchParameterSet.setParams(parameters, null);
			t = programUploadLogService.findAll(searchParam, parameters);
			List<ProgramUploadLogDto> programUploadLogDtos = (List<ProgramUploadLogDto>) t;
			ExcelUploadExcelMake excelUploadExcelMake = new ExcelUploadExcelMake();
			String filePath = ExcelTempFolderMakeCheck()+File.separator + PROGRAM_LOGLIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = excelUploadExcelMake.downloadExcelMakingProgramsUploadList(request, programUploadLogDtos,filePath);
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// 프로그램 학생 참여 신청 정보 등록 오류 목록 출력 - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/programapplies/log", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findAllProgramAppliesUploadErrorDownload(HttpServletRequest request,@RequestParam Map<String, String> parameters) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {
			searchParam = searchParameterSet.setParams(parameters, null);
			t = programApplyUploadLogService.findAll(searchParam, parameters);
			List<ProgramApplyUploadLogDto> programApplyUploadLogDtos = (List<ProgramApplyUploadLogDto>) t;
			ExcelUploadExcelMake excelUploadExcelMake = new ExcelUploadExcelMake();
			String filePath = ExcelTempFolderMakeCheck()+File.separator + PROGRAM_APPLY_LOGLIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = excelUploadExcelMake.downloadExcelMakingProgramAppliesUploadList(request, programApplyUploadLogDtos,filePath);
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	//전산화 오류목록(프로그램매핑+학생+프로그램+프로그램 학생 참여 정보) - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/upload/log", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findAllAllUploadErrorDownload(HttpServletRequest request,@RequestParam Map<String, String> parameters) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		try {
			searchParam = searchParameterSet.setParams(parameters, null);
			List<ProgramMappingUploadLogDto> programMappingUploadLogDtos = programMappingUploadLogService.findAll(searchParam, parameters);
			List<StudentUploadLogDto> studentUploadLogDtoList = studentUploadLogService.findAll(searchParam, parameters);
			List<ProgramUploadLogDto> programUploadLogDtoList = programUploadLogService.findAll(searchParam, parameters);
			List<ProgramApplyUploadLogDto> programApplyUploadLogDtoList = programApplyUploadLogService.findAll(searchParam, parameters);
			ExcelUploadExcelMake excelUploadExcelMake = new ExcelUploadExcelMake();
			String filePath = ExcelTempFolderMakeCheck()+File.separator + UPLOAD_LOGLIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = excelUploadExcelMake.downloadExcelMakingAllUploadList(request, programMappingUploadLogDtos,
					studentUploadLogDtoList, programUploadLogDtoList, programApplyUploadLogDtoList, filePath);
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	// 예산-대학별 조회 - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/budgets/statistics/universities", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findBudgetUniversityDownload(HttpServletRequest request,@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, null);
			//t = programService.findAll(searchParam, parameters);
			//t = (T) budgetPlanProgramService.findTotalByProgram(searchParam, parameters);
			t = (T) budgetRepository.findBudgetStatisticsByUniversity(searchParam, parameters);
			LOG.info("findStatisticsList size : " + ((List<Object[]>) t).size() );
			BudgetExcelMake budgetExcelMake = new BudgetExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + BUDGET_UNIVERSITY_LIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = budgetExcelMake.downloadExcelMakingBudgetUniversity(request, (List<Object[]>) t ,filePath);
			return result;

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	// 예산-대학+트랙별 조회 - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/budgets/statistics/courses", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findBudgetCourseDownload(HttpServletRequest request,@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, null);
			//t = programService.findAll(searchParam, parameters);
			//t = (T) budgetPlanProgramService.findTotalByProgram(searchParam, parameters);
			t = (T) budgetRepository.findBudgetStatisticsByCourse(searchParam, parameters);
			LOG.info("findStatisticsList size : " + ((List<Object[]>) t).size() );
			BudgetExcelMake budgetExcelMake = new BudgetExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + BUDGET_COURSE_LIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = budgetExcelMake.downloadExcelMakingBudgetCourse(request, (List<Object[]>) t ,filePath);
			return result;

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	// 예산-프로그램별 조회 - 엑셀 다운로드 - 프로그램 총괄 관리 화면에서 처리 하기로함 더이상 사용X
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/budgets/statistics/programs", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findBudgetProgramDownload(HttpServletRequest request,@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, null);
			//t = programService.findAll(searchParam, parameters);
			//t = (T) budgetPlanProgramService.findTotalByProgram(searchParam, parameters);
			t = (T) budgetRepository.findBudgetStatisticsByProgram(searchParam, parameters);
			LOG.info("findStatisticsList size : " + ((List<Object[]>) t).size() );
			BudgetExcelMake budgetExcelMake = new BudgetExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + BUDGET_PROGRAM_LIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = budgetExcelMake.downloadExcelMakingBudgetProgram(request, (List<Object[]>) t ,filePath);
			return result;

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
    
    // 프로그램 총괄 관리 목록 - 엑셀 다운로드 통합
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/programviews", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findProgramViewDownload(HttpServletRequest request, @RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		String  viewType = "receipt";		//기본 보기 설정 - 접수순
		String excelfileName="";
		String filePath ="";
		try {
			ProgramExcelMake programExcelMake = new ProgramExcelMake();
			ResponseEntity<?> result = null;
			searchParam = searchParameterSet.setParams(parameters, null, ProgramAwardSummaryView.DEFAULT_ORDER_STRING);
			
			if(parameters.get("viewtype") != null && !"".equals(parameters.get("viewtype"))) {
				viewType = parameters.get("viewtype");	
			}
			if("program".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_PROGRAM_LIST_FILE;
				filePath = propFilePath.getExcelTemp()+File.separator + excelfileName+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
				t = (T) programReportAwardSummaryViewService.findAll(searchParam, parameters);				
				result = programExcelMake.downloadExcelMakingProgramReportAwardSummaryViewList(request, (List<ProgramReportAwardSummaryViewDto>) t,filePath, viewType);
				
			} else if("budget".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_BUDGET_LIST_FILE;				
				filePath = propFilePath.getExcelTemp()+File.separator + excelfileName+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
				t = (T) programAwardSummaryViewService.findAll(searchParam, parameters);
				result = programExcelMake.downloadExcelMakingProgramAwardSummaryViewList(request, (List<ProgramAwardSummaryViewDto>) t,filePath, viewType);
				
			} else if("indivisual".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_INDIVISUAL_LIST_FILE;	
				filePath = propFilePath.getExcelTemp()+File.separator + excelfileName+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
				t = (T) programIndivisualViewService.findAll(searchParam, parameters);				
				result = programExcelMake.downloadExcelMakingProgramViewList(request, (List<ProgramViewDto>) t,filePath, viewType);
			} else if("summary".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_SUMMARY_LIST_FILE;	
				filePath = propFilePath.getExcelTemp()+File.separator + excelfileName+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
				t = (T) programAllSummaryViewService.findAll(searchParam, parameters);				
				result = programExcelMake.downloadExcelMakingProgramAllSummaryViewList(request, (List<ProgramAllSummaryViewDto>) t,filePath, viewType);
					
			} else {
				//receipt
				excelfileName = PROGRAM_VIEW_RECEIPT_LIST_FILE;				
				filePath = propFilePath.getExcelTemp()+File.separator + excelfileName+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
				t = (T) programReportAwardSummaryViewService.findAll(searchParam, parameters);				
				result = programExcelMake.downloadExcelMakingProgramReportAwardSummaryViewList(request, (List<ProgramReportAwardSummaryViewDto>) t,filePath, viewType);			
			}
			return result;

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
    
	
	// 프로그램 총괄 관리 목록 - 장학금 summary 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/programawardsummaryviews", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findProgramAwardApplySummaryViewDownload(HttpServletRequest request, @RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		String  viewType = "receipt";		//기본 보기 설정 - 접수순
		String excelfileName="";
		try {
			searchParam = searchParameterSet.setParams(parameters, null, ProgramAwardSummaryView.DEFAULT_ORDER_STRING);
			
			if(parameters.get("viewtype") != null && !"".equals(parameters.get("viewtype"))) {
				viewType = parameters.get("viewtype");	
			}
			
			if("program".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_PROGRAM_LIST_FILE;
				
			} else if("budget".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_BUDGET_LIST_FILE;				
				
			} else if("indivisual".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_INDIVISUAL_LIST_FILE;	
			
			} else if("summary".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_SUMMARY_LIST_FILE;	
			} else {
				excelfileName = PROGRAM_VIEW_RECEIPT_LIST_FILE;				
			}
			
			t = (T) programAwardSummaryViewService.findAll(searchParam, parameters);
			ProgramExcelMake programExcelMake = new ProgramExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + excelfileName+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = programExcelMake.downloadExcelMakingProgramAwardSummaryViewList(request, (List<ProgramAwardSummaryViewDto>) t,filePath, viewType);
			return result;

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
    
    // 프로그램 총괄 관리 목록 - 보고서 summary, 장학금 summary 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/programreportawardsummaryviews", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findProgramReportAwardApplySummaryViewDownload(HttpServletRequest request, @RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		String viewType = "receipt";		//기본 보기 설정 - 접수순
		String excelfileName="";
		try {
			searchParam = searchParameterSet.setParams(parameters, null, ProgramReportAwardSummaryView.DEFAULT_ORDER_STRING);
			
			if(parameters.get("viewtype") != null && !"".equals(parameters.get("viewtype"))) {
				viewType = parameters.get("viewtype");	
			}
			if("program".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_PROGRAM_LIST_FILE;
				
			} else if("budget".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_BUDGET_LIST_FILE;				
				
			} else if("indivisual".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_INDIVISUAL_LIST_FILE;	
			
			} else if("summary".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_SUMMARY_LIST_FILE;	
			} else {
				excelfileName = PROGRAM_VIEW_RECEIPT_LIST_FILE;				
			}
			
			t = (T) programReportAwardSummaryViewService.findAll(searchParam, parameters);
			ProgramExcelMake programExcelMake = new ProgramExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + excelfileName+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = programExcelMake.downloadExcelMakingProgramReportAwardSummaryViewList(request, (List<ProgramReportAwardSummaryViewDto>) t,filePath, viewType);
			return result;

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
    
    // 프로그램 총괄 관리 목록 - 프로그램, 장학금여부별 summary 엑셀 다운로드 (예비용)
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/programallsummaryviews", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findProgramAllApplySummaryViewDownload(HttpServletRequest request, @RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		String viewType = "receipt";		//기본 보기 설정 - 접수순
		String excelfileName="";
		try {
			searchParam = searchParameterSet.setParams(parameters, null, ProgramAllSummaryView.DEFAULT_ORDER_STRING);
			
			if(parameters.get("viewtype") != null && !"".equals(parameters.get("viewtype"))) {
				viewType = parameters.get("viewtype");	
			}
			
			if("program".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_PROGRAM_LIST_FILE;
				
			} else if("budget".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_BUDGET_LIST_FILE;				
				
			} else if("indivisual".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_INDIVISUAL_LIST_FILE;	
			
			} else if("summary".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_SUMMARY_LIST_FILE;	
			} else {
				excelfileName = PROGRAM_VIEW_RECEIPT_LIST_FILE;				
			}
			
			t = (T) programAllSummaryViewService.findAll(searchParam, parameters);
			ProgramExcelMake programExcelMake = new ProgramExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + excelfileName+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = programExcelMake.downloadExcelMakingProgramAllSummaryViewList(request, (List<ProgramAllSummaryViewDto>) t,filePath, viewType);
			return result;

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	// 프로그램 총괄 관리 목록  - 장학금 개별 엑셀 다운로드 (예비용)
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/programindividualviews", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findProgramIndividualViewDownload(HttpServletRequest request, @RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		String  viewType = "receipt";		//기본 보기 설정 - 접수순
		String excelfileName="";
		try {
			searchParam = searchParameterSet.setParams(parameters, null, ProgramAwardSummaryView.DEFAULT_ORDER_STRING);
			
			if("program".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_PROGRAM_LIST_FILE;
				
			} else if("budget".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_BUDGET_LIST_FILE;				
				
			} else if("indivisual".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_INDIVISUAL_LIST_FILE;	
			
			} else if("summary".equals(viewType)) {
				excelfileName = PROGRAM_VIEW_SUMMARY_LIST_FILE;	
			} else {
				excelfileName = PROGRAM_VIEW_RECEIPT_LIST_FILE;				
			}
			
			t = (T) programIndivisualViewService.findAll(searchParam, parameters);
			ProgramExcelMake programExcelMake = new ProgramExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + excelfileName+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = programExcelMake.downloadExcelMakingProgramViewList(request, (List<ProgramViewDto>) t,filePath, viewType);
			return result;

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
    
    
    // 통합 코드 목록 - 엑셀 다운로드
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/commoncode", produces = "application/vnd.ms-excel")
	public <T> ResponseEntity<?> findAllCommonCodeDownload(HttpServletRequest request,@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, CommonCode.DEFAULT_ORDER_STRING);
			t = commonCodeService.findAll(searchParam, parameters);
			
			int paging = 0;		
			
			String filter = null;		
			if (searchParam != null && searchParam.getFilter() != null && !"".equals(searchParam.getFilter())) {			
				filter = searchParam.getFilter();
			}
			
			List<CommonCodeDto> commonCodeDtoList = (List<CommonCodeDto>) t;			
			CommonCodeExcelMake commonCodeExcelMake = new CommonCodeExcelMake();
			String filePath = propFilePath.getExcelTemp()+File.separator + COMMON_CODE_LIST_FILE+"_"+(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()))+".xlsx";
			ResponseEntity<?> result = commonCodeExcelMake.downloadExcelMakingCommonCodeList(request, commonCodeDtoList,filePath);
			return result;
			

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
		
	// 학생 목록 조회	- ExcelXlsxView 테스트
    @IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path="/test", produces = "application/vnd.ms-excel")
	public ModelAndView findAllSimpleDownload2(HttpServletRequest request,@RequestParam Map<String, String> parameters, Pageable pageable) {
		//return "ExcelDownloadView";
			
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		
		try {
			searchParam = searchParameterSet.setParams(parameters, null);			
			List<StudentDto> studentDtoList = studentService.findAll(searchParam, parameters);
			
			//SXSSFWorkbook workbook = studentService.excelFileDownloadProcess(studentDtoList);
			return new ModelAndView("excelXlsxView", initExcelData(studentDtoList));
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return null;
		}
	}
	
	private Map<String, Object> initExcelData(List<StudentDto> studentDtoList) {
		Map<String, Object> map = new HashMap<>();
		map.put(ExcelConstant.FILE_NAME, "default_excel");
		map.put(ExcelConstant.HEAD, Arrays.asList("ID", "NAME", "COMMENT"));
	//	String[[]] stringList = new ArrayList<String[]>();
	//	for (int i = 0; i < studentDtoList.size(); i++) {
	//		String[] str = new String[3]; 
	//		str[0] = studentDtoList.get(i).getId();
	//		str[1] = studentDtoList.get(i).getName();
	//		str[2] = studentDtoList.get(i).getUniversityCode();
	//	}
		//map.put(ExcelConstant.BODY,studentDtoList.toArray());
		//map.put(ExcelConstant.BODY,Arrays.asList(studentDtoList.toArray()));
		
		List<String[]> listArray = new ArrayList<String[]>() ;
		for (int i = 0; i < 10; i++) {
			String[] str = new String[3]; 
			str[0] = studentDtoList.get(i).getId();
			str[1] = studentDtoList.get(i).getName();
			str[2] = studentDtoList.get(i).getUniversityCode();
			listArray.add(str);
		}
		LOG.info("size : " + listArray.size());
		//String[] objects = listArray.toArray(new String[listArray.size()]);
		//String[] arry = listArray.toArray(new String[listArray.size()]);
	
		//map.put(ExcelConstant.BODY,Arrays.asList(objects));
		//map.put(ExcelConstant.BODY,Arrays.asList(Arrays.asList((String[]) studentDtoList.get(i).toArray())));
		
		//map.put(ExcelConstant.BODY,Arrays.asList(Arrays.asList(str)));
	
		map.put(ExcelConstant.BODY,
				Arrays.asList(
						Arrays.asList(studentDtoList.get(0).getId(), studentDtoList.get(0).getName(), studentDtoList.get(0).getEmail()),
						Arrays.asList(studentDtoList.get(1).getId(), studentDtoList.get(1).getName(), studentDtoList.get(1).getEmail()),
						Arrays.asList(studentDtoList.get(2).getId(), studentDtoList.get(2).getName(), studentDtoList.get(2).getEmail())
						
				));
	
		return map;
	}


	private String ExcelTempFolderMakeCheck() {
		String temporaryDirectory = propFilePath.getExcelTemp();
		Date date = new Date();
		SimpleDateFormat format = new SimpleDateFormat("yyyy/MM");
		String path = temporaryDirectory + "/" + format.format(date);
		LOG.debug("path : " + path);
		File f = new File(path);
		if(!f.exists()) {
			f.mkdirs();
		}
		return path;
	}
}
