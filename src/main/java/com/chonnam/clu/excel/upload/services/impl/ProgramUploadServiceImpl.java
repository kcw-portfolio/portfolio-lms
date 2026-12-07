package com.chonnam.clu.excel.upload.services.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.ws.rs.core.Response.Status;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.chonnam.clu.excel.upload.dto.ProgramUploadDto;
import com.chonnam.clu.excel.upload.models.ProgramMappingUpload;
import com.chonnam.clu.excel.upload.models.ProgramUpload;
import com.chonnam.clu.excel.upload.models.ProgramUploadLog;
import com.chonnam.clu.excel.upload.repositories.ProgramMappingUploadRepository;
import com.chonnam.clu.excel.upload.repositories.ProgramUploadLogRepository;
import com.chonnam.clu.excel.upload.repositories.ProgramUploadRepository;
import com.chonnam.clu.excel.upload.services.ProgramUploadService;
import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.program.repositories.AnnualRepository;
import com.chonnam.clu.program.repositories.CommonCodeRepository;
import com.chonnam.clu.program.repositories.CourseRepository;
import com.chonnam.clu.program.repositories.DepartmentRepository;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.program.repositories.StaffRepository;
import com.chonnam.clu.program.repositories.UniversityRepository;
import com.chonnam.clu.utils.CourseUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UniversityUtils;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class ProgramUploadServiceImpl implements ProgramUploadService {
	
	private final Logger LOG = LogManager.getLogger(ProgramUploadServiceImpl.class);

	@Autowired
	private ProgramRepository programRepository;
	
	@Autowired
	private ProgramMappingUploadRepository programMappingUploadRepository;
	
	@Autowired
	private UniversityRepository universityRepository;
		
	@Autowired
	private CourseRepository courseRepository;

	
	@Autowired
	private ProgramUploadRepository programUploadRepository;
	
	@Autowired
	private ProgramUploadLogRepository programUploadLogRepository;
	
	@Autowired
	private CommonCodeRepository commonCodeRepository;
	
	@Autowired
	private AnnualRepository annualRepository;
	
	
	@Autowired
	private StaffRepository staffRepository;


	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programUploadRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public ProgramUploadDto getOneBySeq(Long seq) {
		ProgramUpload programUpload =  programUploadRepository.getOne(seq);
		ProgramUploadDto dto = null;
		
		if (programUpload != null) {
			dto = new ProgramUploadDto(programUpload.getSeq(), programUpload.getId(),
					programUpload.getName(), programUpload.getNameEn(), programUpload.getOldProgramCode(),
					programUpload.getNewProgramCode(), programUpload.getAnnualSeq(), programUpload.getAnnualName(),
					programUpload.getUniversitySeq(), programUpload.getUniversityCode(),
					programUpload.getUniversityName(), programUpload.getCourseSeq(), programUpload.getCourseCode(),
					programUpload.getCourseName(), programUpload.getTopProgramSeq(),
					programUpload.getTopProgramCode(), programUpload.getTopProgramName(),
					programUpload.getBottomProgramSeq(), programUpload.getBottomProgramCode(),
					programUpload.getBottomProgramName(), programUpload.getApplyDate(),
					programUpload.getApproveDate(), programUpload.getReceiptDate(),
					programUpload.getReceiptDateSeq(), programUpload.getProgramCode(),
					programUpload.getProgramStatus());
		}
		
		return dto;
	}


	@Override
	public ProgramUploadDto insert(ProgramUpload programUpload) {
		programUpload = programUploadRepository.save(programUpload);
		programUploadRepository.refresh(programUpload);
		ProgramUploadDto dto = new ProgramUploadDto(programUpload.getSeq(), programUpload.getId(),
				programUpload.getName(), programUpload.getNameEn(), programUpload.getOldProgramCode(),
				programUpload.getNewProgramCode(), programUpload.getAnnualSeq(), programUpload.getAnnualName(),
				programUpload.getUniversitySeq(), programUpload.getUniversityCode(),
				programUpload.getUniversityName(), programUpload.getCourseSeq(), programUpload.getCourseCode(),
				programUpload.getCourseName(), programUpload.getTopProgramSeq(),
				programUpload.getTopProgramCode(), programUpload.getTopProgramName(),
				programUpload.getBottomProgramSeq(), programUpload.getBottomProgramCode(),
				programUpload.getBottomProgramName(), programUpload.getApplyDate(),
				programUpload.getApproveDate(), programUpload.getReceiptDate(),
				programUpload.getReceiptDateSeq(), programUpload.getProgramCode(),
				programUpload.getProgramStatus());
		return dto;
	}

	
	@Override
	public ProgramUploadDto update(ProgramUpload programUpload) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		ProgramUpload existing = programUploadRepository.getOne(programUpload.getSeq());
		updateUtil.copyNonNullProperties(programUpload, existing);
		// dynamic update end
		programUpload =  programUploadRepository.save(existing);
		programUploadRepository.refresh(programUpload);
		ProgramUploadDto dto = new ProgramUploadDto(programUpload.getSeq(), programUpload.getId(),
				programUpload.getName(), programUpload.getNameEn(), programUpload.getOldProgramCode(),
				programUpload.getNewProgramCode(), programUpload.getAnnualSeq(), programUpload.getAnnualName(),
				programUpload.getUniversitySeq(), programUpload.getUniversityCode(),
				programUpload.getUniversityName(), programUpload.getCourseSeq(), programUpload.getCourseCode(),
				programUpload.getCourseName(), programUpload.getTopProgramSeq(),
				programUpload.getTopProgramCode(), programUpload.getTopProgramName(),
				programUpload.getBottomProgramSeq(), programUpload.getBottomProgramCode(),
				programUpload.getBottomProgramName(), programUpload.getApplyDate(),
				programUpload.getApproveDate(), programUpload.getReceiptDate(),
				programUpload.getReceiptDateSeq(), programUpload.getProgramCode(),
				programUpload.getProgramStatus());
		return dto;
	}

	
	@Override
	public void delete(List<Long> seqList) {
		programUploadRepository.delete(seqList);
	}

	@Override
	public ResponseEntity<?> uploadExcelFile(MultipartFile excelFile, Long annualSeq) {
		
		//트랙이수 과정 파일로 프로그램 등록
		List<ProgramUploadDto> list = new ArrayList<ProgramUploadDto>();
		SimpleDateFormat transFmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String rtnMessage = null;
		Integer normalCount = 0;			//정상 등록 건수
    	Integer abnormalCount = 0;			//비정상 처리 건수
        try {
            OPCPackage opcPackage = OPCPackage.open(excelFile.getInputStream());
            XSSFWorkbook workbook = new XSSFWorkbook(opcPackage);
            
            // 시트 불러오기
            XSSFSheet sheet = workbook.getSheetAt(0);
            	
        	ProgramUpload programUpload = null;
        	Program program = null;
        	ProgramUploadLog programUploadLog = null;
        	ProgramUploadDto dto = null;
        	String message = null;
        	XSSFRow row = null;
        	XSSFCell cell = null;        	
        	String annualName = null;
        	Annual annual = null;
        	
        	Staff staff = staffRepository.findById("admin");
        	//이전 로그 데이터 사용여부(0:사용안함) 처리
            programUploadLogRepository.updateAll();
                        
        	try {
        		
        		annualSeq = 1L;
        		annual = annualRepository.getOne(annualSeq);
        		if(annual!=null) {
        			annualName = annual.getName();
        		} else {
        			return ResponseEntity.status(Status.INTERNAL_SERVER_ERROR.getStatusCode()).contentType(MediaType.APPLICATION_JSON)
        					.body("연차정보가 존재 하지 않습니다");
        		}
        		
                //row = sheet.getRow(i);
                XSSFCell statusCell = null;			//상태
                XSSFCell oldCodeCell = null;		//구코드번호
                XSSFCell newCodeCell = null;		//신코드번호
                XSSFCell newNameCell = null;		//신 프로그램명
                
                String newProgramCode = null;
                String newProgramName = null;
                String universityCode = null;
                Long universitySeq = null;
                String universityName = null;
                String courseCode = null;
                Long courseSeq = null;
                String courseName = null;
                Long departmentSeq = null;
                String departmentName = null;
                String newTopBottomProgramCode = "";
                String newTopProgramCode = "";
                Long newTopProgramSeq = null;
                String newBottomProgramCode = "";
                String appkyDateStr = "";
                String applyDateSeqStr ="";
                Date receiptDate = null;
                
               
                for (int iCol=15; iCol<14+113; iCol++) {
                	
                	program = new Program();
            		programUpload = new ProgramUpload();
            		programUploadLog = new ProgramUploadLog();            		
            		
            		programUpload.setAnnualSeq(annualSeq);
            		programUpload.setAnnualName(annualName);            		
            		programUploadLog.setAnnualSeq(programUpload.getAnnualSeq());
            		programUploadLog.setAnnualName(programUpload.getAnnualName());
            		program.setAnnual(annual);
            		programUpload.setProgramStatus(14);		//프로그램 상태 : 종료 상태로 변경
            		programUploadLog.setProgramStatus(programUpload.getProgramStatus());
                                    	
                	//상태
                	row = sheet.getRow(1);                	
                    cell = row.getCell(iCol);
                    statusCell = cell; 	//상태정보
                    
                    row = sheet.getRow(2);
                    cell = row.getCell(iCol);
                    oldCodeCell  = cell; 	//구 코드 정보
                    if(oldCodeCell != null) {	   
	                	//기간 포함
	                	programUpload.setOldProgramCodePeriod(cell.getStringCellValue());
	                	program.setOldProgramCodePeriod(programUpload.getOldProgramCodePeriod());
	                	programUploadLog.setOldProgramCodePeriod(programUpload.getOldProgramCodePeriod());
	                	
	                	String oldProgramCode = programUpload.getOldProgramCodePeriod();
	                	if(oldProgramCode.trim().indexOf("(") > 0) {
	                		oldProgramCode = oldProgramCode.substring(0, oldProgramCode.trim().indexOf("("));
	                	} else {
	                		oldProgramCode = oldProgramCode.trim();
	                	}
	                	//기간 미 포함
	                	programUpload.setOldProgramCode(oldProgramCode);
	                	program.setOldProgramCode(programUpload.getOldProgramCode());
	                	programUploadLog.setOldProgramCode(programUpload.getOldProgramCode());
	                }    
                    
                    row = sheet.getRow(3);
                    cell = row.getCell(iCol);
                    newCodeCell  = cell; 	//신 코드 정보
                    
                    if(statusCell != null && !"오류".equals(statusCell.getStringCellValue()) && newCodeCell != null && !"".equals(cell.getStringCellValue())) {
                    	newProgramCode = cell.getStringCellValue();
                    	LOG.debug("newProgramCode : " + newProgramCode);
                    	universityCode =newProgramCode.substring(0, 2);
                    	int idx1 =newProgramCode.indexOf("-");		//첫번째 -의 index값
                    	int idx2 =newProgramCode.indexOf("-", 3);	//두번째 -의 index값
                    	int idx3 =newProgramCode.indexOf("-", 5);	//세번째 -의 index값
                    	LOG.debug("idx1 : " + idx1 +", idx2 : " + idx2 + ", idx3 : " + idx3);
                    	courseCode = newProgramCode.substring(idx1+1,idx2);	//트랙 코드
	                	programUpload.setNewProgramCode(newProgramCode);
	                	programUpload.setProgramCode(programUpload.getNewProgramCode());	                	
	                	program.setProgramCode(programUpload.getNewProgramCode());	                	
	                	programUploadLog.setNewProgramCode(programUpload.getNewProgramCode());
	                	programUploadLog.setProgramCode(programUpload.getNewProgramCode());
	                		                	
	                	//대학코드	                	
	                	programUpload.setUniversityCode(universityCode);
	                	programUploadLog.setUniversityCode(programUpload.getUniversityCode());
	                	
	                	if(universityCode!=null && !"".equals(universityCode) ) {	
	                		universitySeq = Long.parseLong(UniversityUtils.makeUniversityString(universityCode,1,0));
							universityName =UniversityUtils.makeUniversityString(universityCode,1,2);
	                		programUpload.setUniversitySeq(universitySeq);	                		
		                	programUploadLog.setUniversitySeq(programUpload.getUniversitySeq());		                	
		                	programUpload.setUniversityName(universityName);	                		
		                	programUploadLog.setUniversityName(programUpload.getUniversityName());
	                	}	                	
	                		                	
	                	University university = universityRepository.getOne(programUpload.getUniversitySeq()); 
	                	if(university != null) {	                		
	                		program.setUniversity(university);
	                	}
	                	
	                	//트랙코드
	                	programUpload.setCourseCode(courseCode);
	                	program.setCourseCode(programUpload.getCourseCode());
	                	programUploadLog.setCourseCode(programUpload.getCourseCode());
	                	
	                	if(courseCode!=null && !"".equals(courseCode) ) {	                		
	                		programUpload.setCourseSeq(CourseUtils.makeCourseString(courseCode,1,0));
	                	}
	                	programUploadLog.setCourseSeq(programUpload.getCourseSeq());
	                	
	                	if(programUpload.getCourseSeq().length() ==1) {
	                		Course course = courseRepository.getOne(Long.parseLong(programUpload.getCourseSeq()));
	                		program.setCourse(course);	                		
	                	}
	                	
	                	if(courseCode!=null && !"".equals(courseCode) ) {
	                		programUpload.setCourseName(CourseUtils.makeCourseString(courseCode,1,2));
	                	}
	                	program.setCourseName(programUpload.getCourseName());
	                	programUploadLog.setCourseName(programUpload.getCourseName());

	                	//학과정보-없음
	                	/*
	                	Department department = departmentRepository.findByUniversitySeqAndName(programUpload.getUniversitySeq(),departmentName); 
	                	if(department != null) {	                		
	                		program.setDepartment(department);
	                	}
	                	*/
	                
	                	if(StringUtils.countMatches(newProgramCode.substring(3,8), ",") == 2) {
	                		idx3 =newProgramCode.indexOf("-", 9);	//세번째 -의 index값
	                	} else if (StringUtils.countMatches(newProgramCode.substring(3,8), ",") == 1) {	                		
	                		idx3 =newProgramCode.indexOf("-", 7);	//세번째 -의 index값	                		
	                	}
	                	LOG.debug("idx2 : " + idx2 + ", idx3 : " + idx3);
	                	newTopBottomProgramCode = newProgramCode.substring(idx2+1,idx3);
	                	newTopProgramCode = newTopBottomProgramCode.substring(0,1);
	                	
	                	
	                	
	                	//프로그램 (상) 코드 정보
	                	programUpload.setTopProgramCode(newTopProgramCode);
	                	programUploadLog.setTopProgramCode(programUpload.getTopProgramCode());
	                	
	                	CommonCode commonCodeTopProgram = commonCodeRepository.findByProgramTopId(newTopProgramCode);	                
		                if(commonCodeTopProgram != null) {
		                	//프로그램 상 이름
		                	programUpload.setTopProgramName(commonCodeTopProgram.getName());
		                	programUploadLog.setTopProgramName(programUploadLog.getTopProgramName());
		                	
		                	//프로그램 상 Seq
		                	newTopProgramSeq=commonCodeTopProgram.getSeq();
		                	programUpload.setTopProgramSeq(newTopProgramSeq);
		                	programUploadLog.setTopProgramSeq(programUploadLog.getTopProgramSeq());
		                }
		               
		                //프로그램 하 코드
		                newBottomProgramCode = newTopBottomProgramCode.substring(1,newTopBottomProgramCode.length());
		                String classCode ="1";			//프로그램
		                String middleCode ="p003";		//프로그램 하 코드
	                		                	
	                	programUpload.setBottomProgramCode(newBottomProgramCode);
	                	programUploadLog.setBottomProgramCode(programUpload.getBottomProgramCode());
	                	
	                	LOG.debug("ProgramParent Set classCode : " + classCode + ", middleCode : " + middleCode +", newTopProgramSeq : " + newTopProgramSeq + ",  newBottomProgramCode : " + newBottomProgramCode);
	                	CommonCode commonCodeBottomProgram = commonCodeRepository.findByProgramParentSeqAndId(classCode, middleCode, newTopProgramSeq,newBottomProgramCode );	                
		                if(commonCodeBottomProgram != null) {
		                	//프로그램 하 이름
		                	programUpload.setBottomProgramName(commonCodeBottomProgram.getName());
		                	programUploadLog.setBottomProgramName(programUpload.getBottomProgramName());
		                	
		                	//프로그램 하 Seq
		                	programUpload.setBottomProgramSeq(commonCodeBottomProgram.getSeq());
		                	programUploadLog.setBottomProgramSeq(programUpload.getBottomProgramSeq());		                	
		                	program.setProgramParent(commonCodeBottomProgram);	//프로그램(하) 정보 입력(부모 정보)
		                }
		                
		                //년월일
		                appkyDateStr=newProgramCode.substring(idx3+1,idx3+7);
		                programUpload.setApplyDate(String.valueOf(appkyDateStr));
	                	if(programUpload.getApplyDate()!= null && !"".equals(programUpload.getApplyDate())) {	                		
	                		String from = "20"+programUpload.getApplyDate();
	                		SimpleDateFormat transFormat = new SimpleDateFormat("yyyyMMdd");
	                		Date to = transFormat.parse(from);	                		
	                		program.setReceiptDate(to);		// 프로그램 접수일자 셋팅
	                	}
	                	programUploadLog.setApplyDate(programUpload.getApplyDate());
	                		                	
	                	//년월일 seq	 
	                	applyDateSeqStr= newProgramCode.substring(newProgramCode.indexOf("(")+1,newProgramCode.length()-1);
	                	LOG.debug("ApplyDateSeqStr : " + applyDateSeqStr);
	                	programUpload.setReceiptDateSeq(Integer.parseInt(applyDateSeqStr));

	                	program.setReceiptDateSeq(programUpload.getReceiptDateSeq());			//프로그램 접수 일자별 순서 셋팅
	                	programUploadLog.setReceiptDateSeq(programUpload.getReceiptDateSeq());
	                	
	                	//구 프로그램 설명 처리	                
	                	if(programUpload.getNewProgramCode() != null && !"".equals(programUpload.getNewProgramCode())) {	                	
	                		ProgramMappingUpload programMappingUpload = programMappingUploadRepository.findByNewProgramCode(programUpload.getNewProgramCode());
	                		if(programMappingUpload != null) {
	                			programUpload.setOldProgramName(programMappingUpload.getOldProgramName());
	                			program.setOldProgramName(programUpload.getOldProgramName());
	                			programUploadLog.setOldProgramName(programUpload.getOldProgramName());	                		
	                		}
	                	}
	                	
	                } else {
	                	if(newProgramCode == null || "".equals(newProgramCode)) {
	                		Integer errorCode =201;
	                		message="program excel upload row error col(" + cell != null && cell.getColumnIndex() < 0 ? "" : cell.getColumnIndex() +") newProgramCode is empty error " ; 
		    				
	                		programUploadLog.setErrorCode(errorCode);            			
	                		programUploadLog.setErrorMessage(message);
	                		LOG.error(message);
	                		
	                		programUploadLogRepository.save(programUploadLog);
	                		programUploadLogRepository.refresh(programUploadLog);
	                		abnormalCount++;
	                		continue;	                	 
	                	}
	                	
	                }
            		//동일 신 프로그램 코드 체크	     
                    if(programRepository.findByProgramCode(newProgramCode) != null){	                			
            			Integer errorCode =202;
            			message="program excel upload row error col(" + cell != null && cell.getColumnIndex() < 0 ? "" : cell.getColumnIndex() +") newProgramCode duplicated error " ; 
	    				
            			programUploadLog.setErrorCode(errorCode);            			
            			programUploadLog.setErrorMessage(message);
            			LOG.error(message);	                			
            			programUploadLogRepository.save(programUploadLog);
            			programUploadLogRepository.refresh(programUploadLog);
            			abnormalCount++;
            			continue;
            		
            		}
                    
                    //프로르램 명 정보
                    row = sheet.getRow(5);
                    cell = row.getCell(iCol);
                    newNameCell  = cell; 	//프로그램명
	                if(cell != null) {
	                	newProgramName = cell.getStringCellValue();
	                	programUpload.setName(newProgramName);
	                	program.setName(programUpload.getName());
	                	programUploadLog.setName(programUpload.getName());
	                }
	                
	                //프로그램 기간 처리 - 1차년도 데이터는 자료 없으므로 임의 날짜로 처리함	               
        			//사전 모집 시작 일시
        			String recruitStartDateStr = "2019-02-01 09:00:00";            		        			
        			Date recruitStartDate = transFmt.parse(recruitStartDateStr);
        			program.setRecruitStartDate(recruitStartDate);        			
        			//사전 모집 종료일시
        			String recruitEndDateStr = "2019-02-07 18:00:00";            		        			
        			Date recruitEndDate = transFmt.parse(recruitEndDateStr);
        			program.setRecruitEndDate(recruitEndDate);
        			
        			//프로그램 기간 처리 - 1차년도 데이터는 자료 없으므로 임의 날짜로 처리함
	                //프로그램 일정 시작일
        			String scheduleStartDateStr = "2019-03-01 00:00:00";            		        			
        			Date scheduleStartDate = transFmt.parse(scheduleStartDateStr);
        			program.setScheduleStartDate(scheduleStartDate);        			
        			//프로그램 일정 종료일
        			String scheduleEndDateStr = "2019-12-23 00:00:00";            		        			
        			Date scheduleEndDate = transFmt.parse(scheduleEndDateStr);
        			program.setScheduleEndDate(scheduleEndDate);
        			//접수일자
        			String applyDateStr = "2019-02-01 00:00:00";
        			Date applyDate = transFmt.parse(applyDateStr);
        			programUpload.setApplyDate(applyDateStr);
        			programUpload.setApproveDate(applyDateStr);
        			programUpload.setReceiptDate(applyDateStr);
        			programUploadLog.setApplyDate(programUpload.getApplyDate());
        			programUploadLog.setApproveDate(programUpload.getApproveDate());
        			programUploadLog.setReceiptDate(programUpload.getReceiptDate());
        			
        			program.setApplyDate(applyDate);	//개설 신청 일자
        			program.setApproveDate(applyDate);	//승인일자
        			program.setReceiptDate(applyDate);	//접수일자
        			program.setProgramStatus(14);		//종료상태로 셋팅
        			program.setStaff(staff);			//프로그램 접수자
        			program.setApproveStaff(staff);		//프로그램 승인자
        			program.setReceiptStaff(staff);		//프로그램 접수자
        			
                    //비정상 프로그램 코드 로그 기록
	                if(statusCell != null && "오류".equals(statusCell.getStringCellValue())) {	                	
	        			programUploadLog.setErrorCode(203);
	    				message="program excel upload row error col(" + cell != null && cell.getColumnIndex() < 0 ? "" : cell.getColumnIndex() +") oldCode & newCode is error " ; 
	    				LOG.error(message);
	    				programUploadLog.setErrorMessage(programUpload.getNewProgramCode());
	    				programUploadLogRepository.save(programUploadLog);
	    				continue;
	                }
	                
	                
                	
	                programUpload = programUploadRepository.save(programUpload);
	                programUploadRepository.refresh(programUpload);
	                
	                //프로그램 테이블 저장
	                program = programRepository.save(program);
	                programRepository.refresh(program);
	                normalCount++;
	                dto = new ProgramUploadDto(programUpload.getSeq(), programUpload.getId(),
							programUpload.getName(), programUpload.getNameEn(), programUpload.getOldProgramCode(),
							programUpload.getNewProgramCode(), programUpload.getAnnualSeq(), programUpload.getAnnualName(),
							programUpload.getUniversitySeq(), programUpload.getUniversityCode(),
							programUpload.getUniversityName(), programUpload.getCourseSeq(), programUpload.getCourseCode(),
							programUpload.getCourseName(), programUpload.getTopProgramSeq(),
							programUpload.getTopProgramCode(), programUpload.getTopProgramName(),
							programUpload.getBottomProgramSeq(), programUpload.getBottomProgramCode(),
							programUpload.getBottomProgramName(), programUpload.getApplyDate(),
							programUpload.getApproveDate(), programUpload.getReceiptDate(),
							programUpload.getReceiptDateSeq(), programUpload.getProgramCode(),
							programUpload.getProgramStatus());
	                
	                list.add(dto);
                }	
              
        	} catch (Exception e) {
        		e.printStackTrace();
        		LOG.debug("getProgramUploadSeq : " + programUploadLog.getProgramUploadSeq());
        		message="programg excel upload error col(" + cell != null && cell.getColumnIndex() < 0 ? "" : cell.getColumnIndex() +") ";//  + e.getMessage();
        		programUploadLog.setErrorCode(204);            			
        		programUploadLog.setErrorMessage(message);
        		programUploadLogRepository.save(programUploadLog);
                LOG.error(message);
                abnormalCount++;
			}
        } catch (Exception e) {
            e.printStackTrace();
            LOG.error("programg excel upload error : " + e.getMessage());
        }
        LOG.info("program excel upload end <<<<<<<<<<<<<<<<<<<<< ");
        //return list;
        rtnMessage = "정상 등록 건  : " + normalCount + ", 비정상 등록 건 : " + abnormalCount;
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)
				.body(rtnMessage);
	}

}
