package com.chonnam.clu.program.services.Impl;

import static java.util.Objects.nonNull;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.chonnam.clu.config.FilePathProperties;
import com.chonnam.clu.excel.download.programs.ProgramExcelMake;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.models.AuthLevel;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.models.StudentHopeProgram;
import com.chonnam.clu.program.repositories.AnnualRepository;
import com.chonnam.clu.program.repositories.AuthLevelRepository;
import com.chonnam.clu.program.repositories.CommonCodeRepository;
import com.chonnam.clu.program.repositories.ProgramApplyRepository;
import com.chonnam.clu.program.repositories.StudentRepository;
import com.chonnam.clu.program.services.ProgramService;
import com.chonnam.clu.program.services.StudentService;
import com.chonnam.clu.utils.BCryptHelper;
import com.chonnam.clu.utils.Base64ToImgDecoder;
import com.chonnam.clu.utils.CourseUtils;
import com.chonnam.clu.utils.HopeProgramUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.UpdateUtil;

@Service
public class StudentServiceImpl implements StudentService {

	private final Logger LOG = LogManager.getLogger(StudentServiceImpl.class);

	@Autowired
	private StudentRepository studentRepository;
	@Autowired
	private AuthLevelRepository authLevelRepository;

	private BCryptHelper bCryptHelper = new BCryptHelper();
	
	@Autowired
	private FilePathProperties propFilePath;
	
	@Autowired
	private CommonCodeRepository commonCodeRepository;
	
	@Autowired
	private ProgramApplyRepository programApplyRepository;
	
	@Autowired
	private ProgramService programService;
	
	@Autowired
	private AnnualRepository annualRepository;

	@Override
	public <T> T findAll(SearchParam searchParam, Map<String, String> parameters) {
		T t = studentRepository.findAll(searchParam, parameters);
		return t;
	}

	@Override
	public StudentDto getOneById(String id) {
		Student student = studentRepository.findById(id);
		List<CommonCode> studentHopeProgramCodes = makeStudentHopeProgramSeq(student.getStudentHopePrograms());		
		student.setStudentHopeProgramList(HopeProgramUtils.makeHopeProgramList("student",student.getStudentHopePrograms()));		
		
		StudentDto dto = new StudentDto(student.getSeq(), student.getId(), student.getPassword(),
				student.getRegistrationNo(), student.getName(), student.getNameEn(), student.getStudentNo(),
				student.getPhone(), student.getEmail(), student.getMilitary(), student.getMilitaryName(),
				student.getZipCode(), student.getAddress(), student.getAddressDetail(), student.getGrade(),
				student.getGender(), student.getGenderName(), student.getLevel(), student.getUniversitySeq(),
				student.getUniversityCode(), student.getUniversityName(), student.getCourse(), student.getCourseSeq(),
				student.getCourseCode(), student.getCourseName(), student.getDepartment(), student.getDepartmentName(),
				student.getMajorName(), student.getEmployment(), student.getEmploymentName(),
				student.getImageHeadShot(), student.getImageSign(), student.getAgreementDate(), student.getAgreement(),
				student.getComment(), student.getPasswordStatus(), student.getPasswordStatusName(),
				student.getPasswordLastUpdated(), student.getCertificationStatus(),
				student.getCertificationStatusName(), student.getCertificationLastUpdated(),
				student.getCertificationStaff(), student.getStudentHopePrograms(), studentHopeProgramCodes,
				student.getStudentHopeProgramList(), student.getAnnual(),
				student.getNote(), student.getUseClass(), student.getInserted(), student.getInsertedId(),
				student.getInsertedIp(), student.getUpdated(), student.getUpdatedId(), student.getUpdatedIp());
		return dto;
	}

