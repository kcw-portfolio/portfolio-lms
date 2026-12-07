package com.chonnam.clu.program.controllers;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URLConnection;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chonnam.clu.config.FilePathProperties;
import com.chonnam.clu.config.ServiceModeProperties;
import com.chonnam.clu.excel.download.programs.ProgramExcelMake;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.ProgramApplyDto;
import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.repositories.StaffRepository;
import com.chonnam.clu.program.repositories.StudentRepository;
import com.chonnam.clu.program.services.ProgramApplyService;
import com.chonnam.clu.program.services.StudentService;
import com.chonnam.clu.utils.JsonUtil;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.RegexUitls;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	private final Logger LOG = LogManager.getLogger(StudentController.class);

	final String STUDENT_LIST_FILE = "학생목록";

	@Autowired
	StudentService studentService;

	@Autowired
	ProgramApplyService programApplyService;

	@Autowired
	FilePathProperties filePathProperties;

	@Autowired
	StaffRepository staffRepository;

	@Autowired
	ServiceModeProperties serviceModeProperties;

	@Autowired
	private StudentRepository studentRepository;

	// 학생 목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping(produces = "application/json")
	public <T> ResponseEntity<?> findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {
			searchParam = searchParameterSet.setParams(parameters, null, Student.DEFAULT_ORDER_STRING);
			t = studentService.findAll(searchParam, parameters);

			int paging = 0;
			if (searchParam != null && searchParam.getLimit() != null && !"".equals(searchParam.getLimit())) {
				paging = 1;
			}

			String filter = null;
			if (searchParam != null && searchParam.getFilter() != null && !"".equals(searchParam.getFilter())) {
				filter = searchParam.getFilter();
			}

			return new ResponseEntity<Object>(t, HttpStatus.OK);

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// 학생 목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping(path = "/simple", produces = "application/json")
	public <T> ResponseEntity<?> findAllSimple(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, Student.DEFAULT_ORDER_STRING);
			t = studentService.findAll(searchParam, parameters);

			int paging = 0;
			if (searchParam != null && searchParam.getLimit() != null && !"".equals(searchParam.getLimit())) {
				paging = 1;
			}

			String filter = null;
			if (searchParam != null && searchParam.getFilter() != null && !"".equals(searchParam.getFilter())) {
				filter = searchParam.getFilter();
			}
			String filterJsonString = JsonUtil.getFilterJsonString(t, filter == null ? Student.DEFAULT_FILTER : filter,
					paging);

			return new ResponseEntity<Object>(filterJsonString, HttpStatus.OK);

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// 학생 개별 조회
	@GetMapping("/{seq}")
	public StudentDto getOneBySeq(@PathVariable Long seq) {
		return studentService.getOneBySeq(seq);
	}

	// 학생 개별 조회
	@GetMapping("/ids/{id}")
	public StudentDto getOneById(@PathVariable String id) {
		return studentService.getOneById(id);
	}

	// 학생 인증 여부 검색-id(=email)
	@GetMapping("/certification/ids/{id}")
	public Boolean checkUserCertificationById(@PathVariable String id) {
		return studentService.checkUserCertificationById(id);
	}

	// 학생 입력
	@PostMapping()
	public ResponseEntity<?> insert(HttpServletRequest req, @RequestBody Student student) {
		// 아이디 - 이메일 정규식 체크
		if (!RegexUitls.isEmail(student.getId())) {
			return new ResponseEntity<>("Email format not available !!!", HttpStatus.INTERNAL_SERVER_ERROR);
		} else {

			String clientIp = NetWorkUtils.getClientIp(req);
			student.setInsertedIp(clientIp);

			return new ResponseEntity<Object>(studentService.insert(student), HttpStatus.OK);
		}

	}

	// 학생 등록 정보 검색
	@PostMapping("/exists")
	public StudentDto chekcStudentInfo(@RequestBody Map<String, String> param) {

		String name = (String) param.get("name");
		String phone = (String) param.get("phone");
		String email = (String) param.get("email");
		return studentService.chekcStudentInfo(name, phone, email);

	}

	// 학생 등록 정보 검색-id(=email)
	@PostMapping("/ids/exists")
	public Boolean checkUserById(@RequestBody Map<String, String> param) {
		String id = (String) param.get("id");
		return studentService.existsIfId(id);
	}

	// 학생 - 관리자 인증 처리
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/certification")
	public ResponseEntity<?> updateCertification(HttpServletRequest req, @RequestBody List<Long> seqList) {
		HttpSession session = req.getSession(false);

		StaffDto staffDto = null;
		Staff staff = null;
		Integer certificationStatus = 3;
		// dev 모드가 아닌경우 로그인 체크
		if (!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
			staffDto = (StaffDto) session.getAttribute("LOGIN");
			if (staffDto == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			LOG.debug("staffDto seq : " + staffDto.getSeq() + ", id : " + staffDto.getId());
			staff = staffRepository.findById(staffDto.getId());
		} else {
			// dev 모드인 경우 admin으로 셋팅
			staff = staffRepository.findById("admin");
		}

		return studentService.updateCertification(seqList, staff, certificationStatus);
	}

	// 학생 - 관리자 미인증 상태 복원
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/certification/initial")
	public ResponseEntity<?> updateNoCertification(HttpServletRequest req, @RequestBody List<Long> seqList) {
		HttpSession session = req.getSession(false);

		StaffDto staffDto = null;
		Staff staff = null;
		Integer certificationStatus = 0;
		// dev 모드가 아닌경우 로그인 체크
		if (!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
			staffDto = (StaffDto) session.getAttribute("LOGIN");
			if (staffDto == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			LOG.debug("staffDto seq : " + staffDto.getSeq() + ", id : " + staffDto.getId());
			staff = staffRepository.findById(staffDto.getId());
		} else {
			// dev 모드인 경우 admin으로 셋팅
			staff = staffRepository.findById("admin");
		}

		return studentService.updateCertification(seqList, staff, certificationStatus);
	}

	// 학생 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public <T> ResponseEntity<?> update(HttpServletRequest req, @RequestBody Student student) {
		String clientIp = NetWorkUtils.getClientIp(req);		
		
		HttpSession session = req.getSession(false);

		T t = null;
		try {

			StudentDto studentDto = null;
			Student studentOri = null;
			
			if (session == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			
			studentDto = (StudentDto) session.getAttribute("LOGIN");
			if (studentDto == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			LOG.debug("staffDto seq : " + studentDto.getSeq() + ", id : " + studentDto.getId());
			studentOri = studentRepository.findById(studentDto.getId());
			
			if (studentOri != null) {
				student.setUpdatedIp(clientIp);
				student.setUpdatedId(studentOri.getSeq());
				student.setUpdated(new Date());				
				t= (T) studentService.update(student);
				
				return new ResponseEntity<Object>(t, HttpStatus.OK);				
				
			} else {
				return new ResponseEntity<>("학생 사용자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("student update error :" + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
		
	}

	// 학생 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/ids/{id}")
	public <T> ResponseEntity<?> update(HttpServletRequest req, @PathVariable String id, @RequestBody Student student) {
		
		String clientIp = NetWorkUtils.getClientIp(req);	

		HttpSession session = req.getSession(false);

		T t = null;
		try {

			StudentDto studentDto = null;
			Student studentOri = null;
			
			if (session == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			
			studentDto = (StudentDto) session.getAttribute("LOGIN");
			if (studentDto == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			LOG.debug("staffDto seq : " + studentDto.getSeq() + ", id : " + studentDto.getId());
			studentOri = studentRepository.findById(studentDto.getId());
			
			if (studentOri != null) {
				student.setUpdatedIp(clientIp);
				student.setUpdatedId(studentOri.getSeq());
				student.setUpdated(new Date());				
				t= (T) studentService.update(id, student);
				
				return new ResponseEntity<Object>(t, HttpStatus.OK);				
				
			} else {
				return new ResponseEntity<>("학생 사용자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("student update error :" + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
		
	}
	
	// 학생 트랙완료 수정
		@IsAuth(isAuth = Auth.AUTH)
		@PutMapping("/complete/{seq}")
		public <T> ResponseEntity<?> update(HttpServletRequest req, @PathVariable String seq) {
			
			String clientIp = NetWorkUtils.getClientIp(req);	

			HttpSession session = req.getSession(false);
			
			Integer use_class = null;
			
			int count = 0;

			try {
			
				StudentDto studentResult = null;
				Student studentOri = null;
				Student studentUpdate = null;
				
				if (session == null) {
					return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
				}
				
				String[] arr = seq.split(",");
				
				for(int i = 0; i < arr.length; i++) {
					studentOri = studentRepository.findBySeq(Long.parseLong(arr[i]));
					studentUpdate = studentRepository.findBySeq(Long.parseLong(arr[i]));
					
					if (studentOri != null) {
						use_class = studentOri.getUseClass();
						if(studentUpdate != null && use_class != null && use_class != 0) {
							studentUpdate.setUseClass(0);
							studentResult = studentService.updates(Long.parseLong(arr[i]), studentUpdate);
						}
//						student.setUpdatedIp(clientIp);
//						student.setUpdatedId(studentOri.getSeq());
//						student.setUpdated(new Date());	
						if(studentResult != null) {	
							count += 1;
						}
					}
				}
				return new ResponseEntity<>("총 "+count+" 건 성공하였습니다.", HttpStatus.OK);
			} catch (Exception e) {
				e.printStackTrace();
				LOG.error("student useClass update error :" + e.getMessage());
				return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
			}
			
		}

	// 학생 온라인 신청 취소
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/onlinecancel/{seq}/programs/{programSeq}")
	public ResponseEntity<?> updateOnlineCancel(@PathVariable Long seq, @PathVariable Long programSeq) {
		return studentService.updateOnlineCancel(seq, programSeq);
	}

	// 학생 개별, 다중 삭제 (삭제여부) - 참여 희망 프로그램 존재시 삭제 안됨
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/noforce/{seqs}")
	public ResponseEntity<?> delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		List<String> idList = null;
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		// 삭제 가능 여부 체크 및 불가능 seqList 반환
		idList = studentService.checkDeletable(seqList);
		if (idList != null && idList.size() > 0) {
			return new ResponseEntity<Object>(idList, HttpStatus.OK);
		} else {
			studentService.delete(seqList);
			return new ResponseEntity<Object>("Success Delete Student...", HttpStatus.OK);
		}

	}

	// 학생 개별, 다중 강제 삭제(참여희망프로그램 포함 삭제) (삭제여부)
	@DeleteMapping("/{seqs}")
	@IsAuth(isAuth = Auth.AUTH)
	public ResponseEntity<?> deleteForce(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		Integer normalCount = 0;
		Integer abNormalCount = 0;
		String rtnMessage = "";
		for (int i = 0; i < arr.length; i++) {
			seqList = new ArrayList<Long>();
			LOG.debug("arr : " + arr[i]);
			seqList.add(Long.parseLong(arr[i]));
			try {
				Student student = studentRepository.findBySeq(Long.parseLong(arr[i]));
				if (student != null) {
					// 인증 상태 체크(미인증 상태시만 삭제 가능)
					LOG.debug("student.getCertificationStatus() : " + student.getCertificationStatus());
					if (student.getCertificationStatus() != null && student.getCertificationStatus() > 0) {
						abNormalCount++;
						continue;
					}
					studentService.deleteForce(seqList);
					normalCount++;
				} else {
					abNormalCount++;
				}
			} catch (Exception e) {
				e.printStackTrace();
				LOG.error("delete student error :  " + e.getMessage());
				abNormalCount++;
			}
		}
		// return studentService.deleteForce(seqList);
		rtnMessage = "삭제 성공  : [" + normalCount + "] 건, 삭제 실패  : [" + abNormalCount + "] 건";
		return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(rtnMessage);
	}

	//학생 이수증 출력-엑셀용(구버전)
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/certificate/{programSeq}/{studentSeq}/print")
	public ResponseEntity<Resource> printCertificateDoc(@PathVariable Long programSeq, @PathVariable Long studentSeq,
			HttpServletRequest request) throws MalformedURLException {

		ProgramApplyDto programApply = programApplyService.getProgramSeqAndStudentSeq(programSeq, studentSeq);
		ProgramExcelMake programExcelMake = new ProgramExcelMake();
		String filePath = programExcelMake.createCertificateDoc(filePathProperties, programApply);

		Resource resource = null;
		Path path = Paths.get(filePath);
		resource = new UrlResource(path.toUri());
		LOG.info("path: " + path.toAbsolutePath().toString());
		File file = new File(path.toAbsolutePath().toString());
		String mimeType = URLConnection.guessContentTypeFromName(file.getName());
		if (mimeType == null) {
			mimeType = "application/octet-stream";
		}
		HttpHeaders headers = new HttpHeaders();
		headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"");
		headers.setCacheControl("no-cache");
		headers.setContentType(MediaType.parseMediaType(mimeType));
		return new ResponseEntity<>(resource, headers, HttpStatus.OK);
	}

	@PutMapping("/agreements/{seq}")
	public StudentDto changeAgreeMentState(@PathVariable final Long seq){
		return studentService.changeAgreementStatus(seq);
	}

}
