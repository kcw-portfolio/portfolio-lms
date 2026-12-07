package com.chonnam.clu.excel.upload.services.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.ws.rs.core.Response.Status;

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

import com.chonnam.clu.excel.upload.dto.StudentUploadDto;
import com.chonnam.clu.excel.upload.models.StudentUpload;
import com.chonnam.clu.excel.upload.models.StudentUploadLog;
import com.chonnam.clu.excel.upload.repositories.StudentUploadLogRepository;
import com.chonnam.clu.excel.upload.repositories.StudentUploadRepository;
import com.chonnam.clu.excel.upload.services.StudentUploadService;
import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.models.AuthLevel;
import com.chonnam.clu.program.models.Course;
import com.chonnam.clu.program.models.Department;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.models.University;
import com.chonnam.clu.program.repositories.AnnualRepository;
import com.chonnam.clu.program.repositories.AuthLevelRepository;
import com.chonnam.clu.program.repositories.CourseRepository;
import com.chonnam.clu.program.repositories.DepartmentRepository;
import com.chonnam.clu.program.repositories.StaffRepository;
import com.chonnam.clu.program.repositories.StudentRepository;
import com.chonnam.clu.program.repositories.UniversityRepository;
import com.chonnam.clu.utils.BCryptHelper;
import com.chonnam.clu.utils.NumberUtils;
import com.chonnam.clu.utils.RegexUitls;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;


@Service
public class StudentUploadServiceImpl implements StudentUploadService {
	
	private final Logger LOG = LogManager.getLogger(StudentUploadServiceImpl.class);

	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private CourseRepository courseRepository;
	
	@Autowired
	private StudentUploadRepository studentUploadRepository;
	
	@Autowired
	private StudentUploadLogRepository studentUploadLogRepository;

	@Autowired
	private UniversityRepository universityRepository;
	
	@Autowired
	private DepartmentRepository departmentRepository;
	
	@Autowired
	private AuthLevelRepository authLevelRepository;
	
	@Autowired
	StaffRepository staffRepository;

	@Autowired
	private AnnualRepository annualepository;
	
	
	private BCryptHelper bCryptHelper = new BCryptHelper();

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = studentUploadRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public StudentUploadDto getOneBySeq(Long seq) {
		StudentUpload studentUpload =  studentUploadRepository.getOne(seq);
		StudentUploadDto dto = null;
		
		if (studentUpload != null) {
			dto = new StudentUploadDto(studentUpload.getSeq(), studentUpload.getOriginalSeq(),
					studentUpload.getUniversitySeq(), studentUpload.getUniversityCode(),
					studentUpload.getUniversityName(), studentUpload.getCourseSeq(), studentUpload.getCourseCode(),
					studentUpload.getCourseName(), studentUpload.getDepartmentSeq(), studentUpload.getDepartmentName(),
					studentUpload.getMajorName(), studentUpload.getId(), studentUpload.getPassword(),
					studentUpload.getName(), studentUpload.getNameEn(), studentUpload.getGrade(),
					studentUpload.getStudentNo(), studentUpload.getPhone(), studentUpload.getEmail(),
					studentUpload.getRegistrationNo(), studentUpload.getGender(), studentUpload.getGenderName(),
					studentUpload.getMilitary(), studentUpload.getMilitaryName(), studentUpload.getPasswordStatus(),
					studentUpload.getPasswordLastUpdated(), studentUpload.getCertificationStatus(),
					studentUpload.getCertificationLastUpdated(), studentUpload.getProgramCount(),
					studentUpload.getAnnualSeq());
		}
		
		return dto;
	}


	@Override
	public StudentUploadDto insert(StudentUpload studentUpload) {
		studentUpload = studentUploadRepository.save(studentUpload);
		studentUploadRepository.refresh(studentUpload);
		StudentUploadDto dto = new StudentUploadDto(studentUpload.getSeq(), studentUpload.getOriginalSeq(),
				studentUpload.getUniversitySeq(), studentUpload.getUniversityCode(), studentUpload.getUniversityName(),
				studentUpload.getCourseSeq(), studentUpload.getCourseCode(), studentUpload.getCourseName(),
				studentUpload.getDepartmentSeq(), studentUpload.getDepartmentName(), studentUpload.getMajorName(),
				studentUpload.getId(), studentUpload.getPassword(), studentUpload.getName(), studentUpload.getNameEn(),
				studentUpload.getGrade(), studentUpload.getStudentNo(), studentUpload.getPhone(),
				studentUpload.getEmail(), studentUpload.getRegistrationNo(), studentUpload.getGender(),
				studentUpload.getGenderName(), studentUpload.getMilitary(), studentUpload.getMilitaryName(),
				studentUpload.getPasswordStatus(), studentUpload.getPasswordLastUpdated(),
				studentUpload.getCertificationStatus(), studentUpload.getCertificationLastUpdated(),
				studentUpload.getProgramCount(),studentUpload.getAnnualSeq());
		return dto;
	}