	@Override
	public StudentDto getOneBySeq(Long seq) {
		Student student = studentRepository.getOne(seq);
		StudentDto dto = null;

		if (student != null) {
			
			List<CommonCode> studentHopeProgramCodes =  makeStudentHopeProgramSeq(student.getStudentHopePrograms());
			student.setStudentHopeProgramList(HopeProgramUtils.makeHopeProgramList("student",student.getStudentHopePrograms()));		
			
			dto = new StudentDto(student.getSeq(), student.getId(), student.getPassword(),
					student.getRegistrationNo(), student.getName(), student.getNameEn(), student.getStudentNo(),
					student.getPhone(), student.getEmail(), student.getMilitary(), student.getMilitaryName(),
					student.getZipCode(), student.getAddress(), student.getAddressDetail(), student.getGrade(),
					student.getGender(), student.getGenderName(), student.getLevel(), student.getUniversitySeq(),
					student.getUniversityCode(), student.getUniversityName(), student.getCourse(), student.getCourseSeq(),
					student.getCourseCode(), student.getCourseName(), student.getDepartment(), student.getDepartmentName(),
					student.getMajorName(), student.getEmployment(), student.getEmploymentName(),
					student.getImageHeadShot(), student.getImageSign(), student.getAgreementDate(), student.getAgreement(),
					student.getComment(), student.getPasswordStatus(), student.getPasswordStatusName(),
					student.getPasswordLastUpdated(), student.getCertificationStatus(),
					student.getCertificationStatusName(), student.getCertificationLastUpdated(),
					student.getCertificationStaff(), student.getStudentHopePrograms(), studentHopeProgramCodes,
					student.getStudentHopeProgramList(), student.getAnnual(),
					student.getNote(), student.getUseClass(), student.getInserted(), student.getInsertedId(),
					student.getInsertedIp(), student.getUpdated(), student.getUpdatedId(), student.getUpdatedIp());
		}

		return dto;
	}

	@Override
	public StudentDto chekcStudentInfo(String name, String phone, String email) {
		Student student = studentRepository.chekcStudentInfo(name, phone, email);
		StudentDto dto = null;

		if (student != null) {
			
			List<CommonCode> studentHopeProgramCodes =  makeStudentHopeProgramSeq(student.getStudentHopePrograms());
			student.setStudentHopeProgramList(HopeProgramUtils.makeHopeProgramList("student",student.getStudentHopePrograms()));		
			
			dto = new StudentDto(student.getSeq(), student.getId(), student.getPassword(),
					student.getRegistrationNo(), student.getName(), student.getNameEn(), student.getStudentNo(),
					student.getPhone(), student.getEmail(), student.getMilitary(), student.getMilitaryName(),
					student.getZipCode(), student.getAddress(), student.getAddressDetail(), student.getGrade(),
					student.getGender(), student.getGenderName(), student.getLevel(), student.getUniversitySeq(),
					student.getUniversityCode(), student.getUniversityName(), student.getCourse(), student.getCourseSeq(),
					student.getCourseCode(), student.getCourseName(), student.getDepartment(), student.getDepartmentName(),
					student.getMajorName(), student.getEmployment(), student.getEmploymentName(),
					student.getImageHeadShot(), student.getImageSign(), student.getAgreementDate(), student.getAgreement(),
					student.getComment(), student.getPasswordStatus(), student.getPasswordStatusName(),
					student.getPasswordLastUpdated(), student.getCertificationStatus(),
					student.getCertificationStatusName(), student.getCertificationLastUpdated(),
					student.getCertificationStaff(), student.getStudentHopePrograms(), studentHopeProgramCodes,
					student.getStudentHopeProgramList(), student.getAnnual(),
					student.getNote(), student.getUseClass(), student.getInserted(), student.getInsertedId(),
					student.getInsertedIp(), student.getUpdated(), student.getUpdatedId(), student.getUpdatedIp());
		}

		return dto;

	}

	@Override
	public Boolean checkLogin(String id, String password) {
		boolean pass = false;
		Student student = studentRepository.findById(id);
		if (student != null) {
			pass = bCryptHelper.isMatch(password, student.getPassword());			
		} else {
		}
		return pass;
	}

	@Override
	public Boolean existsIfId(String id) {
		Boolean value = studentRepository.existsIfId(id);
		return value;
	}

	@Override
	public Boolean checkUserCertificationById(String id) {
		Boolean value = studentRepository.checkUserCertificationById(id);
		return value;
	}
	
