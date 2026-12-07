package com.chonnam.clu.program.controllers;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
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

import com.chonnam.clu.config.ServiceModeProperties;
import com.chonnam.clu.file.models.ProgramChangeFile;
import com.chonnam.clu.file.models.ProgramPlanFile;
import com.chonnam.clu.file.services.ProgramChangeFileService;
import com.chonnam.clu.file.services.ProgramPlanFileService;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.ProgramChangeDto;
import com.chonnam.clu.program.dto.ProgramChangeVO;
import com.chonnam.clu.program.dto.ProgramDto;
import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.Annual;
import com.chonnam.clu.program.models.CommonSpec;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramChange;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.program.repositories.StaffRepository;
import com.chonnam.clu.program.services.AnnualService;
import com.chonnam.clu.program.services.CombineService;
import com.chonnam.clu.program.services.ModelConvertService;
import com.chonnam.clu.program.services.ProgramApplyService;
import com.chonnam.clu.program.services.ProgramChangeService;
import com.chonnam.clu.program.services.ProgramPlanBudgetService;
import com.chonnam.clu.program.services.ProgramPlanDetailService;
import com.chonnam.clu.program.services.ProgramPlanScheduleService;
import com.chonnam.clu.program.services.ProgramService;
import com.chonnam.clu.program.services.StudentService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;
import com.fasterxml.jackson.core.JsonProcessingException;

@RestController
@RequestMapping("/api/programs")
public class ProgramController {

	private final Logger LOG = LogManager.getLogger(ProgramController.class);

	@Autowired
	ProgramService programService;

	@Autowired
	StaffRepository staffRepository;

	@Autowired
	ProgramRepository programRepository;

	@Autowired
	ServiceModeProperties serviceModeProperties;

	@Autowired
	AnnualService annualService;
	
	@Autowired
	StudentService studentService;
	
	@Autowired
	ProgramChangeService programChangeService;
	
	@Autowired
	private ProgramPlanBudgetService budgetService;
	
	@Autowired
	private ProgramPlanScheduleService scheduleService;
	
	@Autowired
	private ProgramApplyService programApplyService;
	
	@Autowired
	private ProgramPlanDetailService programPlanDetailService;
	
	@Autowired
	private ProgramPlanFileService<ProgramPlanFile> programPlanFileService;
	
	@Autowired
	private ModelConvertService modelConvertService;
	
	@Autowired
	private CombineService combineService;
	
	@Autowired
	private ProgramChangeFileService programChangeFileService;
	
	
	
	// 프로그램 목록 조회
	@GetMapping()
	public <T> ResponseEntity<?> findAll(HttpServletRequest req, @RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		HttpSession session = req.getSession(false);
		try {

			searchParam = searchParameterSet.setParams(parameters, null, Program.DEFAULT_ORDER_STRING);
			t = programService.findAll(searchParam, parameters);
			return new ResponseEntity<>(t, HttpStatus.OK);			
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}

	// 프로그램 목록 조회 - 온라인신청용
	@GetMapping("/onlines")
	public <T> ResponseEntity<?> findAllOnline(HttpServletRequest req, @RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null);
			t = programService.findAllOnline(searchParam, parameters);
			return new ResponseEntity<>(t, HttpStatus.OK);	

		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}

	// 프로그램 개별 조회
	@GetMapping("/{seq}")
	public ProgramDto getOneBySeq(@PathVariable Long seq) {
		return programService.getOneBySeq(seq);
	}

	// 프로그램 개별 조회
	@GetMapping("/ids/{id}")
	public ProgramDto getOneById(@PathVariable String id) {
		return programService.getOneById(id);
	}

	// 만족도 조사 가능한 프로그램 학생별 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/satisfaction/{studentSeq}")
	public List<ProgramDto> findAllByStudentSeqAndSatisfaction(@PathVariable Long studentSeq) {
		return programService.findAllByStudentSeqAndSatisfaction(studentSeq);
	}

	// 프로그램 입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public <T> ResponseEntity<?> insert(HttpServletRequest req, @RequestBody Program program) {
		String clientIp = NetWorkUtils.getClientIp(req);
		program.setInsertedIp(clientIp);
		HttpSession session = req.getSession(false);