	@Override
	public StudentUploadDto update(StudentUpload studentUpload) {
		UpdateUtil updateUtil = new UpdateUtil();
		// dynamic update start
		StudentUpload existing = studentUploadRepository.getOne(studentUpload.getSeq());
		updateUtil.copyNonNullProperties(studentUpload, existing);
		// dynamic update end
		studentUpload = studentUploadRepository.save(existing);
		studentUploadRepository.refresh(studentUpload);
		StudentUploadDto dto = new StudentUploadDto(studentUpload.getSeq(), studentUpload.getOriginalSeq(),
				studentUpload.getUniversitySeq(), studentUpload.getUniversityCode(), studentUpload.getUniversityName(),
				studentUpload.getCourseSeq(), studentUpload.getCourseCode(), studentUpload.getCourseName(),
				studentUpload.getDepartmentSeq(), studentUpload.getDepartmentName(), studentUpload.getMajorName(),
				studentUpload.getId(), studentUpload.getPassword(), studentUpload.getName(), studentUpload.getNameEn(),
				studentUpload.getGrade(), studentUpload.getStudentNo(), studentUpload.getPhone(),
				studentUpload.getEmail(), studentUpload.getRegistrationNo(), studentUpload.getGender(),
				studentUpload.getGenderName(), studentUpload.getMilitary(), studentUpload.getMilitaryName(),
				studentUpload.getPasswordStatus(), studentUpload.getPasswordLastUpdated(),
				studentUpload.getCertificationStatus(), studentUpload.getCertificationLastUpdated(),
				studentUpload.getProgramCount(),studentUpload.getAnnualSeq());
		return dto;
	}

	
	@Override
	public void delete(List<Long> seqList) {
		studentUploadRepository.delete(seqList);
	}