	public ResponseEntity<?> updateCertification(List<Long> seqList, Staff staff, Integer certificationStatus) {
		UpdateUtil updateUtil = new UpdateUtil();
		Date currentDate = new Date();
		try {
			
			//학생 인증 처리 결과(0:인증 자료 없음, 1:인증 자료 있음)		
			Integer result = studentRepository.updateCertification(seqList, staff, certificationStatus);
			if(result >=0) {				
				return new ResponseEntity<Object>("Success Certification Prcossing [" + result + " 건] ......", HttpStatus.OK);
			} else {
				return new ResponseEntity<Object>("Error Certification Prcossing ......", HttpStatus.INTERNAL_SERVER_ERROR);					
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("CertificationPrcossing error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	
	@Override
	public StudentDto insert(Student student) {
		student.setUseClass(1);		
		student.setInserted(new Date());		
		student.setAgreementDate(new Date());		//정보제공 동의 일자 셋팅
		student.setCertificationStatus(0);			//기본 미인증 상태로 등록
		
		AuthLevel authLevel = authLevelRepository.findById(1L); // authLevel 1(학생)로 셋팅
		student.setLevel(authLevel);
		//과정 정보 셋팅
		if(student.getCourseSeq()!=null && !"".equals(student.getCourseSeq())) {
			student.setCourseCode(CourseUtils.makeCourseString(student.getCourseSeq(),0,1));
			student.setCourseName(CourseUtils.makeCourseString(student.getCourseSeq(),0,2));
		}
		
		//현재시간 비교하여 차년도 정보 자동 셋팅
		Date currentDate = new Date();
		Annual annual  = annualRepository.findByCurrentDate(currentDate);
		if(annual != null) {
			student.setAnnual(annual);
		} else {		
			return null;
		}
		
		//student.setUseClass(1);
		//student.setInserted(new Date());
		bCryptHelper.SetStudentPW(student);
		student = studentRepository.save(student);
		studentRepository.refresh(student);
		
		//등록자 업데이트 처리 작업-----------------------------------
		Student resultStudnet = studentRepository.findById(student.getId());
		student.setInsertedId(resultStudnet.getSeq());
		student = studentRepository.save(student);
		studentRepository.refresh(student);
		//---------------------------------------------------
		
		List<CommonCode> studentHopeProgramCodes =  makeStudentHopeProgramSeq(student.getStudentHopePrograms());
		student.setStudentHopeProgramList(HopeProgramUtils.makeHopeProgramList("student",student.getStudentHopePrograms()));		
		
		StudentDto dto = new StudentDto(student.getSeq(), student.getId(), student.getPassword(),
				student.getRegistrationNo(), student.getName(), student.getNameEn(), student.getStudentNo(),
				student.getPhone(), student.getEmail(), student.getMilitary(), student.getMilitaryName(),
				student.getZipCode(), student.getAddress(), student.getAddressDetail(), student.getGrade(),
				student.getGender(), student.getGenderName(), student.getLevel(), student.getUniversitySeq(),
				student.getUniversityCode(), student.getUniversityName(), student.getCourse(), student.getCourseSeq(),
				student.getCourseCode(), student.getCourseName(), student.getDepartment(), student.getDepartmentName(),
				student.getMajorName(), student.getEmployment(), student.getEmploymentName(),
				student.getImageHeadShot(), student.getImageSign(), student.getAgreementDate(), student.getAgreement(),
				student.getComment(), student.getPasswordStatus(), student.getPasswordStatusName(),
				student.getPasswordLastUpdated(), student.getCertificationStatus(),
				student.getCertificationStatusName(), student.getCertificationLastUpdated(),
				student.getCertificationStaff(), student.getStudentHopePrograms(), studentHopeProgramCodes,
				student.getStudentHopeProgramList(), student.getAnnual(),
				student.getNote(), student.getUseClass(), student.getInserted(), student.getInsertedId(),
				student.getInsertedIp(), student.getUpdated(), student.getUpdatedId(), student.getUpdatedIp());
		return dto;
	}

	@Override
	public StudentDto update(Student student) {
		UpdateUtil updateUtil = new UpdateUtil();
		
		//과정 정보 셋팅
		if(student.getCourseSeq()!=null && !"".equals(student.getCourseSeq())) {
			student.setCourseCode(CourseUtils.makeCourseString(student.getCourseSeq(),0,1));
			student.setCourseName(CourseUtils.makeCourseString(student.getCourseSeq(),0,2));
		}
		
		// dynamic update start
		//Student existing = studentRepository.getOne(student.getSeq());
		Student existing = studentRepository.findBySeq(student.getSeq());
		//existing.setUpdated(new Date());
		if (student.getPassword() != null)
			bCryptHelper.SetStudentPW(existing);
		
		
		

		updateUtil.copyNonNullProperties(student, existing);
		// dynamic update end
		student = studentRepository.save(existing);
		studentRepository.refresh(student);
		
		List<CommonCode> studentHopeProgramCodes =  makeStudentHopeProgramSeq(student.getStudentHopePrograms());
		student.setStudentHopeProgramList(HopeProgramUtils.makeHopeProgramList("student",student.getStudentHopePrograms()));		
		
		StudentDto dto = new StudentDto(student.getSeq(), student.getId(), student.getPassword(),
				student.getRegistrationNo(), student.getName(), student.getNameEn(), student.getStudentNo(),
				student.getPhone(), student.getEmail(), student.getMilitary(), student.getMilitaryName(),
				student.getZipCode(), student.getAddress(), student.getAddressDetail(), student.getGrade(),
				student.getGender(), student.getGenderName(), student.getLevel(), student.getUniversitySeq(),
				student.getUniversityCode(), student.getUniversityName(), student.getCourse(), student.getCourseSeq(),
				student.getCourseCode(), student.getCourseName(), student.getDepartment(), student.getDepartmentName(),
				student.getMajorName(), student.getEmployment(), student.getEmploymentName(),
				student.getImageHeadShot(), student.getImageSign(), student.getAgreementDate(), student.getAgreement(),
				student.getComment(), student.getPasswordStatus(), student.getPasswordStatusName(),
				student.getPasswordLastUpdated(), student.getCertificationStatus(),
				student.getCertificationStatusName(), student.getCertificationLastUpdated(),
				student.getCertificationStaff(), student.getStudentHopePrograms(), studentHopeProgramCodes,
				student.getStudentHopeProgramList(), student.getAnnual(),
				student.getNote(), student.getUseClass(), student.getInserted(), student.getInsertedId(),
				student.getInsertedIp(), student.getUpdated(), student.getUpdatedId(), student.getUpdatedIp());
		return dto;
	}

	@Override
	public StudentDto update(String id, Student student) {
		UpdateUtil updateUtil = new UpdateUtil();
		
		//과정 정보 셋팅
		if(student.getCourseSeq()!=null && !"".equals(student.getCourseSeq())) {
			student.setCourseCode(CourseUtils.makeCourseString(student.getCourseSeq(),0,1));
			student.setCourseName(CourseUtils.makeCourseString(student.getCourseSeq(),0,2));
		}
				
		// dynamic update start
		Student existing = studentRepository.findById(id);
		//existing.setUpdated(new Date());
		if (student.getPassword() != null)
			bCryptHelper.SetStudentPW(existing);
		updateUtil.copyNonNullProperties(student, existing);
		// dynamic update end
		student = studentRepository.save(existing);
		studentRepository.refresh(student);
		
		List<CommonCode> studentHopeProgramCodes =  makeStudentHopeProgramSeq(student.getStudentHopePrograms());
		student.setStudentHopeProgramList(HopeProgramUtils.makeHopeProgramList("student",student.getStudentHopePrograms()));		
		
		StudentDto dto = new StudentDto(student.getSeq(), student.getId(), student.getPassword(),
				student.getRegistrationNo(), student.getName(), student.getNameEn(), student.getStudentNo(),
				student.getPhone(), student.getEmail(), student.getMilitary(), student.getMilitaryName(),
				student.getZipCode(), student.getAddress(), student.getAddressDetail(), student.getGrade(),
				student.getGender(), student.getGenderName(), student.getLevel(), student.getUniversitySeq(),
				student.getUniversityCode(), student.getUniversityName(), student.getCourse(), student.getCourseSeq(),
				student.getCourseCode(), student.getCourseName(), student.getDepartment(), student.getDepartmentName(),
				student.getMajorName(), student.getEmployment(), student.getEmploymentName(),
				student.getImageHeadShot(), student.getImageSign(), student.getAgreementDate(), student.getAgreement(),
				student.getComment(), student.getPasswordStatus(), student.getPasswordStatusName(),
				student.getPasswordLastUpdated(), student.getCertificationStatus(),
				student.getCertificationStatusName(), student.getCertificationLastUpdated(),
				student.getCertificationStaff(), student.getStudentHopePrograms(), studentHopeProgramCodes,
				student.getStudentHopeProgramList(), student.getAnnual(),
				student.getNote(), student.getUseClass(), student.getInserted(), student.getInsertedId(),
				student.getInsertedIp(), student.getUpdated(), student.getUpdatedId(), student.getUpdatedIp());
		return dto;
	}
	
	@Override
	public StudentDto updates(Long seq, Student student) {
		UpdateUtil updateUtil = new UpdateUtil();
		
		
		//과정 정보 셋팅
		if(student.getCourseSeq()!=null && !"".equals(student.getCourseSeq())) {
			student.setCourseCode(CourseUtils.makeCourseString(student.getCourseSeq(),0,1));
			student.setCourseName(CourseUtils.makeCourseString(student.getCourseSeq(),0,2));
		}
		
			// dynamic update start
			Student existing = studentRepository.findBySeq(seq);
			//existing.setUpdated(new Date());
//			if (student.getPassword() != null)
//				bCryptHelper.SetStudentPW(existing);
			updateUtil.copyNonNullProperties(student, existing);
			// dynamic update end

			student = studentRepository.save(existing);
			studentRepository.refresh(student);
			
			List<CommonCode> studentHopeProgramCodes =  makeStudentHopeProgramSeq(student.getStudentHopePrograms());
			student.setStudentHopeProgramList(HopeProgramUtils.makeHopeProgramList("student",student.getStudentHopePrograms()));		
			
			StudentDto dto = new StudentDto(student.getSeq(), student.getId(), student.getPassword(),
					student.getRegistrationNo(), student.getName(), student.getNameEn(), student.getStudentNo(),
					student.getPhone(), student.getEmail(), student.getMilitary(), student.getMilitaryName(),
					student.getZipCode(), student.getAddress(), student.getAddressDetail(), student.getGrade(),
					student.getGender(), student.getGenderName(), student.getLevel(), student.getUniversitySeq(),
					student.getUniversityCode(), student.getUniversityName(), student.getCourse(), student.getCourseSeq(),
					student.getCourseCode(), student.getCourseName(), student.getDepartment(), student.getDepartmentName(),
					student.getMajorName(), student.getEmployment(), student.getEmploymentName(),
					student.getImageHeadShot(), student.getImageSign(), student.getAgreementDate(), student.getAgreement(),
					student.getComment(), student.getPasswordStatus(), student.getPasswordStatusName(),
					student.getPasswordLastUpdated(), student.getCertificationStatus(),
					student.getCertificationStatusName(), student.getCertificationLastUpdated(),
					student.getCertificationStaff(), student.getStudentHopePrograms(), studentHopeProgramCodes,
					student.getStudentHopeProgramList(), student.getAnnual(),
					student.getNote(), student.getUseClass(), student.getInserted(), student.getInsertedId(),
					student.getInsertedIp(), student.getUpdated(), student.getUpdatedId(), student.getUpdatedIp());
				
		return dto;
	}
	

	//학생 개별 온라인 신청 취소
	@Override
	public ResponseEntity<?> updateOnlineCancel(Long seq, Long programSeq) {
		UpdateUtil updateUtil = new UpdateUtil();
		Date currentDate = new Date();
		try {
			
			//프로그램 신청정보에서 해당 학생 정보 삭제(0:삭제자료 없음, 1:삭제자료 있음)		
			Integer result = programApplyRepository.deleteByStudentAndProgram(seq, programSeq);
			
			//프로그램 신청 상태 변경-기간 마감이 끝나지 않은 자료의 경우 학생 취소시 마감 상태(1) 의 자료를 접수상태(0) 로 변경
			programService.updateStatus(programSeq, 1, 0, currentDate);
			return new ResponseEntity<Object>("Success Online Cancel......", HttpStatus.OK);
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("OnlineCancel error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@Override
	public List<String> checkDeletable(List<Long> seqList) {
		return studentRepository.checkDeletable(seqList);
	}
	
	
	@Override
	public void delete(List<Long> seqList) {
		studentRepository.delete(seqList);
	}
	
	@Override
	public Integer deleteForce(List<Long> seqList) {
		return studentRepository.deleteForce(seqList);
	}

	@Override
	public Resource excelPrint(Long seq) {
		Base64ToImgDecoder b2i = new Base64ToImgDecoder();
		ProgramExcelMake programExcelMake = new ProgramExcelMake();
		
		Student student = studentRepository.getOne(seq);		
		
		String[] arr = new String[2];
		
		Resource resource = null;
		
		try {
			//증명사진 미치 사인 이미지 없는경우 예외 처리
			if(student.getImageHeadShot() != null && student.getImageHeadShot().length()>0 ) {				
				arr[0] = b2i.decoder(propFilePath, student.getImageHeadShot(), true);
			}
			//증명사진 미치 사인 이미지 없는경우 예외 처리
			if(student.getImageSign() != null && student.getImageSign().length()>0 ) {				
				arr[1] = b2i.decoder(propFilePath, student.getImageSign(), false);
			}
			programExcelMake.printExcelMaking(propFilePath, student, arr);
			arr = null;
			resource = programExcelMake.download(propFilePath, student);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return resource;
	}
	
    
	/**
     * 생성한 엑셀 워크북을 컨트롤레에서 받게해줄 메소
     * @param list
     * @return
     */
	@Override
    public SXSSFWorkbook excelFileDownloadProcess(List<StudentDto> studentDtoList) {
        return this.makeSimpleFruitExcelWorkbook(studentDtoList);
    }

	/**
     * 과일 리스트를 간단한 엑셀 워크북 객체로 생성
     * @param list
     * @return 생성된 워크북
     */
    public SXSSFWorkbook makeSimpleFruitExcelWorkbook(List<StudentDto> list) {
        SXSSFWorkbook workbook = new SXSSFWorkbook();
        
        // 시트 생성
        SXSSFSheet sheet = workbook.createSheet("학생목록");
        
        //시트 열 너비 설정
        sheet.setColumnWidth(0, 1500);
        sheet.setColumnWidth(0, 3000);
        sheet.setColumnWidth(0, 3000);
        sheet.setColumnWidth(0, 1500);
        
        // 헤더 행 생
        Row headerRow = sheet.createRow(0);
        // 해당 행의 첫번째 열 셀 생성
        Cell headerCell = headerRow.createCell(0);
        headerCell.setCellValue("번호");
        // 해당 행의 두번째 열 셀 생성
        headerCell = headerRow.createCell(1);
        headerCell.setCellValue("과일이름");
        // 해당 행의 세번째 열 셀 생성
        headerCell = headerRow.createCell(2);
        headerCell.setCellValue("가격");
        // 해당 행의 네번째 열 셀 생성
        headerCell = headerRow.createCell(3);
        headerCell.setCellValue("수량");
        
        // 과일표 내용 행 및 셀 생성
        Row bodyRow = null;
        Cell bodyCell = null;
        for(int i=0; i<list.size(); i++) {
            StudentDto studentDto = list.get(i);
            
            // 행 생성
            bodyRow = sheet.createRow(i+1);
            // 데이터 번호 표시
            bodyCell = bodyRow.createCell(0);
            bodyCell.setCellValue(i + 1);
            // 데이터 이름 표시
            bodyCell = bodyRow.createCell(1);
            bodyCell.setCellValue(studentDto.getName());
            // 데이터 가격 표시
            bodyCell = bodyRow.createCell(2);
            bodyCell.setCellValue(studentDto.getStudentNo());
            // 데이터 수량 표시
            bodyCell = bodyRow.createCell(3);
            bodyCell.setCellValue(studentDto.getId());
        }
        
        return workbook;
    }
    
    //학생 참여 희망 프록그램 선택 여부 값을 프로그램 목록 리스트(사업이름+프로그램(하))에 반환
    public List<CommonCode> makeStudentHopeProgramSeq(List<StudentHopeProgram> studentHopePrograms) {
    	List<Long> studentHopeProgramSeqs = null;
    	List<CommonCode> programList = null;
    	List<CommonCode> programChildList = null;
    	try {
    		studentHopeProgramSeqs = new ArrayList<Long>();
    		programList= commonCodeRepository.findByProgramCodeList();
    		
    		for (CommonCode program : programList) {    	
    			programChildList = program.getChilds();    			
    			for (CommonCode programChild : programChildList) {   
    				
    				for (StudentHopeProgram studentHopeProgram : studentHopePrograms) {        				
        				if(programChild.getSeq() == studentHopeProgram.getHopeProgram().getSeq()) {    					
        					//studentHopeProgramSeqs.add(studentHopeProgram.getHopeProgram().getSeq());
        					programChild.setValue(1);
        				}
        			}
    			}    			
			}   		
    		
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("makeStudentHopeProgramSeq error : " + e.getMessage());
		}    	
    	return programList;
    }
  
	@Override
	public boolean checkUserPassword(StudentDto studentDto, String password) {

    	 boolean compareResult = false;
    	 BCryptHelper crypto = new BCryptHelper();
    	 Student student = studentRepository.findById(studentDto.getSeq()).orElse(null);
    	 if(nonNull(student)){

    	 	String originPassword = student.getPassword();
    	 	LOG.info("origin: "+originPassword);
    	 	compareResult= crypto.isMatch(password,originPassword);
    	 	LOG.info("target: "+password);
		 }
    	 return compareResult;
	}

	@Override
	public boolean updateUserPassword(StudentDto studentDto, String password) {

    	boolean changeResult=false;
		BCryptHelper crypto = new BCryptHelper();
		password = crypto.encrypt(password);
		Student student = studentRepository.findById(studentDto.getSeq()).orElse(null);

		if(nonNull(student)) {
			student.setPassword(password);
			studentRepository.save(student);
			studentRepository.refresh(student);
			changeResult = true;
		}
		return changeResult;
	}


	@Override
	public String findByNameAndEmail(String name, String email) {

    	String id="";
		Student student = studentRepository.getByNameAndId(name,email);
		if(nonNull(student)){
			id = student.getEmail();
		}
		return id;
	}

	@Override
	public Student findByEmailAndNameAndPhone(Map<String, String> userInfo) {

		String id = userInfo.get("id");
		String password = userInfo.get("name");
		String phone = userInfo.get("phone");

		return studentRepository.findByEmailAndNameAndPhone(id,password,phone);
	}

	@Override
	public Student updatePassword(Student student) {
		return studentRepository.save(student);
	}


	@Override
	public StudentDto changeAgreementStatus(Long seq) {

		StudentDto dto = null;
		Student student = studentRepository.findById(seq).orElse(null);
		if(nonNull(student)){
			student.changeAgreementStatus();
			studentRepository.save(student);
			studentRepository.refresh(student);


			List<CommonCode> studentHopeProgramCodes =  makeStudentHopeProgramSeq(student.getStudentHopePrograms());
			student.setStudentHopeProgramList(HopeProgramUtils.makeHopeProgramList("student",student.getStudentHopePrograms()));


			 dto = new StudentDto(student.getSeq(), student.getId(), student.getPassword(),
					student.getRegistrationNo(), student.getName(), student.getNameEn(), student.getStudentNo(),
					student.getPhone(), student.getEmail(), student.getMilitary(), student.getMilitaryName(),
					student.getZipCode(), student.getAddress(), student.getAddressDetail(), student.getGrade(),
					student.getGender(), student.getGenderName(), student.getLevel(), student.getUniversitySeq(),
					student.getUniversityCode(), student.getUniversityName(), student.getCourse(), student.getCourseSeq(),
					student.getCourseCode(), student.getCourseName(), student.getDepartment(), student.getDepartmentName(),
					student.getMajorName(), student.getEmployment(), student.getEmploymentName(),
					student.getImageHeadShot(), student.getImageSign(), student.getAgreementDate(), student.getAgreement(),
					student.getComment(), student.getPasswordStatus(), student.getPasswordStatusName(),
					student.getPasswordLastUpdated(), student.getCertificationStatus(),
					student.getCertificationStatusName(), student.getCertificationLastUpdated(),
					student.getCertificationStaff(), student.getStudentHopePrograms(), studentHopeProgramCodes,
					student.getStudentHopeProgramList(), student.getAnnual(),
					student.getNote(), student.getUseClass(), student.getInserted(), student.getInsertedId(),
					student.getInsertedIp(), student.getUpdated(), student.getUpdatedId(), student.getUpdatedIp());
		}
		return  dto;
	}

	@Override
	public List<StudentDto> findByStudentSeqList(List<Long> seqList) {
		
		seqList.sort(Comparator.comparing(Function.identity()));
		List<Student> studentList = studentRepository.findBySeqIn(seqList);
		return studentList.stream()
				.map(student ->student.toDto()).collect(Collectors.toList());
		
//		List<StudentDto> dtoList = new ArrayList<StudentDto>();
//		
//		for(Long l :seqList) {
//			Student student = studentRepository.findById(l).orElseThrow(()->new NullPointerException("seq is Null"));
//			dtoList.add(student.toDto());	
//		}
		
//		
//		LOG.info("studentList from db size: "+studentList.size());
//		return dtoList;
		

//		
//		studentList.stream().map(student->new StudentDto(
//
//				student.getSeq(), student.getId(), student.getPassword(),
//						student.getRegistrationNo(), student.getName(), student.getNameEn(), student.getStudentNo(),
//						student.getPhone(), student.getEmail(), student.getMilitary(), student.getMilitaryName(),
//						student.getZipCode(), student.getAddress(), student.getAddressDetail(), student.getGrade(),
//						student.getGender(), student.getGenderName(), student.getLevel(), student.getUniversitySeq(),
//						student.getUniversityCode(), student.getUniversityName(), student.getCourse(), student.getCourseSeq(),
//						student.getCourseCode(), student.getCourseName(), student.getDepartment(), student.getDepartmentName(),
//						student.getMajorName(), student.getEmployment(), student.getEmploymentName(),
//						student.getImageHeadShot(), student.getImageSign(), student.getAgreementDate(), student.getAgreement(),
//						student.getComment(), student.getPasswordStatus(), student.getPasswordStatusName(),
//						student.getPasswordLastUpdated(), student.getCertificationStatus(),
//						student.getCertificationStatusName(), student.getCertificationLastUpdated(),
//						student.getCertificationStaff(), student.getStudentHopePrograms(), studentHopeProgramCodes,
//						student.getStudentHopeProgramList(), student.getAnnual(),
//						student.getNote(), student.getUseClass(), student.getInserted(), student.getInsertedId(),
//						student.getInsertedIp(), student.getUpdated(), student.getUpdatedId(), student.getUpdatedIp()
//				)).collect(Collectors.toList());
//		
//		
		
	}

	@Override
	public boolean checkUseClass(String id) {
		boolean result = false;
		Student student = studentRepository.findById(id);
//		if(student != null && student.getId().equals("supervisor")) {
//			return true;
//		}
		if(student != null && student.getUseClass() == 1) {
			result = true;
		} else if(student != null && student.getUseClass() == 0) {
			result = false;
		} 
		return result;
	}
		
}

