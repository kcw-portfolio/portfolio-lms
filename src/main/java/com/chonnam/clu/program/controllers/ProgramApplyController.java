package com.chonnam.clu.program.controllers;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
import com.chonnam.clu.file.models.ProgramApplySpec;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.ProgramApplyDto;
import com.chonnam.clu.program.dto.ProgramApplyTotalDto;
import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.ProgramApply;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.StudentCount;
import com.chonnam.clu.program.repositories.ProgramRepository;
import com.chonnam.clu.program.repositories.StaffRepository;
import com.chonnam.clu.program.services.ProgramApplyService;
import com.chonnam.clu.program.services.ProgramService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/programapplies")
public class ProgramApplyController {

	private final Logger LOG = LogManager.getLogger(ProgramApplyController.class);

	@Autowired
	ProgramApplyService programApplyService;

	@Autowired
	ProgramRepository programRepository;
	
	@Autowired
	ProgramService programService;
	
	@Autowired
	StaffRepository staffRepository;
	
	@Autowired
	ServiceModeProperties serviceModeProperties;
		
	// 프로그램 이수 학생 목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, ProgramApply.DEFAULT_ORDER_STRING);
			t = programApplyService.findAll(null, searchParam, parameters, 0);	//0:NonStudentMode

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	//프로그램별 프로그램 이수 학생 목록 조회
	//Old
	/*
	@GetMapping("/programs/{programSeq}")
	public  List<ProgramApplyDto> getListByProgram(@PathVariable Long programSeq) {
		return programApplyService.getListByProgram(programSeq);
	}
	*/
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/programs/{programSeq}")
	public  <T> T getListByProgram(@PathVariable Long programSeq,@RequestParam Map<String, String> parameters) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, ProgramApply.DEFAULT_ORDER_STRING);
			t = programApplyService.findAll(programSeq, searchParam, parameters, 0);	//0:NonStudentMode

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	
	//프로그램별 인원 정보 반환
	@GetMapping("/programs/{programSeq}/counts")
	public  <T> ResponseEntity<?> getStudentCountByProgram(@PathVariable Long programSeq) {
		
		try {
			StudentCount studentCount =  programApplyService.getStudentCountByProgram(programSeq);
			return new ResponseEntity<Object>(studentCount, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>("인원수 자료 조회중 오류가 발생 했습니다.", HttpStatus.BAD_REQUEST);			
		}
	}
	
	//학생별 프로그램 이수 학생 목록 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/students/{studentSeq}")
	public  List<ProgramApplyDto> getListByStudent(@PathVariable Long studentSeq) {
		
		return programApplyService.getListByStudent(studentSeq);
		
	}
	
	//학생별 프로그램 이수 학생 목록 조회 (페이징)
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/students/{studentSeq}/page")
	public  ProgramApplyTotalDto getListByStudentPage(@PathVariable Long studentSeq ,@RequestParam Map<String, String> parameters) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
//		T t = null;	
		try {
			searchParam = searchParameterSet.setParams(parameters, null, ProgramApply.DEFAULT_ORDER_STRING);
//			t = programApplyService.findAll(programSeq, searchParam, parameters, 0);	//0:NonStudentMode		
		} catch (Exception e) {
			// TODO: handle exception
			LOG.error("error : " + e.getMessage());
		}
		
		return programApplyService.getListByStudentPage(studentSeq, searchParam, parameters);
	}
	
	// 프로그램 이수 개별 조회
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	public ProgramApplyDto getOneBySeq(@PathVariable Long seq) {
		return programApplyService.getOneBySeq(seq);
	}
	
	//프로그램별/학생별 프로그램 이수 정보 반환
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/programs/{programSeq}/students/{studentSeq}")
	public  <T> ResponseEntity<?> getProgramSeqAndStudentSeq(@PathVariable Long programSeq, @PathVariable Long studentSeq) {
		
		try {
			ProgramApplyDto programApplyDto = programApplyService.getProgramSeqAndStudentSeq(programSeq, studentSeq);
			return new ResponseEntity<Object>(programApplyDto, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>("자료 조회중 오류가 발생 했습니다.", HttpStatus.BAD_REQUEST);			
		}
	}
	
	// 프로그램  신청 학생 입력(학생 개별 온라인 신청 등록)
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public <T> ResponseEntity<?> insert(HttpServletRequest req, @RequestBody ProgramApply programApply) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		
		//프로그램 상태 체크-마감 상태인지 
		Integer status = programService.getOneBySeq(programApply.getProgram().getSeq()).getProgramStatus();
		if(status >= 1) {
			return new ResponseEntity<>("이미 마감된 프로그램이거나 신청 할 수 없는 프로그램 입니다.", HttpStatus.BAD_REQUEST);
		}
		programApply.setInsertedIp(clientIp);
		
		ProgramApplyDto programApplyDto = programApplyService.insert(programApply);
		
		if(programApplyDto != null ) {
			return new ResponseEntity<Object>(programApplyDto, HttpStatus.OK);
		} else {			
			return new ResponseEntity<>("등록중 오류가 발생 했습니다.", HttpStatus.BAD_REQUEST);
		}
	}
	
	// 프로그램 신청 학생 입력-프로그램별
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/programs/{programSeq}")
	public <T> ResponseEntity<?> insertMulti(HttpServletRequest req, @PathVariable Long programSeq, @RequestBody List<ProgramApply> programApplies) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		List<ProgramApplyDto> list = null;
		Program program = programRepository.findBySeq(programSeq);
		//프로그램 상태 체크-마감 상태인지 
		Integer status = programService.getOneBySeq(program.getSeq()).getProgramStatus();
		if(status != 1 && status != 2) {
			return new ResponseEntity<>("마감이거나 신청 상태 프로그램만 참여 학생을 추가 할 수 있습니다.", HttpStatus.BAD_REQUEST);
		}		
		
		for (ProgramApply programApply : programApplies) {
			if(program != null ) programApply.setInsertedIp(clientIp);		
			if(program != null ) programApply.setProgram(program);
		}
		list = programApplyService.insertMulti(programSeq, programApplies);
		return new ResponseEntity<Object>(list, HttpStatus.OK);
	}

	//@RequestParam Map<String, String> parameters,
	// 프로그램 신청 학생 이수처리
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/completition")
	//public <T> ResponseEntity<?> updateCompletition(HttpServletRequest req, @RequestBody List<Long> seqList) {
	public <T> ResponseEntity<?> updateCompletition(HttpServletRequest req, @RequestBody Map<String, Object> parameters) {
		HttpSession session = req.getSession(false);
		
		StaffDto staffDto = null;
		Staff staff = null;
		Date completionDate = new Date();
		List<Integer> seqListOri = new ArrayList<Integer>();
		List<Long> seqList = new ArrayList<Long>();
		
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
		
		if(parameters != null && parameters.get("date") != null && !"".equalsIgnoreCase((String) parameters.get("date"))) {
			try {
				completionDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").parse((String) parameters.get("date") + " 00:00:00.000");				
			} catch (Exception e) {
				e.printStackTrace();
				LOG.error("updateCompletition Date Parse error : " + e.getMessage());
			}
		}
		
		if(parameters != null && parameters.get("data") != null) {			
			seqListOri = (List<Integer>) parameters.get("data");			
			for (int i = 0; i < seqListOri.size(); i++) {
				//만족도 조사여부 체크-만족도 조사자만 이수 대상 됨
				ProgramApplyDto programApplyDto  = programApplyService.getOneBySeq((long)seqListOri.get(i));								
				if(programApplyDto != null) {
					if(programApplyDto.getSatisfactionStatus()) {					
						seqList.add((long)seqListOri.get(i));
					}
				}
			}
		} else {
			return new ResponseEntity<>("이수 처리 대상이 존재 하지 않음..", HttpStatus.BAD_REQUEST);
		}
		return programApplyService.updateCompletition(seqList, staff, completionDate);
	
	}
		
	// 프로그램 신청 학생 개별 수정
	@PutMapping()
	@IsAuth(isAuth = Auth.AUTH)
	public ProgramApplyDto update(HttpServletRequest req, @RequestBody ProgramApply programApply) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		
		//추후 수정할것
		//programApply.setUpdatedIp(clientIp);
		return programApplyService.update(programApply);
	}

	// 프로그램 신청 학생 개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		programApplyService.delete(seqList);
	}

	@GetMapping("/all/notuse")
	public Map<String,Map<String,Map<String,List<ProgramApplyDto>>>> getDatasWithPageAndSearchOpt(Pageable pageable, @RequestParam Map<String,String> filters){
		Specification<ProgramApply> specification = ProgramApplySpec.likePredicate(filters);
		return programApplyService.getAllBySpec(specification,pageable);
	}

	@GetMapping("/all/{studentSeq}")
	public Map<String,Object> findAll(Pageable pageable,@PathVariable("studentSeq") Long seq){

			pageable = PageRequest.of(pageable.getPageNumber()-1,pageable.getPageSize(),Sort.by("seq"));
			return programApplyService.getAllByPageAble(pageable,seq);
	}
}