	@Override
	public ResponseEntity<?> uploadExcelFile(MultipartFile excelFile, Long annualSeq) {
		List<StudentUploadDto> list = new ArrayList<StudentUploadDto>();
    	String rtnMessage = null;
    	Integer normalCount = 0;			//정상 등록 건수
    	Integer abnormalCount = 0;			//비정상 처리 건수
    	AuthLevel authLevel = null;
    	Staff staff = null;		
        try {
        	
            staff= staffRepository.findById("admin");
            
            OPCPackage opcPackage = OPCPackage.open(excelFile.getInputStream());
            XSSFWorkbook workbook = new XSSFWorkbook(opcPackage);
            
            XSSFSheet sheet = workbook.getSheetAt(0);
            XSSFRow row = null;
            XSSFCell cell = null;            
            Annual annual = annualepository.findBySeq(annualSeq);
            
            //연차 정보 없는 경우 
            if(annual == null) {
            	return ResponseEntity.status(Status.INTERNAL_SERVER_ERROR.getStatusCode()).contentType(MediaType.APPLICATION_JSON)
    					.body("연차정보가 존재 하지 않습니다");
            }
            
            //이전 로그 데이터 사용여부(0:사용안함) 처리
    		studentUploadLogRepository.updateAll();    	
    		
    		
            //for(int i=1; i<sheet.getLastRowNum()+1; i++) {//학생 명단 시트-이전파일
            for(int i=6; i<sheet.getLastRowNum()+1; i++) {	//학생 명단 시트-이전파일 -신규파일
            	StudentUpload studentUpload = new StudentUpload();
            	Student student = new Student();
            	StudentUploadLog studentUploadLog = null;
            	StudentUploadDto dto = null;
            	String message = null;
            	String universityName = null;
            	University university = null;
            	String courseName = null;
            	Course course = null;
            	String departmentName = null;
            	Department department = null;
            	String name = null;
            	String email = null;
            	
                
            	try {
            			
            		//학생 일반 사용자 레빌 가져오기
            		authLevel = authLevelRepository.findById(1L);
            		
            		studentUpload = new StudentUpload();
            		student = new Student();
            		studentUploadLog= new StudentUploadLog();
            		
	                row = sheet.getRow(i);
	                
	                // 행이 존재하기 않으면 패스
	                if(null == row) {
	                    continue;
	                }
                
	                //0-seq
	                cell = row.getCell(0);	                
	                if(cell != null) {
	                	/*
	                	studentUpload.setSeq((long) cell.getNumericCellValue());
	                	student.setSeq(studentUpload.getSeq());
	                	studentUploadLog.setStudentUploadSeq(studentUpload.getSeq());
	                	*/	                	
	                } else {
	                	continue;
	                }
	                
	                //연차정보 처리
	                studentUpload.setAnnualSeq(annualSeq);
	                studentUploadLog.setAnnualSeq(studentUpload.getAnnualSeq());
	                student.setAnnual(annual);
	                
	                //1-연번 -엑셀 original 자료
	                cell = row.getCell(1);
	                if(cell != null) {
	                	
	                	if(cell.getCellType() == CellType.NUMERIC) {	                		
	                		studentUpload.setOriginalSeq(String.valueOf((long)cell.getNumericCellValue()));
	                	} else if(cell.getCellType() == CellType.STRING) {
	                		studentUpload.setOriginalSeq(cell.getStringCellValue());  
	                	}
	                	studentUploadLog.setOriginalSeq(studentUpload.getOriginalSeq());	                		                	
	                }
	                
	                //8-성명
	                cell = row.getCell(8);
	                if(cell != null) {
	                	name = cell.getStringCellValue();
	                	name = name.replace("\n", " ").trim();		//줄바꿈 공백으로 변환
	                	studentUpload.setName(name.toLowerCase());
	                	student.setName(studentUpload.getName());
	                	studentUploadLog.setName(studentUpload.getName());
	                }	                
	                
	                //2-대학교명
	                cell = row.getCell(2);
	                if(cell != null ) {
	                	
	                	if("".equals(cell.getStringCellValue())) {
	                		studentUploadLog.setErrorCode(306);
	                		message="student excel upload row error row(" + i +"), col(3) " + " university is empty";	                		
	                		studentUploadLog.setErrorMessage(message);
	                		studentUploadLogRepository.save(studentUploadLog);
	                		abnormalCount++;
	                		continue;
	                	}
	                	universityName=cell.getStringCellValue();
	                	university = universityRepository.findByName(universityName);	                	
	                	studentUpload.setUniversityName(universityName);	                	
	                	student.setUniversityName(studentUpload.getUniversityName());
	                	if(university != null) {	                		
	                		studentUpload.setUniversitySeq(university.getSeq());	                	
	                		studentUpload.setUniversityCode(university.getId());	                		
	                		/*
	                		student.setUniversitySeq(studentUpload.getUniversitySeq());
	                		student.setUniversityCode(studentUpload.getUniversityCode());
	                		*/
	                	} else {
	                		studentUploadLog.setErrorCode(307);
	                		message="student excel upload row error row(" + i +"), col(3) " + " university is invalid";	                		
	                		studentUploadLog.setErrorMessage(message);
	                		studentUploadLogRepository.save(studentUploadLog);
	                		abnormalCount++;
	                		continue;	
	                	}
	                	studentUploadLog.setUniversityName(studentUpload.getUniversityName());
	                	studentUploadLog.setUniversitySeq(studentUpload.getUniversitySeq());
	                	studentUploadLog.setUniversityCode(studentUpload.getUniversityCode());
	                	
	                } else {
                		studentUploadLog.setErrorCode(308);
                		message="student excel upload row error row(" + i +"), col(3) " + " university is empty";	                		
                		studentUploadLog.setErrorMessage(message);
                		studentUploadLogRepository.save(studentUploadLog);
                		abnormalCount++;
                		continue;	                	                		
	                }        		
	                
	                //3-지원과정명
	                cell = row.getCell(3);
	                boolean courseIsValidCheck = false;
	                if(cell != null ) {
	                	
	                	if("".equals(cell.getStringCellValue())) {
	                		studentUploadLog.setErrorCode(309);
	                		message="student excel upload row error row(" + i +"), col(3) " + " track is empty";	                		
	                		studentUploadLog.setErrorMessage(message);
	                		studentUploadLogRepository.save(studentUploadLog);
	                		abnormalCount++;	
	                		continue;
	                	}                		
	                	
	                	courseName = cell.getStringCellValue();
	                	course = courseRepository.findByName(courseName);
	                	studentUpload.setCourseName(cell.getStringCellValue());
	                	student.setCourseName(studentUpload.getCourseName());
	                	
	                	if(course != null) {
	                		studentUpload.setCourseSeq(course.getSeq());	                	
							studentUpload.setCourseCode(course.getId());
							courseIsValidCheck = true;
	                	} else {
	                		studentUploadLog.setErrorCode(310);
	                		message="student excel upload row error row(" + i +"), col(3) " + " track is invalid";	                		
	                		studentUploadLog.setErrorMessage(message);
	                		studentUploadLogRepository.save(studentUploadLog);
	                		abnormalCount++;
	                		continue;
	                	}
	                } else {	                	
                		studentUploadLog.setErrorCode(311);
                		message="student excel upload row error row(" + i +"), col(3) " + " track is empty";	                		
                		studentUploadLog.setErrorMessage(message);
                		studentUploadLogRepository.save(studentUploadLog);
                		abnormalCount++;
                		continue;
	                }
	                
	                //4-학부/학과명
	                cell = row.getCell(4);	    
	                if(cell != null && cell.getStringCellValue() != null && universityName!=null && university != null) {
	                	departmentName = cell.getStringCellValue();
	                	department = departmentRepository.findByUniversitySeqAndName(university.getSeq(), departmentName);
	                	if(department != null) {
	                		studentUpload.setDepartmentSeq(department.getSeq());
	                		studentUpload.setDepartmentName(department.getName());
	                		studentUploadLog.setDepartmentName(studentUpload.getMajorName());	
	                		student.setDepartment(department);
	                	}	                	
	                }	                
	                
	                //7-학번
	                cell = row.getCell(7);
	                if(cell != null) {
	                	if(cell.getCellType() == CellType.NUMERIC) {	                		
	                		studentUpload.setStudentNo(String.valueOf((int)cell.getNumericCellValue()));
	                	} else if(cell.getCellType() == CellType.STRING) {
	                		studentUpload.setStudentNo(cell.getStringCellValue());  
	                	}
	                	student.setStudentNo(studentUpload.getStudentNo());
	                	studentUploadLog.setStudentNo(studentUpload.getStudentNo());	     	
	                }	
	                
	                
	                //6-학년
	                cell = row.getCell(6);
	                if(cell != null) {	                	
	                	if(cell.getCellType() == CellType.NUMERIC) {	                		
	                		studentUpload.setGrade(String.valueOf((int)cell.getNumericCellValue()));
	                	} else if(cell.getCellType() == CellType.STRING) {
	                		studentUpload.setGrade(cell.getStringCellValue());  
	                	}
	                	student.setGrade(studentUpload.getGrade());
	                	studentUploadLog.setGrade(studentUpload.getGrade());	  
	                }
	               
	               
	                //9-생년월일
	                cell = row.getCell(9);
	                if(cell != null) {
	                	if(cell.getCellType() == CellType.NUMERIC) {	                		
	                		studentUpload.setRegistrationNo(String.valueOf((int)cell.getNumericCellValue()));
	                	} else if(cell.getCellType() == CellType.STRING) {
	                		studentUpload.setRegistrationNo(cell.getStringCellValue()); 
	                	}
	                	student.setRegistrationNo(studentUpload.getRegistrationNo());
	                	studentUploadLog.setRegistrationNo(studentUpload.getRegistrationNo());	                	
	                }
	                
	                //10-성별
	                cell = row.getCell(10);
	                if(cell != null) {	    
	                	if("남".equals(cell.getStringCellValue())) {
	                		studentUpload.setGender(0);
	                		studentUpload.setMilitary(1);
	                	} else if("여".equals(cell.getStringCellValue())) {
	                		studentUpload.setGender(1);
	                		studentUpload.setMilitary(3);
	                	} else {
	                		studentUpload.setGender(2);
	                		studentUpload.setMilitary(3);
	                	}
	                	student.setGender(studentUpload.getGender());
	                	studentUploadLog.setGender(studentUpload.getGender());	                	
	                	student.setMilitary(studentUpload.getMilitary());
	                	studentUploadLog.setMilitary(studentUpload.getMilitary());
	                }
	                
	                //11-연락처
	                cell = row.getCell(11);
	                if(cell != null) {	                	
	                	studentUpload.setPhone(cell.getStringCellValue());
	                	student.setPhone(studentUpload.getPhone());
	                	studentUploadLog.setPhone(studentUpload.getPhone());
	                }
	                
	                //12-이메일
	                cell = row.getCell(12);
	                //공백체크
	                if(cell == null || "".equalsIgnoreCase(cell.getStringCellValue())) {
	                	if(cell != null) studentUploadLog.setEmail(cell.getStringCellValue());
	                	studentUploadLog.setErrorCode(301);
                		message="student excel upload row error row(" + i +"), col(11) " + " email is empty ";	                		
                		studentUploadLog.setErrorMessage(message);
                		studentUploadLogRepository.save(studentUploadLog);
                		abnormalCount++;
                		continue;
	                } else {	
	                	email = cell.getStringCellValue().trim();
	                	
	                	if(email == null || "".equals(email)) {
	                		Integer errorCode =302;
	                		message="student excel upload error row(" + i +"), col(11)  " + " email is empty";
	                		
                			studentUploadLog.setErrorCode(errorCode);            			
                			studentUploadLog.setErrorMessage(message);
                			LOG.error(message);	                			
                			studentUploadLogRepository.save(studentUploadLog);
                			studentUploadLogRepository.refresh(studentUploadLog);	 
                			abnormalCount++;
	                		continue;
	                	 
	                	} else {
	                		
	                		//동일 신 프로그램 코드 체크	                		
	                		if(studentRepository.findById(email) != null){	                			
	                			Integer errorCode =303;
	                			message="student excel upload error row(" + i +"), col(11)  " + " email is dupuldated ";
		                		
	                			studentUploadLog.setErrorCode(errorCode);            			
	                			studentUploadLog.setErrorMessage(message);
	                			LOG.error(message);	                			
	                			studentUploadLogRepository.save(studentUploadLog);
	                			studentUploadLogRepository.refresh(studentUploadLog);
	                			abnormalCount++;
	                			continue;
	                		
	                		}

	                	}
	                	
	                	
	                	//이에일 정규식 체크
	                	if(!RegexUitls.isEmail(email)) {
	                		studentUploadLog.setEmail(email);
	                		studentUploadLog.setErrorCode(304);
	                		message="student excel upload row error row(" + i +"), col(11)" + " email is invalid";	                		
	                		studentUploadLog.setErrorMessage(message);
	                		studentUploadLogRepository.save(studentUploadLog);
	                		abnormalCount++;
	                		continue;
	                	} else {	                		
	                		
	                		studentUpload.setEmail(email);	                		
	                		student.setEmail(studentUpload.getEmail());
		                	studentUploadLog.setEmail(studentUpload.getEmail());
		                	
		                	//기존 이메일 중복체크
		                	StudentUpload chkDuplicateStudentUpload = studentUploadRepository.findByEmail(studentUpload.getEmail());
		                	if(chkDuplicateStudentUpload!=null) {
		                		studentUploadLog.setErrorCode(305);
		                		//row(" + row.getRowNum() + 1 +")" + " col(" + cell.getColumnIndex() + 1 +")
		                		message="student excel upload error row(" + i +"), col(11)  " + " email is dupuldated(university : " + chkDuplicateStudentUpload.getUniversityName() + ", name : "+ chkDuplicateStudentUpload.getName() + ")";
		                		LOG.error(message);
		                		studentUploadLog.setErrorMessage(message);
		                		studentUploadLogRepository.save(studentUploadLog);
		                		abnormalCount++;
		                		continue;
		                	}
		                	studentUpload.setId(email);		//이메일로 ID 함께 지정
		                	//UUID uuid = UUID.randomUUID();	
		                	//student.setPassword(uuid.toString());		//초기 비밀번호 지정-랜덤문자열
		                	//초기비밀번호 생년월일로 셋팅
		                	if(student.getRegistrationNo() != null && student.getRegistrationNo().length() == 6) {
		                		
		                		if(NumberUtils.isNumeric(student.getRegistrationNo())) {		                			
		                			student.setPassword(student.getRegistrationNo());		//비밀번호 생년월일셋팅		                			
		                		} else {
		                			student.setPassword("0000");		//초기 비밀번호 지정-랜덤문자열
		                		}
		                	} else {
		                		student.setPassword("0000");		//초기 비밀번호 지정-랜덤문자열
		                	}
		                		                		
		                	bCryptHelper.SetStudentPW(student);
		                	student.setId(studentUpload.getId());	//email로 id 셋팅
		                	student.setPasswordStatus(1);			//비밀번호 최초 셋팅 필요
		                	student.setCertificationStatus(0);		//미인증 상태
		                	studentUploadLog.setId(studentUpload.getId());
	                	}

	                }
	                student.setLevel(authLevel);
	                
	                //담당자 인증 처리
	                student.setCertificationStaff(staff);					
	                student.setCertificationStatus(3);						
	                student.setCertificationLastUpdated(new Date());
	                
	                studentUpload = studentUploadRepository.save(studentUpload);
	        		studentUploadRepository.refresh(studentUpload);
	        		student = studentRepository.save(student);
	        		studentRepository.refresh(student);
	
	        		normalCount++;
            	} catch (Exception e) {
            		LOG.debug("getStudentUploadSeq : " + studentUploadLog.getStudentUploadSeq());
            		//message="StudentUpload excel upload error row(" + i +")" + " col(" + (cell != null ? "" : cell.getColumnIndex()) +") ";//  + e.getMessage();
            		message="StudentUpload excel upload error row(" + i +")" + " col(" + cell != null && cell.getColumnIndex() < 0 ? "" : (cell != null ? cell.getColumnIndex() : "null") +") ";//  + e.getMessage();
            		studentUploadLog.setErrorCode(312);
            		studentUploadLog.setErrorMessage(message);
            		studentUploadLogRepository.save(studentUploadLog);
            		LOG.error(message);
            	    e.printStackTrace();
                    abnormalCount++;
				}
                
            }
        } catch (Exception e) {
            e.printStackTrace();
            LOG.error("student excel upload error : " + e.getMessage());
        }
        LOG.info("student excel upload end <<<<<<<<<<<<<<<<<<<<< ");
       
        rtnMessage = "정상 등록 건  : " + normalCount + ", 비정상 등록 건 : " + abnormalCount;
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)
				.body(rtnMessage);
        
	}

	@Override
	public StudentUploadDto getOneById(String id) {
		
		StudentUpload studentUpload =  studentUploadRepository.findById(id);
		
		StudentUploadDto dto = new StudentUploadDto(studentUpload.getSeq(), studentUpload.getOriginalSeq(),
				studentUpload.getUniversitySeq(), studentUpload.getUniversityCode(), studentUpload.getUniversityName(),
				studentUpload.getCourseSeq(), studentUpload.getCourseCode(), studentUpload.getCourseName(),
				studentUpload.getDepartmentSeq(), studentUpload.getDepartmentName(), 
				studentUpload.getMajorName(), studentUpload.getId(), studentUpload.getPassword(),
				studentUpload.getName(), studentUpload.getNameEn(), studentUpload.getGrade(),
				studentUpload.getStudentNo(), studentUpload.getPhone(), studentUpload.getEmail(),
				studentUpload.getRegistrationNo(), studentUpload.getGender(), studentUpload.getGenderName(),
				studentUpload.getMilitary(), studentUpload.getMilitaryName(), studentUpload.getPasswordStatus(),
				studentUpload.getPasswordLastUpdated(), studentUpload.getCertificationStatus(),
				studentUpload.getCertificationLastUpdated(), studentUpload.getProgramCount(),
				studentUpload.getAnnualSeq());

		return dto;
	}

	@Override
	public StudentUploadDto getOneByEmail(String email) {
		
		StudentUpload studentUpload =  studentUploadRepository.findByEmail(email);
		
		StudentUploadDto dto = new StudentUploadDto(studentUpload.getSeq(), studentUpload.getOriginalSeq(),
				studentUpload.getUniversitySeq(), studentUpload.getUniversityCode(), studentUpload.getUniversityName(),
				studentUpload.getCourseSeq(), studentUpload.getCourseCode(), studentUpload.getCourseName(),
				studentUpload.getDepartmentSeq(), studentUpload.getDepartmentName(), studentUpload.getMajorName(),
				studentUpload.getId(), studentUpload.getPassword(), studentUpload.getName(), studentUpload.getNameEn(),
				studentUpload.getGrade(), studentUpload.getStudentNo(), studentUpload.getPhone(),
				studentUpload.getEmail(), studentUpload.getRegistrationNo(), studentUpload.getGender(),
				studentUpload.getGenderName(), studentUpload.getMilitary(), studentUpload.getMilitaryName(),
				studentUpload.getPasswordStatus(), studentUpload.getPasswordLastUpdated(),
				studentUpload.getCertificationStatus(), studentUpload.getCertificationLastUpdated(),
				studentUpload.getProgramCount(),studentUpload.getAnnualSeq());

		return dto;
	}

}
