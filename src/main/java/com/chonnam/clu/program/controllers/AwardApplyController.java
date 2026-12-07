package com.chonnam.clu.program.controllers;

import java.io.UnsupportedEncodingException;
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

import com.chonnam.clu.config.ServiceModeProperties;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.AwardApplyDto;
import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.AwardApply;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.repositories.AwardApplyRepository;
import com.chonnam.clu.program.repositories.StaffRepository;
import com.chonnam.clu.program.services.AwardApplyService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/awardapplies")
public class AwardApplyController {

	private final Logger LOG = LogManager.getLogger(AwardApplyController.class);

	@Autowired
	AwardApplyService awardApplyService;

	@Autowired
	StaffRepository staffRepository;
	
	@Autowired
	AwardApplyRepository awardApplyRepository;

	@Autowired
	ServiceModeProperties serviceModeProperties;

	// 창학금 신청서  목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> ResponseEntity<?> findAll(HttpServletRequest req, @RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		HttpSession session = req.getSession(false);
		try {
			
			StaffDto staffDto = null;
			Staff staff = null;		
			if(session == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			//dev 모드가 아닌경우 로그인 체크 
			if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {			
				staffDto = (StaffDto) session.getAttribute("LOGIN");
				if(staffDto == null) {
					return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
				}
				LOG.debug("staffDto seq : " + staffDto.getSeq() + ", id : " + staffDto.getId());
				staff= staffRepository.findById(staffDto.getId());
			} else {
				//dev 모드인 경우 admin으로 셋팅
				staff= staffRepository.findById("admin");
			}

			if(staff != null) {				
				searchParam = searchParameterSet.setParams(parameters, null, AwardApply.DEFAULT_ORDER_STRING);
				t = awardApplyService.findAll(null, searchParam, parameters);
				return new ResponseEntity<>(t, HttpStatus.OK);
			} else {
				return new ResponseEntity<>("담당자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}

	// 창학금 신청서 프로그램 별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/programs/{programSeq}")
	public <T> ResponseEntity<?> getListByProgram(HttpServletRequest req, @PathVariable Long programSeq, @RequestParam Map<String, String> parameters) {
		
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		HttpSession session = req.getSession(false);
		try {
			
			StaffDto staffDto = null;
			Staff staff = null;		
			if(session == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			//dev 모드가 아닌경우 로그인 체크 
			if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {			
				staffDto = (StaffDto) session.getAttribute("LOGIN");
				if(staffDto == null) {
					return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
				}
				LOG.debug("staffDto seq : " + staffDto.getSeq() + ", id : " + staffDto.getId());
				staff= staffRepository.findById(staffDto.getId());
			} else {
				//dev 모드인 경우 admin으로 셋팅
				staff= staffRepository.findById("admin");
			}

			if(staff != null) {				
				searchParam = searchParameterSet.setParams(parameters, null);
				t = awardApplyService.findAll(programSeq, searchParam, parameters); 
				return new ResponseEntity<>(t, HttpStatus.OK);
			} else {
				return new ResponseEntity<>("담당자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
		
	}

	// 창학금 신청서 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	public <T> ResponseEntity<?> getOneBySeq(HttpServletRequest req, @PathVariable Long seq) {
		HttpSession session = req.getSession(false);
		
		try {
			
			StaffDto staffDto = null;
			Staff staff = null;		
			if(session == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			//dev 모드가 아닌경우 로그인 체크 
			if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {			
				staffDto = (StaffDto) session.getAttribute("LOGIN");
				if(staffDto == null) {
					return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
				}
				LOG.debug("staffDto seq : " + staffDto.getSeq() + ", id : " + staffDto.getId());
				staff= staffRepository.findById(staffDto.getId());
			} else {
				//dev 모드인 경우 admin으로 셋팅
				staff= staffRepository.findById("admin");
			}
			if(staff != null) {				
				AwardApplyDto dto =  awardApplyService.getOneBySeq(seq);
				return new ResponseEntity<>(dto, HttpStatus.OK);
			} else {
				return new ResponseEntity<>("담당자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
		
	}
	
	//장학금 신청서 엑셀출력
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}/print")
	public <T> ResponseEntity<?> printAwardApplyExcelDownload(HttpServletRequest req, @PathVariable Long seq) throws UnsupportedEncodingException {
		HttpSession session = req.getSession(false);
		String contentType = null;		
		try {
			
			StaffDto staffDto = null;
			Staff staff = null;		
			if(session == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			//dev 모드가 아닌경우 로그인 체크 
			if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {			
				staffDto = (StaffDto) session.getAttribute("LOGIN");
				if(staffDto == null) {
					return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
				}
				LOG.debug("staffDto seq : " + staffDto.getSeq() + ", id : " + staffDto.getId());
				staff= staffRepository.findById(staffDto.getId());
			} else {
				//dev 모드인 경우 admin으로 셋팅
				staff= staffRepository.findById("admin");
			}
			if(staff != null) {				
				Resource resource = awardApplyService.excelPrint(seq);
				if(resource != null ) {
					LOG.debug(" resource.getFilename() " + NetWorkUtils.encodeURIComponent(resource.getFilename()));
					contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
					
					return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType))
							.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + NetWorkUtils.encodeURIComponent(resource.getFilename()) + "\"")
							.body(resource);
					
				} else {			
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).contentType(MediaType.APPLICATION_JSON)						
							.body("print excel error : makefile_error");
				}
				
			} else {
				return new ResponseEntity<>("담당자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("printExcelDownload error : " +e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON)						
					.body("printExcelDownload error : " +e.getMessage());
		}
		
	}		

	// 프로그램시퀀스별 장학금 데이터 존재 유무 체크
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/data/exists")
	public Boolean checkAwardApply(HttpServletRequest req,@RequestBody Map<String, String> param) {
				
		Long programSeq = null;
		if(param.get("programSeq") != null) {
			programSeq=Long.parseLong(param.get("programSeq").toString());
		}		
		return awardApplyService.existsAwardApply(null, programSeq);		
	}
		
	// 창학금 신청서  입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public <T> ResponseEntity<?> insert(HttpServletRequest req, @RequestBody AwardApply awardApply) {
		String clientIp = NetWorkUtils.getClientIp(req);
		awardApply.setInsertedIp(clientIp);
		
		HttpSession session = req.getSession(false);
		Long programSeq = null;
		try {
			
			StaffDto staffDto = null;
			Staff staff = null;		
			if(session == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			//dev 모드가 아닌경우 로그인 체크 
			if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {			
				staffDto = (StaffDto) session.getAttribute("LOGIN");
				if(staffDto == null) {
					return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
				}
				LOG.debug("staffDto seq : " + staffDto.getSeq() + ", id : " + staffDto.getId());
				staff= staffRepository.findById(staffDto.getId());
			} else {
				//dev 모드인 경우 admin으로 셋팅
				staff= staffRepository.findById("admin");
			}
			
			if(staff != null ) {		
				awardApply.setStaff(staff);		//로그인 세션 정보롤 장학금 신청자 자동 등록
				awardApply.setInsertedId(staff.getSeq());
				
				if(awardApply.getProgram() != null && awardApply.getProgram().getSeq() != null) {
					programSeq=awardApply.getProgram().getSeq();
				}
				
				/*
				//1개 프로그램만 등록가능 하게 체크 시작-----------------------------
				Boolean checkExistsAwardApply =  awardApplyService.existsAwardApply(null, programSeq);		
				if( checkExistsAwardApply) {
					return new ResponseEntity<Object>("동일한 프로그램의 장학금 신청 내역이 이미 존재합니다.!!!", HttpStatus.BAD_REQUEST);
				}
				//1개 프로그램만 등록가능 하게 체크 끝-----------------------------
				*/
				awardApply.setType(0); 		//기본 타입 담당자 신청(0)으로 셋팅
				//사용자 등급이 총괄 관리자 이상인 경우  타입을 사업단(1) 타입으로 셋팅
				if(staff.getLevel().getId() >= 990 ) {
					awardApply.setType(1); 		//기본 타입 담당자 신청(0)으로 셋팅
				}				
				AwardApplyDto awardApplyDto = awardApplyService.insert(awardApply);
				if(awardApplyDto != null ) {				
					return new ResponseEntity<Object>(awardApplyDto, HttpStatus.OK);
				}else {
					return new ResponseEntity<>("장학금 신청을 위한 총사업비 신청 내용이 없습니다..", HttpStatus.BAD_REQUEST);
				}
			} else {			
				return new ResponseEntity<>("장학금 신청서 담당자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("award insert error :" + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}

	}

	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/progress")	
	public <T> ResponseEntity<?> update(HttpServletRequest req, @RequestBody Map<String, String> parameters) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		
		Long seq = Long.parseLong(parameters.get("seq").toString());
		Integer statusCode = Integer.parseInt(parameters.get("status").toString());
		String description = (String) parameters.get("description");
		if(seq == null  || statusCode == null || statusCode < 3  || statusCode > 6 ) {
			return new ResponseEntity<>("장학금 변경 정보가 잘못되었습니다.", HttpStatus.BAD_REQUEST);
		}
		
		AwardApply awardApply = awardApplyRepository.findBySeq(seq);
		if(awardApply == null) {
			return new ResponseEntity<>("장학금 정보가 잘못되었습니다.", HttpStatus.BAD_REQUEST);
		}
		
		awardApply.setUpdatedIp(clientIp);
		
		HttpSession session = req.getSession(false);
		
		StaffDto staffDto = null;
		Staff staff = null;	
		Date currentDate = new Date();
		//dev 모드가 아닌경우 로그인 체크 
		if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {			
			staffDto = (StaffDto) session.getAttribute("LOGIN");
			if(staffDto == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			LOG.debug("staffDto seq : " + staffDto.getSeq() + ", id : " + staffDto.getId());
			staff= staffRepository.findById(staffDto.getId());
		} else {
			//dev 모드인 경우 admin으로 셋팅
			staff= staffRepository.findById("admin");
		}
		if(staff != null ) {			
			
			switch (statusCode) {
			case 3:		//개설신청 -승인
				if(awardApply.getStatus() != 2) {
					return new ResponseEntity<>("장학금 신청 상태가 아닙니다.", HttpStatus.BAD_REQUEST);
				}
				awardApply.setApproveStaff(staff);
				awardApply.setApproveDate(currentDate);				
				break;
			case 4:		//개설신청 - 미승인
				if(awardApply.getStatus() != 2) {
					return new ResponseEntity<>("장학금 신청 상태가 아닙니다.", HttpStatus.BAD_REQUEST);
				}
				awardApply.setApproveStaff(staff);
				awardApply.setApproveDate(currentDate);
				awardApply.setApproveDescription(description);
				break;
			case 5:		//개설신청 - 접수
				if(awardApply.getStatus() != 3) {
					return new ResponseEntity<>("장학금 승인 상태가 아닙니다.", HttpStatus.BAD_REQUEST);
				}
				awardApply.setReceiptStaff(staff);
				awardApply.setReceiptDate(currentDate);
				
				//프로그램 코드 정보 반환 처리
				awardApply.setReceiptStaff(staff);
				awardApply.setReceiptDate(currentDate);
				
				break;
			case 6:		//개설신청 - 반려
				if(awardApply.getStatus() != 3) {
					return new ResponseEntity<>("장학금 승인 상태가 아닙니다.", HttpStatus.BAD_REQUEST);
				}
				awardApply.setReceiptStaff(staff);
				awardApply.setReceiptDate(currentDate);
				awardApply.setReceiptDescription(description);
				break;
			
			default:
				break;
			}
			awardApply.setStatus(statusCode);
			AwardApplyDto awardApplyDto = awardApplyService.update2(awardApply, statusCode);
			if(awardApplyDto != null ) {				
				return new ResponseEntity<Object>(awardApplyDto, HttpStatus.OK);
			}else {
				return new ResponseEntity<>("장학금 수정중 오류가 발생 했습니다.", HttpStatus.BAD_REQUEST);
			}
		} else {			
			return new ResponseEntity<>("장학금 신청 담당자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
		}
		
		
	}

	// 창학금 신청서  개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public <T> ResponseEntity<?> update(HttpServletRequest req, @RequestBody AwardApply awardApply) {
		String clientIp = NetWorkUtils.getClientIp(req);
		awardApply.setUpdatedIp(clientIp);
		HttpSession session = req.getSession(false);
		AwardApply awardApplyOri = null;
		try {
			StaffDto staffDto = null;
			Staff staff = null;
			if(session == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			//dev 모드가 아닌경우 로그인 체크 
			if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {			
				staffDto = (StaffDto) session.getAttribute("LOGIN");
				if(staffDto == null) {
					return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
				}
				LOG.debug("staffDto seq : " + staffDto.getSeq() + ", id : " + staffDto.getId());
				staff= staffRepository.findById(staffDto.getId());
			} else {
				//dev 모드인 경우 admin으로 셋팅
				staff= staffRepository.findById("admin");
			}
			
			//장학금 상태 정보 체크 - 신청 상태인 자료만 수정 가능
			awardApplyOri = awardApplyRepository.findBySeq(awardApply.getSeq());
			if(staff != null ) {		
				awardApply.setStaff(staff);		//로그인 세션 정보롤 장학금 신청자 자동 등록
				awardApply.setUpdatedId(staff.getSeq());
				
				//장학금 상태 정보 체크 - 신청(2) 상태인 자료만 수정 가능
				if (awardApplyOri.getStatus() > 2 && awardApplyOri.getStatus() != 4 && awardApplyOri.getStatus() != 6) {
					return new ResponseEntity<>("상태가 신청/미승인/반려 중인 장학금 신청서만 수정 가능합니다.", HttpStatus.BAD_REQUEST);
				}
				if(awardApply.getProgram() != null) {
					//프로그램 변경은 불가 처리
					return new ResponseEntity<>("프로그램 정보는 변경 할 수 없습니다.", HttpStatus.BAD_REQUEST);					
					//프로그램 변경 가능시 아래 주석 처리 해제
					//자신 seq외 동일한 프로그램 있는지 체크
					/*
					Boolean checkExistsAwardApply =  awardApplyService.existsAwardApply(awardApply.getSeq(), awardApply.getProgram().getSeq());
					if( checkExistsAwardApply) {
						return new ResponseEntity<Object>("동일한 프로그램의 장학금 신청 내역이 이미 존재합니다.!!!", HttpStatus.BAD_REQUEST);
					}
					*/
				}
				AwardApplyDto awardApplyDto = awardApplyService.update(awardApply);
				if(awardApplyDto != null ) {				
					return new ResponseEntity<Object>(awardApplyDto, HttpStatus.OK);
				}else {
					return new ResponseEntity<>("장학금 신청서 수정중 오류가 발생 했습니다.", HttpStatus.BAD_REQUEST);
				}
			} else {			
				return new ResponseEntity<>("장학금 신청서 담당자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("award update error :" + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}		
	}

	// 창학금 신청서  프로그램별 삭제
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/programs/{programSeq}")
	public <T> ResponseEntity<?> deleteByProgram(HttpServletRequest req, @PathVariable Long programSeq) {
		
		HttpSession session = req.getSession(false);
		
		try {
			
			StaffDto staffDto = null;
			Staff staff = null;
			if(session == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			//dev 모드가 아닌경우 로그인 체크 
			if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {			
				staffDto = (StaffDto) session.getAttribute("LOGIN");
				if(staffDto == null) {
					return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
				}
				LOG.debug("staffDto seq : " + staffDto.getSeq() + ", id : " + staffDto.getId());
				staff= staffRepository.findById(staffDto.getId());
			} else {
				//dev 모드인 경우 admin으로 셋팅
				staff= staffRepository.findById("admin");
			}
			
			if(staff != null) {
			
				//장학금 상태 정보 체크 - 신청(2) 상태인 자료만 삭제 가능
				List<AwardApply> awardApplyList = awardApplyRepository.findByProgram(programSeq);
				if(awardApplyList.get(0).getStatus() > 2) {
					return new ResponseEntity<>("상태가 신청중인 장학금 신청서만 삭제가 가능합니다.", HttpStatus.BAD_REQUEST);
				}				
				awardApplyService.deleteByProgram(programSeq);
				return new ResponseEntity<>("정상적으로 삭제 되었습니다.", HttpStatus.OK);
									
			} else {
				return new ResponseEntity<>("담당자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
			}
			
		
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("award update error :" + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}

	// 창학금 신청서  개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public <T> ResponseEntity<?> delete(HttpServletRequest req, @PathVariable String seqs) {
		HttpSession session = req.getSession(false);
		Integer normalCount = 0;
		Integer abNormalCount = 0;
		String rtnMessage = "";
		try {
			
			StaffDto staffDto = null;
			Staff staff = null;
			if(session == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			//dev 모드가 아닌경우 로그인 체크 
			if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {			
				staffDto = (StaffDto) session.getAttribute("LOGIN");
				if(staffDto == null) {
					return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
				}
				LOG.debug("staffDto seq : " + staffDto.getSeq() + ", id : " + staffDto.getId());
				staff= staffRepository.findById(staffDto.getId());
			} else {
				//dev 모드인 경우 admin으로 셋팅
				staff= staffRepository.findById("admin");
			}
			
			if(staff != null) {
				List<Long> seqList = new ArrayList<Long>();
				String[] arr = seqs.split(",");
				for (int i = 0; i < arr.length; i++) {
					seqList.add(Long.parseLong(arr[i]));
					
					try {
						AwardApply awardApply = awardApplyRepository.findBySeq(Long.parseLong(arr[i]));
						//장학금 상태 정보 체크 - 신청(2) 상태인 자료만 삭제 가능
						if (awardApply != null && awardApply.getStatus() <=2 ) {
							awardApplyService.delete(seqList);
							normalCount++;
						} else {
							abNormalCount++;
						}
					} catch (Exception e) {
						e.printStackTrace();
						LOG.error("delete awardApply error :  " + e.getMessage());
						abNormalCount++;
					}
					
				}
				
				// return studentService.deleteForce(seqList);
				rtnMessage = "삭제 성공  : [" + normalCount + "] 건, 삭제 실패  : [" + abNormalCount + "] 건";
				return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(rtnMessage);
			
									
			} else {
				return new ResponseEntity<>("담당자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("award delete error :" + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}		
	
	}
}
