package com.chonnam.clu.excel.upload.services.impl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.chonnam.clu.excel.upload.dto.ProgramApplyUploadDto;
import com.chonnam.clu.excel.upload.models.ProgramApplyUpload;
import com.chonnam.clu.excel.upload.models.ProgramApplyUploadLog;
import com.chonnam.clu.excel.upload.models.ProgramUpload;
import com.chonnam.clu.excel.upload.models.StudentUpload;
import com.chonnam.clu.excel.upload.repositories.ProgramApplyUploadLogRepository;
import com.chonnam.clu.excel.upload.repositories.ProgramApplyUploadRepository;
import com.chonnam.clu.excel.upload.repositories.ProgramUploadRepository;
import com.chonnam.clu.excel.upload.repositories.StudentUploadRepository;
import com.chonnam.clu.excel.upload.services.ProgramApplyUploadService;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.repositories.ProgramApplyRepository;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.program.repositories.StaffRepository;
import com.chonnam.clu.program.repositories.StudentRepository;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class ProgramApplyUploadServiceImpl implements ProgramApplyUploadService {
	
	private final Logger LOG = LogManager.getLogger(ProgramApplyUploadServiceImpl.class);

	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired	
	private ProgramRepository programRepository;
	
	@Autowired
	private ProgramApplyRepository programApplyRepository;
	
	@Autowired
	private ProgramApplyUploadRepository programApplyUploadRepository;
	
	@Autowired
	private ProgramApplyUploadLogRepository programApplyUploadLogRepository;
	
	@Autowired
	private ProgramUploadRepository programUploadRepository;
	
	@Autowired
	private StudentUploadRepository studentUploadRepository;
	
	@Autowired
	private StaffRepository staffRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = programApplyUploadRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public ProgramApplyUploadDto getOneBySeq(Long seq) {
		ProgramApplyUpload programApplyUpload =  programApplyUploadRepository.getOne(seq);
		ProgramApplyUploadDto dto = null;
		
		if (programApplyUpload != null) {
			dto = new ProgramApplyUploadDto(programApplyUpload.getSeq(), programApplyUpload.getOriginalSeq(),
					programApplyUpload.getProgramUploadSeq(), programApplyUpload.getProgramName(),
					programApplyUpload.getProgramUniversityName(), programApplyUpload.getOldProgramCode(),
					programApplyUpload.getNewProgramCode(), programApplyUpload.getStudentUploadSeq(),
					programApplyUpload.getStudentName(), programApplyUpload.getStudentUniversityName(),
					programApplyUpload.getStudentProgramCount());
		}
		
		return dto;
	}


	@Override
	public ProgramApplyUploadDto insert(ProgramApplyUpload programApplyUpload) {
		programApplyUpload = programApplyUploadRepository.save(programApplyUpload);
		programApplyUploadRepository.refresh(programApplyUpload);
		ProgramApplyUploadDto dto = new ProgramApplyUploadDto(programApplyUpload.getSeq(), programApplyUpload.getOriginalSeq(),
				programApplyUpload.getProgramUploadSeq(), programApplyUpload.getProgramName(),
				programApplyUpload.getProgramUniversityName(), programApplyUpload.getOldProgramCode(),
				programApplyUpload.getNewProgramCode(), programApplyUpload.getStudentUploadSeq(),
				programApplyUpload.getStudentName(), programApplyUpload.getStudentUniversityName(),
				programApplyUpload.getStudentProgramCount());
		return dto;
	}

	
	@Override
	public ProgramApplyUploadDto update(ProgramApplyUpload programApplyUpload) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		ProgramApplyUpload existing = programApplyUploadRepository.getOne(programApplyUpload.getSeq());
		updateUtil.copyNonNullProperties(programApplyUpload, existing);
		// dynamic update end
		programApplyUpload =  programApplyUploadRepository.save(existing);
		programApplyUploadRepository.refresh(programApplyUpload);
		ProgramApplyUploadDto dto = new ProgramApplyUploadDto(programApplyUpload.getSeq(), programApplyUpload.getOriginalSeq(),
				programApplyUpload.getProgramUploadSeq(), programApplyUpload.getProgramName(),
				programApplyUpload.getProgramUniversityName(), programApplyUpload.getOldProgramCode(),
				programApplyUpload.getNewProgramCode(), programApplyUpload.getStudentUploadSeq(),
				programApplyUpload.getStudentName(), programApplyUpload.getStudentUniversityName(),
				programApplyUpload.getStudentProgramCount());
		return dto;
	}


	
	@Override
	public void delete(List<Long> seqList) {
		programApplyUploadRepository.delete(seqList);
	}

	@Override
	public ResponseEntity<?> uploadExcelFile(MultipartFile excelFile) {
		//List<ProgramApplyUploadDto> list = new ArrayList<ProgramApplyUploadDto>();
		String rtnMessage = null;
		Integer normalCount = 0;			//정상 등록 건수
    	Integer abnormalCount = 0;			//비정상 처리 건수
    	SimpleDateFormat transFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            OPCPackage opcPackage = OPCPackage.open(excelFile.getInputStream());
            XSSFWorkbook workbook = new XSSFWorkbook(opcPackage);
            
            // 첫번째 시트 불러오기
            XSSFSheet sheet = workbook.getSheetAt(0);
            
            Staff staff = staffRepository.findById("admin");
            
            String message =null;
            
            //이전 로그 데이터 사용여부(0:사용안함) 처리
            programApplyUploadLogRepository.updateAll();
            
            //행기준 처리
            for(int iRow=6; iRow<sheet.getLastRowNum() +1; iRow++) {		//전체대학교용            
            //for(int iRow=4; iRow<sheet.getLastRowNum() +1; iRow++) {		//대학개별용
            	LOG.debug("Row : " + iRow);  
            	ProgramApply programApply = null;
            	ProgramApplyUpload programApplyUpload = null;
            	ProgramApplyUploadLog programApplyUploadLog = null;
            	ProgramApplyUploadDto dto = null;
            	Long programUploadSeq = null;
            	String newProgramCode = null;
            	String oldProgramCode = null;
            	String studentId = null;
            	String studentName = null;
            	String studentUniversityName = null;
            	Long studentSeq = null;
            	XSSFRow row = null;
            	XSSFRow newProgramRow = null;
            	XSSFRow oldProgramRow = null;
            	XSSFRow statusRow = null;            	
            	XSSFCell cell = null;
            	int iColumn =0;
            	try {
            		row = sheet.getRow(iRow);
            		// 행이 존재하기 않으면 패스
	                if(null == row) {
	                    continue;
	                }
	                	                
	                //12-이메일
            		cell = row.getCell(12);
            		if(cell != null) {
            			studentId=cell.getStringCellValue();
	                	StudentUpload studentUpload =  studentUploadRepository.findById(studentId); //쿼리 select - studentEmail 값으로 검색
	                	if(studentUpload != null) {	                		
	                		studentSeq=studentUpload.getSeq();
	                	}
	                }
            		
            		//8-이름
            		cell = row.getCell(8);
            		if(cell != null) {
            			studentName=cell.getStringCellValue();	
	                } 
            		
            		//2-대학이름
            		cell = row.getCell(2);
            		if(cell != null) {
            			studentUniversityName=cell.getStringCellValue();	
	                } 
            		
            		LOG.debug("studentName : " + studentName + ", studentId : " + studentId);            		
					//for (int iCol=12; iCol<26; iCol++) {	//동신대학교
            		//for (int iCol=12; iCol<22; iCol++) {	//목포대학교
            		//for (int iCol=12; iCol<25; iCol++) {	//순천대학교
            		//for (int iCol=12; iCol<53; iCol++) {	//전남대학교
            		//for (int iCol=12; iCol<27; iCol++) {	//호남대학교            		
            		for (int iCol=13; iCol<137; iCol++) {	//전체대학교
						iColumn = iCol;
            			
            			programApply = new ProgramApply();
            			programApplyUpload = new ProgramApplyUpload();
            			programApplyUploadLog = new ProgramApplyUploadLog();
            			XSSFCell statusCell = null;
            			XSSFCell newProgramcell = null;            			
            			XSSFCell oldProgramcell = null;
            			if(iCol==13) {
            				cell = row.getCell(13);
            				if(cell != null) {
            					programApplyUpload.setStudentProgramCount((long)cell.getNumericCellValue());
            				}
            			} else if(iCol==14) {
            				continue;                    				
            			} else {
            				LOG.debug("Row : " + iRow + ", col " + iCol);  
            				cell = row.getCell(iCol);
            				if(cell != null) {
            					LOG.debug("StringCellValue : " + cell.getStringCellValue());
            					//if((long)cell.getNumericCellValue()==0) {    	 
            					statusRow = sheet.getRow(1);	//상태정보  
            					statusCell = statusRow.getCell(iCol);
            					
            					oldProgramRow = sheet.getRow(2);	//프로그램 구 코드 행  
            					oldProgramcell = oldProgramRow.getCell(iCol);
        						oldProgramCode = oldProgramcell.getStringCellValue();
        						
            					if("v".equalsIgnoreCase(cell.getStringCellValue())) {		//0 에서 v로 변경
            						newProgramRow = sheet.getRow(3);	//프로그램 신 코드 행  
            						newProgramcell = newProgramRow.getCell(iCol);
            						newProgramCode = newProgramcell.getStringCellValue();	  
            						LOG.debug("newProgramCode : " + newProgramCode);
            						ProgramUpload programUpload =  programUploadRepository.findByNewProgramCode(newProgramCode); //쿼리 select - newProgramCode 값으로 검색
            						if(programUpload != null) {
            							programUploadSeq=programUpload.getSeq();            							
            							programApplyUpload.setProgramUploadSeq(programUploadSeq);	
            							programApplyUploadLog.setProgramUploadSeq(programApplyUpload.getProgramUploadSeq());	 
            						}
            						programApplyUpload.setNewProgramCode(newProgramCode);
            						programApplyUpload.setOldProgramCode(oldProgramCode);
            						if(studentSeq != null) {            							
            							programApplyUpload.setStudentUploadSeq(studentSeq);	
            							programApplyUploadLog.setStudentUploadSeq(programApplyUpload.getStudentUploadSeq());	
            						}
            						programApplyUploadLog.setNewProgramCode(programApplyUpload.getNewProgramCode());
            						programApplyUploadLog.setOldProgramCode(programApplyUpload.getOldProgramCode());

            						programApplyUpload.setStudentName(studentName);
            						programApplyUpload.setStudentUniversityName(studentUniversityName);
            						
            						programApplyUploadLog.setStudentName(programApplyUpload.getStudentName());
            						programApplyUploadLog.setStudentUniversityName(programApplyUpload.getStudentUniversityName());
            						
            						if(statusCell != null && "오류".equals(statusCell.getStringCellValue())) {
            							
            							if(programApplyUploadLog != null) {            			
            		            			programApplyUploadLog.setErrorCode(401);
            		            			programApplyUploadLog.setErrorMessage(newProgramCode);
            		            			programApplyUploadLogRepository.save(programApplyUploadLog);
            		            			programApplyUploadLogRepository.refresh(programApplyUploadLog);     
            		            			abnormalCount++;
            		            		}
            							continue;  
            							
            						}
            						//학생정보 반환
            						Student student =studentRepository.findById(studentId);
//            						//프로그램 정보 반환
            						Program program =programRepository.findByProgramCode(newProgramCode);	//신 프로그램 번호
            						            						
            						
            		        		
            		        		if(student != null && program != null) {
            		        			
            		        			//기존 자료 정보 체크
            		        			//동일 신 프로그램 코드 체크	                		
            	                		if(programApplyRepository.findByProgramSeqAndStudentSeq(program.getSeq(), student.getSeq()) != null){	                			
            	                			Integer errorCode =402;
            	                			message="programApplyUpload excel upload error row(" + iRow +")" + " col(" +iColumn +") programApply is duplcated ";
            	                    		
            	                			programApplyUploadLog.setErrorCode(errorCode);            			
            	                			programApplyUploadLog.setErrorMessage(message);
            	                			LOG.error(message);	                			
            	                			programApplyUploadLogRepository.save(programApplyUploadLog);
            	                			programApplyUploadLogRepository.refresh(programApplyUploadLog);
            	                			abnormalCount++;
            	                			continue;
            	                		
            	                		}
            	                		
            		        			programApplyUpload.setProgramName(program.getName());
            		        			programApplyUpload.setProgramUniversityName(program.getUniversity().getName());
            		        			
            		        			programApplyUploadLog.setProgramName(programApplyUpload.getProgramName());
                						programApplyUploadLog.setProgramUniversityName(programApplyUpload.getProgramUniversityName()); 
                						
            		        			programApplyUpload = programApplyUploadRepository.save(programApplyUpload);
            		        			programApplyUploadRepository.refresh(programApplyUpload);
            		        			
            		        			programApply.setProgram(program);	 
            		        			programApply.setStudent(student);
            		        			
            		        			//프로그램 신청시 이력 정보 저장(학생 최신정보 -> 학생 이력 정보)
            		        			programApply.setId(student.getId());
            		        			programApply.setRegistrationNo(student.getRegistrationNo());            		        			
            		        			programApply.setName(student.getName());
            		        			programApply.setNameEn(student.getNameEn());
            		        			programApply.setStudentNo(student.getStudentNo());
            		        			programApply.setPhone(student.getPhone());
            		        			programApply.setEmail(student.getEmail());
            		        			programApply.setMilitary(student.getMilitary());
            		        			programApply.setAddress(student.getAddress());
            		        			programApply.setAddressDetail(student.getAddressDetail());
            		        			programApply.setGrade(student.getGrade());            		        			
            		        			programApply.setGender(student.getGender());
            		        			programApply.setCourse(student.getCourse());
            		        			programApply.setCourseName(student.getCourseName());
            		        			programApply.setUniversityName(student.getUniversityName());
            		        			programApply.setDepartment(student.getDepartment());
            		        			programApply.setDepartmentName(student.getDepartmentName());
            		        			programApply.setMajorName(student.getMajorName());
            		        			programApply.setEmployment(student.getEmployment());
            		        			programApply.setEmploymentName(student.getEmploymentName());
            		        			programApply.setImageHeadShot(student.getImageHeadShot());
            		        			programApply.setImageSign(student.getImageSign());
            		        			programApply.setComment(student.getComment());
            		        			/*
            		        			programApply.setApplyStatus(student.getApplyStatus());            		        			
            		        			programApply.setApplyStatusName(student.getApplyStatusName());            		        			
            		        			programApply.setApplyKind(student.getApplyKind());
            		        			programApply.setApplyKindName(student.getApplyKindName());            		        			
            		        			programApply.setStatus(student.getStatus());
            		        			programApply.setStatusName(student.getStatusName());
            		        			*/
            		        			programApply.setApplyStatus(1);	//신청 정보 코드-담당자 신청(1)으로 처리
            		        			programApply.setApplyKind(1);   //신청 시기  코드-개설 신청(1)으로 처리         		        			            		        			
            		        			programApply.setStatus(2);		//학적 상태 이수(2) 상태로 처리
            		        			
            		        			//이수처리자 
            		        			programApply.setCompletionStaff(staff);            		        			
            		        			
            		        			//이수 일자처리 - 1차년도 데이터는 자료 없으므로 임의 날짜로 처리함
            		        			String completionDateStr = "2020-02-24 00:00:00";            		        			
            		        			Date completionDate = transFormat.parse(completionDateStr);
            		        			programApply.setCompletionDate(completionDate);          		        			
            		        			programApply = programApplyRepository.save(programApply);
            		        			programApplyRepository.refresh(programApply);      
            		        			normalCount++;            		        			
            		        		}
            					} else {
            						LOG.debug("cell.getStringCellValue() : " + cell.getStringCellValue());
            					}
            				}              				
            			}    	                    	                          			
            		}

            	} catch (Exception e) {
            		//LOG.debug("getProgramApplyUploadSeq : " + programApplyUploadLog.getProgramUploadSeq() + ", getStudentUploadSeq :  " + programApplyUploadLog.getStudentUploadSeq());
            		message="programApplyUpload excel upload error row(" + iRow +")" + " col(" +iColumn +") ";//  + e.getMessage();
            		
            		if(programApplyUploadLog != null) {            			
            			programApplyUploadLog.setErrorCode(403);
            			programApplyUploadLog.setErrorMessage(message);
            			programApplyUploadLogRepository.save(programApplyUploadLog);
            			programApplyUploadLogRepository.refresh(programApplyUploadLog);     
            			abnormalCount++;
            		}
            	    e.printStackTrace();
                    LOG.error(message);
				
				}
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        LOG.info("programapplies excel upload end <<<<<<<<<<<<<<<<<<<<< ");
        
        rtnMessage = "정상 등록 건  : " + normalCount + ", 비정상 등록 건 : " + abnormalCount;
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)
				.body(rtnMessage);

	}

}