		try {

			StaffDto staffDto = null;
			Staff staff = null;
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

			if (staff != null) {
				program.setInsertedId(staff.getSeq());
				ProgramDto programDto = programService.insert(program);
				if (programDto != null) {
					return new ResponseEntity<Object>(programDto, HttpStatus.OK);
				} else {
					return new ResponseEntity<>("프로그램 등록중 오류가 발생 했습니다.", HttpStatus.BAD_REQUEST);
				}
			} else {
				return new ResponseEntity<>("프로그램 개설 담당자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("program insert error :" + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}

	// 프로그램 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public <T> ResponseEntity<?> update(HttpServletRequest req, @RequestBody Program program) {
		String clientIp = NetWorkUtils.getClientIp(req);

		program.setUpdatedIp(clientIp);

		HttpSession session = req.getSession(false);

		StaffDto staffDto = null;
		Staff staff = null;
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
		if (staff != null) {
			// 개설 신청인경우 개설 신청으로 처리 및 개설 신청자 셋팅
			ProgramDto program2 = programService.getOneBySeq(program.getSeq());
			if (program2.getProgramStatus() != null && (program2.getProgramStatus() == 3 || program2.getProgramStatus() == 5 || program2.getProgramStatus() > 6)) {
				return new ResponseEntity<>("수정 불가능한 상태 입니다.", HttpStatus.BAD_REQUEST);
			}
			//프로그램 상태 - 개설 신청 상태(2)
			if (program.getProgramStatus() != null && program.getProgramStatus() == 2) {
				program.setStaff(staff);
			}
			//프로그램 상태 - 미승인(4), 반려 상태(6)
			if (program2.getProgramStatus() != null && (program2.getProgramStatus() == 4 || program2.getProgramStatus() == 6)) {
				program.setProgramStatus(2);	
			}
			ProgramDto programDto = programService.update(program, null);
			if (programDto != null) {
				return new ResponseEntity<Object>(programDto, HttpStatus.OK);
			} else {
				return new ResponseEntity<>("프로그램 수정중 오류가 발생 했습니다.", HttpStatus.BAD_REQUEST);
			}
		} else {
			return new ResponseEntity<>("프로그램 개설 담당자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
		}
	}

	// 프로그램 개별 수정 - 프로그램 상태 변경
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/progress")
	public <T> ResponseEntity<?> update(HttpServletRequest req, @RequestBody Map<String, String> parameters) {
		String clientIp = NetWorkUtils.getClientIp(req);

	
		Long seq = Long.parseLong(parameters.get("seq").toString());
		Integer statusCode = Integer.parseInt(parameters.get("status").toString());
		String description = (String) parameters.get("description");
		if (seq == null || statusCode == null || statusCode < 3 || statusCode > 11) {
			return new ResponseEntity<>("프로그램 변경 정보가 잘못되었습니다.", HttpStatus.BAD_REQUEST);
		}

		Program program = new Program();
		Program programDB = programRepository.findBySeq(seq);
		if (programDB == null) {
			return new ResponseEntity<>("프로그램 정보가 잘못되었습니다.", HttpStatus.BAD_REQUEST);
		}
		program.setSeq(programDB.getSeq());
		program.setUpdatedIp(clientIp);

		HttpSession session = req.getSession(false);

		StaffDto staffDto = null;
		Staff staff = null;
		Date currentDate = new Date();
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
		if (staff != null) {

			switch (statusCode) {
			case 3: // 개설신청 -승인
				if (programDB.getProgramStatus() != 2) {
					return new ResponseEntity<>("프로그램이 개설신청 상태가 아닙니다.", HttpStatus.BAD_REQUEST);
				}
				program.setApproveStaff(staff);
				program.setApproveDate(currentDate);
				program.setApproveDescription(null);
				break;
			case 4: // 개설신청 - 미승인
				if (programDB.getProgramStatus() != 2) {
					return new ResponseEntity<>("프로그램이 개설신청 상태가 아닙니다.", HttpStatus.BAD_REQUEST);
				}
				program.setApproveStaff(staff);
				program.setApproveDate(currentDate);
				program.setApproveDescription(description);
				break;
			case 5: // 개설신청 - 접수
				if (programDB.getProgramStatus() != 3) {
					return new ResponseEntity<>("프로그램이 승인 상태가 아닙니다.", HttpStatus.BAD_REQUEST);
				}				
			
				program.setReceiptStaff(staff);
				program.setReceiptDate(currentDate);

				// 프로그램 코드 정보 반환 처리
				program.setReceiptStaff(staff);
				program.setReceiptDate(currentDate);
				program.setReceiptDescription(null);
				
				//프로그램 코드 생성 처리를 위한 추가
				program.setUniversity(programDB.getUniversity());
				program.setCourse(programDB.getCourse());
				program.setDepartment(programDB.getDepartment());
				program.setProgramParent(programDB.getProgramParent());
				
				programDB.setReceiptStaff(staff);
				programDB.setReceiptDate(currentDate);

				// 프로그램 코드 정보 반환 처리
				programDB.setReceiptStaff(staff);
				programDB.setReceiptDate(currentDate);
				programDB.setReceiptDescription(null);
				
				/* 프로그램 변경 */
				
				ProgramChangeVO vo = combineService.makeHistoryData(programDB);
				ProgramChange programChange = null;
				try {
					programChange = vo.toEntity();
					programChange.setDegree(1);
					programChange.changeStatusToNull();
					programChange.setUpdated(new Date());
					
					ProgramChangeDto dto = programChangeService.insert(programChange);
					
					programDB.changeStatusToNull();
					programService.save(programDB);
					
				} catch (JsonProcessingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				
				if(programDB.getProgramPlanFiles()!=null && programDB.getProgramPlanFiles().size() > 0) {
					List<ProgramChangeFile> programChangeFiles = programPlanFileService.move(programDB, programChange);
					programChangeFileService.saveAll(programChangeFiles);
				}

				break;
			case 6: // 개설신청 - 반려
				if (programDB.getProgramStatus() != 3) {
					return new ResponseEntity<>("프로그램이 승인 상태가 아닙니다.", HttpStatus.BAD_REQUEST);
				}
				program.setReceiptStaff(staff);
				program.setReceiptDate(currentDate);
				program.setReceiptDescription(description);
				break;

			case 8: // 취소신청 - 승인
				if (programDB.getProgramStatus() != 7) {
					return new ResponseEntity<>("프로그램이 취소신청 상태가 아닙니다.", HttpStatus.BAD_REQUEST);
				}
				program.setCancelApproveStaff(staff);
				program.setCancelApproveDate(currentDate);
				break;
			case 9: // 취소신청 - 미승인
				if (programDB.getProgramStatus() != 7) {
					return new ResponseEntity<>("프로그램이 취소신청 상태가 아닙니다.", HttpStatus.BAD_REQUEST);
				}
				program.setCancelApproveStaff(staff);
				program.setCancelApproveDate(currentDate);
				program.setCancelApproveDescription(description);
				break;
			case 10: // 취소신청 - 접수
				if (programDB.getProgramStatus() != 8) {
					return new ResponseEntity<>("프로그램이 취소승인 상태가 아닙니다.", HttpStatus.BAD_REQUEST);
				}
				program.setCancelReceiptStaff(staff);
				program.setCancelReceiptDate(currentDate);
				break;
			case 11: // 취소신청 - 반려
				if (programDB.getProgramStatus() != 8) {
					return new ResponseEntity<>("프로그램이 취소승인 상태가 아닙니다.", HttpStatus.BAD_REQUEST);
				}
				program.setCancelReceiptStaff(staff);
				program.setCancelReceiptDate(currentDate);
				program.setCancelReceiptDescription(description);
				break;
			default:
				break;
			}
			program.setProgramStatus(statusCode);
			ProgramDto programDto = programService.update(program, statusCode);
			if (programDto != null) {
				return new ResponseEntity<Object>(programDto, HttpStatus.OK);
			} else {
				return new ResponseEntity<>("프로그램 수정중 오류가 발생 했습니다.", HttpStatus.BAD_REQUEST);
			}
		} else {
			return new ResponseEntity<>("프로그램 개설 담당자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
		}

	}
	
	// 프로그램 개별 수정 - 프로그램 상태 변경
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/satisfaction")
	public <T> ResponseEntity<?> updateSatisfaction(HttpServletRequest req, @RequestBody Program program) {
		String clientIp = NetWorkUtils.getClientIp(req);
		
		Program programDB = programRepository.findBySeq(program.getSeq());
		if (programDB == null) {
			return new ResponseEntity<>("프로그램 정보가 잘못되었습니다.", HttpStatus.BAD_REQUEST);
		}
		HttpSession session = req.getSession(false);

		StaffDto staffDto = null;
		Staff staff = null;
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

		if (staff != null) {
			program.setUpdatedId(staff.getSeq());
			program.setUpdated(new Date());
			program.setUpdatedIp(clientIp);
			ProgramDto programDto = programService.updateSatisfaction(program);
			if (programDto != null) {
				return new ResponseEntity<Object>(programDto, HttpStatus.OK);
			} else {
				return new ResponseEntity<>("프로그램  수정중 오류가 발생 했습니다.", HttpStatus.BAD_REQUEST);
			}
		} else {
			return new ResponseEntity<>("로그인 정보가 없습니다.", HttpStatus.BAD_REQUEST);
		}
	}

	// 프로그램 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/ids/{id}")
	public <T> ResponseEntity<?> update(HttpServletRequest req, @PathVariable String id, @RequestBody Program program) {
		String clientIp = NetWorkUtils.getClientIp(req);
		program.setUpdatedIp(clientIp);
		HttpSession session = req.getSession(false);

		StaffDto staffDto = null;
		Staff staff = null;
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

		if (staff != null) {
			program.setStaff(staff);
			ProgramDto programDto = programService.update(program, null);
			if (programDto != null) {
				return new ResponseEntity<Object>(programDto, HttpStatus.OK);
			} else {
				return new ResponseEntity<>("프로그램  수정중 오류가 발생 했습니다.", HttpStatus.BAD_REQUEST);
			}
		} else {
			return new ResponseEntity<>("프로그램 개설 담당자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
		}
	}

	// 프로그램 개별 삭제 (삭제여부)-조건확인 필요
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seq}")
	public <T> ResponseEntity<?> delete(HttpServletRequest req, @PathVariable Long seq) {
//		List<Long> seqList = new ArrayList<Long>();
//		String[] arr = seqs.split(",");
//		for (int i = 0; i < arr.length; i++) {
//			seqList.add(Long.parseLong(arr[i]));
//		}
//		programService.delete(seqList);
		
		String clientIp = NetWorkUtils.getClientIp(req);
		HttpSession session = req.getSession(false);
		
		StaffDto staffDto = null;
		Staff staff = null;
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

		if (staff != null) {
			Long checkUseCount = 0L;
			
			// 삭제를 위한 체크 부분
			checkUseCount = programService.checkDeletable(seq);
			
			// 삭제 가능 여부 체크 및 불가능 seqList 반환
			if (checkUseCount > 0) {
				return new ResponseEntity<Object>("Delete Program Impossible(Use : " + checkUseCount + ")...",
						HttpStatus.OK);
			} else {
				// 삭제처리
				programService.delete(seq, staff);
				return new ResponseEntity<Object>("Success Delete Program...", HttpStatus.OK);
			}
		} else {
			return new ResponseEntity<>("로그인  정보가 없습니다.", HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping("/reports")
	public ResponseEntity<?> getProgramByAnnual(@RequestParam("annualSeq") Long annualSeq) {

		if (isNull(annualSeq) || annualSeq.equals("")) {
			return new ResponseEntity<>("annualSeq is null", HttpStatus.OK);
		}
		Annual annual = annualService.findById(annualSeq);
		if (nonNull(annual)) {
			// int status = 5; // 접수중
			// List<ProgramDto> programDtos =
			// programService.findByAnnualSeqAndProgramStatus(annualSeq,status);
			List<ProgramDto> programDtos = programService.findByAnnualSeq(annualSeq);
			return new ResponseEntity<>(programDtos, HttpStatus.OK);
		}
		return new ResponseEntity<>("could not found entity", HttpStatus.OK);
	}

	@GetMapping("/search")
	public Map<String, Object> searchProgram(@RequestParam Map<String, String> params, Pageable pageable) {
		LOG.info("pageNum : " + pageable.getPageNumber());
		Integer pageNum;

		pageNum = pageable.getPageNumber();

		if (pageNum > 0)
			pageNum--;

		pageable = PageRequest.of(pageNum, pageable.getPageSize(), Sort.by("seq").descending());
		Specification<Program> noticeSpecification = CommonSpec.findProgramByFilter(params);
		return programService.findByUniversityNameOrCourseNameOrProgramName(noticeSpecification, pageable);
	}

}
