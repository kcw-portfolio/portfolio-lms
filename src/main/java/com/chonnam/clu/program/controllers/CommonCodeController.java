package com.chonnam.clu.program.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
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
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.CommonCodeDto;
import com.chonnam.clu.program.dto.ProgramDto;
import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.dto.TopAndBottomCode;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.repositories.CommonCodeRepository;
import com.chonnam.clu.program.repositories.StaffRepository;
import com.chonnam.clu.program.services.CommonCodeService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/commoncodes")
public class CommonCodeController {

	private final Logger LOG = LogManager.getLogger(CommonCodeController.class);

	@Autowired
	CommonCodeService commonCodeService;

	@Autowired
	CommonCodeRepository commonCodeRepository;
	
	@Autowired
	StaffRepository staffRepository;
	

	@Autowired
	ServiceModeProperties serviceModeProperties;
	
	// 통합코드 목록 조회
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null);
			t = commonCodeService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	// 통합코드 개별 조회
	@GetMapping("/{seq}")
	public CommonCodeDto getOneBySeq(@PathVariable Long seq) {
		return commonCodeService.getOneBySeq(seq);
	}
	
	// 통합코드 프로그램 코드 목록 조회 -사업분야-프로그램(하) 데이터 형태로 반환	
	@GetMapping("/programs")
	public List<CommonCodeDto> findByProgramCodeList() {
		return commonCodeService.findByProgramCodeList();
	}
	// 통합코드 프로그램 코드 목록 조회
	@GetMapping("/programs/{classCode}")
	public List<CommonCodeDto> findByProgramCode(@PathVariable String  classCode) {
		return commonCodeService.findByProgramCode(classCode);
	}
	
	// 통합코드 프로그램 코드 목록 조회 -사업이름 조회	
	@GetMapping("/programs/businesses")
	public List<CommonCodeDto> findByProgramBusinessCodeList(@RequestParam Map<String, String> parameters) {
		String classCode="1";
		String middleCode="p001";
		Integer useClass = null;
		if(parameters != null && parameters.get("useclass") != null) {
			useClass = Integer.parseInt(parameters.get("useclass"));
		}
		return commonCodeService.findDetailCodesByClassCodeAndMiddleCode(classCode, middleCode, useClass, null);		
	}
	
	// 통합코드 프로그램 코드 목록 조회 -프로그램 이름 (상)조회	
	@GetMapping("/programs/top/businesses/{businessSeq}")
	public List<CommonCodeDto> findByProgramTopCodeList(@PathVariable Long  businessSeq) {
		return commonCodeService.findByParentSeq(businessSeq);
	}
	
	// 통합코드 프로그램 코드 목록 조회 -프로그램 이름 (하)조회	
	@GetMapping("/programs/bottom/top/{topSeq}")
	public List<CommonCodeDto> findByProgramBottomCodeList(@PathVariable Long  topSeq) {
		return commonCodeService.findByParentSeq(topSeq);
	}	
	
	// 통합코드 프로그램 코드 목록 조회 -프로그램 이름 (상)+(하) 조합 조회	
	@GetMapping("/programs/bottomsandtop")
	public List<TopAndBottomCode> findByProgramBottomAndTopCodeList(@RequestParam Map<String, String> parameters) {
		Integer useClass = null;
		if(parameters != null && parameters.get("useclass") != null) {
			useClass = Integer.parseInt(parameters.get("useclass"));
		}
		return commonCodeService.findByProgramBottomAndTopCodeList(useClass);
	}
	
	// 통합코드 프로그램 코드 목록 조회 -사업계획반영 프로그렘 총괄	
	@GetMapping("/programs/unitbusinesses")
	public List<CommonCodeDto> findByProgramUnitBusinessCodeList(@RequestParam Map<String, String> parameters) {
		String classCode="1";
		String middleCode="p004";
		Integer useClass = null;
		if(parameters != null && parameters.get("useclass") != null) {
			useClass = Integer.parseInt(parameters.get("useclass"));
		}
		return commonCodeService.findDetailCodesByClassCodeAndMiddleCode(classCode, middleCode, useClass, null);
	}
		
	// 통합코드 프로그램 코드 목록 조회 -프로그램 분류	
	@GetMapping("/programclassifications")
	public List<CommonCodeDto> findByProgramClassificationCodeList(@RequestParam Map<String, String> parameters) {
		String classCode="1";
		String middleCode="p005";
		Integer useClass = null;
		if(parameters != null && parameters.get("useclass") != null) {
			useClass = Integer.parseInt(parameters.get("useclass"));
		}
		return commonCodeService.findDetailCodesByClassCodeAndMiddleCode(classCode, middleCode, useClass, null);
	}
	
	// 통합코드 프로그램 코드 목록 조회 -프로그램 분류-트랙별
	@GetMapping("/programclassifications/course/{courseCode}")
	public List<CommonCodeDto> findByProgramClassificationCodeList(@PathVariable String  courseCode) {
		String classCode="1";
		String middleCode="p005";
		return commonCodeService.findByProgramClassificationCodeList(classCode, middleCode, courseCode);
	}
	
	
	
	// 통합코드 프로그램 코드 목록 조회 -취업처 목록 반환	
	@GetMapping("/employments")
	public List<CommonCodeDto> findByEmploymentCodeList(@RequestParam Map<String, String> parameters) {
		String classCode="1";
		String middleCode="0003";
		Integer useClass = null;
		if(parameters != null && parameters.get("useclass") != null) {
			useClass = Integer.parseInt(parameters.get("useclass"));
		}
		return commonCodeService.findDetailCodesByClassCodeAndMiddleCode(classCode, middleCode, useClass, null);
	}
	
	// 통합코드 상위분류 코드 목록 조회 
	@GetMapping("/classcodes")
	public List<CommonCodeDto> findCommonCodes() {
		return commonCodeService.findCommonCodes();
	}	
	
	// 통합코드 상위분류 코드 개별 조회 (classCode) 
	@GetMapping("/classcodes/{classCode}")
	public CommonCodeDto findCommonCodeByClassCode(@PathVariable String  classCode) {
		return commonCodeService.findCommonCodeByClassCode(classCode);
	}
	
	
	// 통합코드 상위분류 코드에 따른 중분류 코드 목록 조회(classCode) 
	@GetMapping("/classcodes/{classCode}/middlecodes")
	public List<CommonCodeDto> findMiddleCodesByClassCode(@PathVariable String  classCode, @RequestParam Map<String, String> parameters) {
		Integer useClass = null;
		if(parameters != null && parameters.get("useclass") != null) {
			useClass = Integer.parseInt(parameters.get("useclass"));
		}
		return commonCodeService.findMiddleCodesByClassCode(classCode, useClass);
	}	
	
	// 통합코드 상위분류 코드에 따른 중분류 개별 조회 (classCode,middleCode) 
	@GetMapping("/classcodes/{classCode}/middlecodes/{middleCode}")
	public CommonCodeDto findMiddleCodesByClassCodeAndMiddleCode(@PathVariable String  classCode,@PathVariable String  middleCode) {
		return commonCodeService.findMiddleCodesByClassCodeAndMiddleCode(classCode,middleCode);
	}
	
	// 통합코드 상위분류 코드, 중분류 코드에 따른 상세분류 코드 목록 조회(classCode, middleCode) 
	@GetMapping("/classcodes/{classCode}/middlecodes/{middleCode}/detailCodes")
	public List<CommonCodeDto> findDetailCodesByClassCodeAndMiddleCode(@PathVariable String  classCode,@PathVariable String  middleCode, @RequestParam Map<String, String> parameters) {
		Integer award = null;
		if(parameters != null && parameters.get("award") != null) {
			award = Integer.parseInt(parameters.get("award"));
		}
		Integer useClass = null;
		if(parameters != null && parameters.get("useclass") != null) {
			useClass = Integer.parseInt(parameters.get("useclass"));
		}
		return commonCodeService.findDetailCodesByClassCodeAndMiddleCode(classCode, middleCode, useClass, award);
	}	
	
	// 통합코드 상위분류 코드, 중분류 코드 에 따른 상세분류 개별 조회 (classCode,middleCode,detailCode) 
	@GetMapping("/classcodes/{classCode}/middlecodes/{middleCode}/detailCodes/{detailCode}")
	public CommonCodeDto findDetailCodesByClassCodeAndMiddleCodeAndDetailCode(@PathVariable String  classCode,@PathVariable String  middleCode,@PathVariable String  detailCode) {
		return commonCodeService.findDetailCodesByClassCodeAndMiddleCodeAndDetailCode(classCode, middleCode, detailCode);
	}
	
	// 통합코드 상위분류 코드에 따른 목록  조회(classCode) 
	// 통합코드 조회 -  parentSeq - 사업이름 기준 조회(프로그램상 목록 반환) or 프로그램 상 기준 조회(프로그램(하) 목록 반환)
	@GetMapping("/parts/parents/{parentSeq}")
	public List<CommonCodeDto> findByClassCode(@PathVariable Long parentSeq) {
		return commonCodeService.findByParentSeq(parentSeq);
	}
		
	// 통합코드 상위분류 코드에 따른 목록  조회(classCode) 
	@GetMapping("/parts/{classCode}")
	public List<CommonCodeDto> findByClassCode(@PathVariable String  classCode, @RequestParam Map<String, String> parameters) {
		Integer useClass = null;
		if(parameters != null && parameters.get("useclass") != null) {
			useClass = Integer.parseInt(parameters.get("useclass"));
		}
		return commonCodeService.findByClassCode(classCode, useClass);
	}
	
	// 통합코드 다중 조회 - classCode,  middleCode - 별 의미 없을듯
	@GetMapping("/parts/{classCode}/{middleCode}")
	public List<CommonCodeDto> findByMiddleCode(@PathVariable String  classCode, @PathVariable String middleCode, @RequestParam Map<String, String> parameters) {
		Integer useClass = null;
		if(parameters != null && parameters.get("useclass") != null) {
			useClass = Integer.parseInt(parameters.get("useclass"));
		}
		return commonCodeService.findByMiddleCode(classCode,middleCode, useClass);
	}

	// 통합코드 개별 조회
	@GetMapping("/ids/{id}")
	public CommonCodeDto getOneById(@PathVariable String id) {
		return commonCodeService.getOneById(id);
	}
	
	// 통합코드 id 체크 - 등록시 동일 상위 코드, 중위 코드에 해당 ID 가 존재 하는지 체크
	//true : ID 존재, fasle : ID 미존재
	@GetMapping("/classcodes/{classCode}/middlecodes/{middleCode}/ids/{id}/check")
	public Boolean checkExistsIdByClassCodeAndMiddleCodeAndDetailCodeId(@PathVariable String classCode, @PathVariable String middleCode, @PathVariable String id, @RequestParam Map<String, String> parameters) {
		String message="";
		Integer count=0;
		Boolean result = false; 
		
		Long seq = null;
		if(parameters != null && parameters.get("seq") != null) {
			seq = Long.parseLong(parameters.get("seq"));
		}
		
		//동일코드체크-아이디
		if(id != null && !"".equals(id)) {
			LOG.debug("seq :"  + seq);
			//등록/수정 인경우
			count = commonCodeRepository.findDetailCodesByClassCodeAndMiddleCodeAndDetailIdNotSelfSeq(classCode, middleCode, id.toLowerCase(), seq);
			
			if(count > 0) {				
				message = "동일한 ID의 코드가 존재합니다.[" + " classCode : "
						+ classCode + ", middleCode : " + middleCode
						+ ", id : " + id +"]";
				LOG.info("count : "  + count + ", message : " + message);
				
				result = true;
			}
		}
		if(!result) {			
			message = "id["+ id +"]"+ "는 정상 등록 가능 합니다.";
			LOG.debug(message);
		}
		return result;
	}		
		
	// 부모코드 사용에 따른 선택 가능한 부모 코드 목록 반환
	@GetMapping("/parents/{parentSeq}")
	public <T> ResponseEntity<?>  findParentList(@PathVariable Long parentSeq) {
		
		List<CommonCodeDto> list = commonCodeService.findParentList(parentSeq, 1);		//사용여부(1)
		return new ResponseEntity<Object>(list, HttpStatus.OK);
	}
	
	// 통합코드 입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public <T> ResponseEntity<?> insert(HttpServletRequest req, @RequestBody CommonCode commonCode) {
		String message =null;
		String clientIp=  NetWorkUtils.getClientIp(req);
		commonCode.setInsertedIp(clientIp);
		CommonCode checkCommonCode = null;
		Integer count=0;
		// 상위-중위 코드 체크, 이름 체크
		if (commonCode.getClassCode() == null || "".equals(commonCode.getClassCode())
				|| commonCode.getMiddleCode() == null || "".equals(commonCode.getMiddleCode())
				|| commonCode.getDetailCode() == null || "".equals(commonCode.getDetailCode())
				|| commonCode.getName() == null || "".equals(commonCode.getName())) {
			message = "코드 등록을 위한 정보가 부족합니다.";
			return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
		} else {
			if (commonCode.getClassCode().length() != 1 || commonCode.getMiddleCode().length() != 4
					|| commonCode.getDetailCode().length() != 6) {
				message = "상위(1자리)/중위(4자리)/하위(6자리) 코드의 자릿수가 잘못되었습니다.";
				return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
			}
		}
		
		//동일코드체크-하위코드 체크
		if (commonCode.getDetailCode() != null && !"".equals(commonCode.getDetailCode())) {
			checkCommonCode = commonCodeRepository.findDetailCodesByClassCodeAndMiddleCodeAndDetailCode(
					commonCode.getClassCode(), commonCode.getMiddleCode(), commonCode.getDetailCode());
			if (checkCommonCode != null) {
				message = "동일한  하위 코드가 존재합니다.[" + "seq : " + checkCommonCode.getSeq() + ", classCode : "
						+ checkCommonCode.getClassCode() + ", middleCode : " + checkCommonCode.getMiddleCode()
						+ ", detailCode : " + commonCode.getDetailCode() + ", id : " + checkCommonCode.getId()
						+ checkCommonCode.getId() + ", name : " + checkCommonCode.getName()+"]";
				LOG.debug(message);
				return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
			}
		}
		
		//동일코드체크-아이디	
		/*
		if(commonCode.getId() != null && !"".equals(commonCode.getId())) {			
			count = commonCodeRepository.findDetailCodesByClassCodeAndMiddleCodeAndDetailIdNotSelfSeq(commonCode.getClassCode(), commonCode.getMiddleCode(), commonCode.getId().toLowerCase(), null);
			if(count > 0) {				
				message = "동일한 ID의 코드가 존재합니다.[" + " classCode : "
						+ commonCode.getClassCode() + ", middleCode : " + commonCode.getMiddleCode()
						+ ", id : " + commonCode.getId() +"]";
				LOG.debug(message);
				
				return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
			}
		}
		*/
		
		//동일코드체크-이름
		checkCommonCode = commonCodeRepository.findDetailCodesByClassCodeAndMiddleCodeAndDetailName(commonCode.getClassCode(), commonCode.getMiddleCode(), commonCode.getName().toLowerCase());
		if(checkCommonCode != null) {			
			message = "동일한 이름의 코드가 존재합니다.[" + "seq : " + checkCommonCode.getSeq() + ", classCode : "
					+ checkCommonCode.getClassCode() + ", middleCode : " + checkCommonCode.getMiddleCode()
					+ ", detailCode : " + checkCommonCode.getDetailCode() + ", id : " + checkCommonCode.getId()
					+ checkCommonCode.getId() + ", name : " + commonCode.getName()+"]";
			LOG.debug(message);
			
			return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
		}
		
		CommonCodeDto commonCodeDto = commonCodeService.insert(commonCode);
       
		if(commonCodeDto != null ) {				
			return new ResponseEntity<Object>(commonCodeDto, HttpStatus.OK);
		}else {
			message = "코드 등록중 오류가 발생 했습니다.";
			LOG.debug(message);			
			return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}


	// 통합코드 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public <T> ResponseEntity<?> update(HttpServletRequest req, @RequestBody CommonCode commonCode) {
		String message =null;
		String clientIp=  NetWorkUtils.getClientIp(req);
		commonCode.setUpdatedIp(clientIp);
		Integer count=0;
		CommonCode checkCommonCode = null;		
		
		//상위-중위 코드 체크
		if(commonCode.getClassCode() != null || commonCode.getMiddleCode() != null){
			message = "상위코드와 하위 코드 정보는 수정 할 수 없습니다.";
			LOG.debug(message);			
			return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);		
		}
		CommonCode commonCodeOri = commonCodeRepository.findBySeq(commonCode.getSeq());
		
		// 하위 코드 자리수 체크
		if (commonCode.getDetailCode() != null && !"".equals(commonCode.getDetailCode())) {
			if (commonCode.getDetailCode().length() != 6) {
				message = "하위(6자리) 코드의 자릿수가 잘못되었습니다.";
				return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
			}
		}
		
		//동일 하위 코드 체크-자신 seq 자료 제외
		if(commonCode.getDetailCode() != null && !"".equals(commonCode.getDetailCode())) {	
			
			checkCommonCode = commonCodeRepository.findDetailCodesByClassCodeAndMiddleCodeAndDetailCodeNotSelfSeq(commonCodeOri.getClassCode(), commonCodeOri.getMiddleCode(), commonCode.getDetailCode(), commonCode.getSeq());
			if(checkCommonCode != null) {
				
				message = "동일한  하위 코드가 존재합니다.[" + "seq : " + checkCommonCode.getSeq() + ", classCode : "
						+ checkCommonCode.getClassCode() + ", middleCode : " + checkCommonCode.getMiddleCode()
						+ ", detailCode : " + commonCode.getDetailCode() + ", id : " + checkCommonCode.getId()
						+ checkCommonCode.getId() + ", name : " + checkCommonCode.getName()+"]";
				LOG.debug(message);
				return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
			}
		}
				
				
		//동일 아이디 체크-자신 seq 자료 제외		
		/*
		if(commonCode.getId() != null && !"".equals(commonCode.getId())) {			
			count = commonCodeRepository.findDetailCodesByClassCodeAndMiddleCodeAndDetailIdNotSelfSeq(commonCodeOri.getClassCode(), commonCodeOri.getMiddleCode(), commonCode.getId().toLowerCase(), commonCode.getSeq());
			if(count > 0) {
				
				message = "동일한 ID의 코드가 존재합니다.[" + " classCode : "
						+ commonCode.getClassCode() + ", middleCode : " + commonCode.getMiddleCode()
						+ ", id : " + commonCode.getId() +"]";
				LOG.debug(message);
				return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
			}
		}
		*/
		if(commonCode.getName() != null && !"".equals(commonCode.getName())) {
			
			//동일 이름 체크-자신 seq 자료 제외
			checkCommonCode = commonCodeRepository.findDetailCodesByClassCodeAndMiddleCodeAndDetailNameNotSelfSeq(commonCodeOri.getClassCode(), commonCodeOri.getMiddleCode(), commonCode.getName().toLowerCase(), commonCode.getSeq());
			if(checkCommonCode != null) {
				
				message = "동일한 이름의 코드가 존재합니다.[" + "seq : " + checkCommonCode.getSeq() + ", classCode : "
						+ checkCommonCode.getClassCode() + ", middleCode : " + checkCommonCode.getMiddleCode()
						+ ", detailCode : " + checkCommonCode.getDetailCode() + ", id : " + checkCommonCode.getId()
						+ checkCommonCode.getId() + ", name : " + commonCode.getName()+"]";
				LOG.debug(message);
				return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
			}	
		}
				
				
		CommonCodeDto commonCodeDto = commonCodeService.update(commonCode);
		
		if(commonCodeDto != null ) {				
			return new ResponseEntity<Object>(commonCodeDto, HttpStatus.OK);
		}else {
			message = "코드 수정중 오류가 발생 했습니다.";
			LOG.debug(message);			
			return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	// 통합코드 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/ids/{id}")
	public  <T> ResponseEntity<?> update(HttpServletRequest req, @PathVariable String id, @RequestBody CommonCode commonCode) {
		String message =null;
		String clientIp=  NetWorkUtils.getClientIp(req);
		commonCode.setUpdatedIp(clientIp);
		Integer count=0;
		//상위-중위 코드 체크
		if(commonCode.getClassCode() != null || commonCode.getMiddleCode() != null){
			message = "상위코드와 하위 코드 정보는 수정 할 수 없습니다.";
			LOG.debug(message);			
			return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
		}
		CommonCode commonCodeOri = commonCodeRepository.findBySeq(commonCode.getSeq());
		
		// 하위 코드 자리수 체크
		if (commonCode.getDetailCode() != null && !"".equals(commonCode.getDetailCode())) {
			if (commonCode.getDetailCode().length() != 6) {
				message = "하위(6자리) 코드의 자릿수가 잘못되었습니다.";
				return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
			}
		}		
				
		CommonCode checkCommonCode = null;
		//동일 하위 코드 체크-자신 seq 자료 제외
		if(commonCode.getDetailCode() != null && !"".equals(commonCode.getDetailCode())) {			
			checkCommonCode = commonCodeRepository.findDetailCodesByClassCodeAndMiddleCodeAndDetailCodeNotSelfSeq(commonCodeOri.getClassCode(), commonCodeOri.getMiddleCode(), commonCode.getDetailCode(), commonCode.getSeq());
			if(checkCommonCode != null) {
				message = "동일한  하위 코드가 존재합니다.[" + "seq : " + checkCommonCode.getSeq() + ", classCode : "
						+ checkCommonCode.getClassCode() + ", middleCode : " + checkCommonCode.getMiddleCode()
						+ ", detailCode : " + commonCode.getDetailCode() + ", id : " + checkCommonCode.getId()
						+ checkCommonCode.getId() + ", name : " + checkCommonCode.getName()+"]";
				LOG.debug(message);
				return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
			}
		}
				
		//동일 아이디 체크-자신 seq 자료 제외		
		/*
		if(id != null && !"".equals(id)) {			
			count = commonCodeRepository.findDetailCodesByClassCodeAndMiddleCodeAndDetailIdNotSelfSeq(commonCodeOri.getClassCode(), commonCodeOri.getMiddleCode(), id.toLowerCase(), commonCode.getSeq());
			if(count > 0) {
				
				message = "동일한 ID의 코드가 존재합니다.[" + " classCode : "
						+ commonCode.getClassCode() + ", middleCode : " + commonCode.getMiddleCode()
						+ ", id : " + id +"]";
				LOG.debug(message);
				return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
			}
		}		
		*/
		
		if(commonCode.getName() != null && !"".equals(commonCode.getName())) {			
			//동일 이름 체크-자신 seq 자료 제외
			checkCommonCode = commonCodeRepository.findDetailCodesByClassCodeAndMiddleCodeAndDetailNameNotSelfSeq(commonCodeOri.getClassCode(), commonCodeOri.getMiddleCode(), commonCode.getName().toLowerCase(), commonCode.getSeq());
			if(checkCommonCode != null) {
				message = "동일한 이름의 코드가 존재합니다.[" + "seq : " + checkCommonCode.getSeq() + ", classCode : "
						+ checkCommonCode.getClassCode() + ", middleCode : " + checkCommonCode.getMiddleCode()
						+ ", detailCode : " + checkCommonCode.getDetailCode() + ", id : " + checkCommonCode.getId()
						+ checkCommonCode.getId() + ", name : " + commonCode.getName()+"]";
				LOG.debug(message);
				return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
			}			
		}	
				
		CommonCodeDto commonCodeDto = commonCodeService.update(commonCode);
		
		if(commonCodeDto != null ) {				
			return new ResponseEntity<Object>(commonCodeDto, HttpStatus.OK);
		}else {
			message = "코드 수정중 오류가 발생 했습니다.";
			LOG.debug(message);			
			return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);			
		}
	}

	
	// 통합코드 개별 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seq}")
	public <T> ResponseEntity<?> delete(HttpServletRequest req,@PathVariable Long seq) {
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
			Long checkUseCount =0L;
			//코드 사용 체크 부분 많으므로 사용여부를 수정
			//commonCodeService.updateDelete(seq);
			
			//삭제를 위한 체크 부분		
			checkUseCount = commonCodeService.checkDeletable(seq);
			
			//삭제 가능 여부 체크 및 불가능 seqList 반환		
			if(checkUseCount > 0) {			
				return new ResponseEntity<Object>("Delete Code Impossible(Use : "+checkUseCount +")...", HttpStatus.OK);
			} else {
				//삭제처리
				commonCodeService.delete(seq, staff);
				return new ResponseEntity<Object>("Success Delete Code...", HttpStatus.OK);
			}
		} else {
			return new ResponseEntity<>("로그인  정보가 없습니다.", HttpStatus.BAD_REQUEST);
		}

	}
	
}
