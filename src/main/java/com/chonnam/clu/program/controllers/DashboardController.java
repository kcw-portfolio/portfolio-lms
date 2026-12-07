package com.chonnam.clu.program.controllers;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chonnam.clu.config.ServiceModeProperties;
import com.chonnam.clu.program.dto.ProgramDto;
import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.models.Program;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.repositories.StaffRepository;
import com.chonnam.clu.program.services.ProgramService;

@RestController
@RequestMapping("/api/dashboards")
public class DashboardController {

	private final Logger LOG = LogManager.getLogger(DashboardController.class);

	@Autowired
	ProgramService programService;
	
	@Autowired
	StaffRepository staffRepository;
	
	@Autowired
	ServiceModeProperties serviceModeProperties;
	
	// 프로그램 목록 조회 - 대시보드용 조회 - 전체트랙 
	@GetMapping("/programs")
	public <T> ResponseEntity<?> findProgramsForDashboard(@RequestParam("count") Integer count) {
		
		List<ProgramDto> list = null;
		if(count == null) count=4;		//기본 count 4로 셋팅
		try {			
			list = programService.findProgramsForDashboardByCourse(null, count);
		} catch (Exception e) {
			
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>("프로그램 조회중 오류가 발생 했습니다.", HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<Object>(list, HttpStatus.OK);		
	}
	
	// 프로그램 목록 조회 - 대시보드용 조회 - 트랙별
	@GetMapping("/programs/tracks/{trackSeq}")
	public <T> ResponseEntity<?> findProgramsForDashboardByCourse(@PathVariable Long trackSeq,@RequestParam(value = "count", required = false) Integer count) {
		
		List<ProgramDto> list = null;
		if(count == null) count=4;		//기본 count 4로 셋팅
		try {			
			list = programService.findProgramsForDashboardByCourse(trackSeq, count);
		} catch (Exception e) {
			
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>("프로그램 조회중 오류가 발생 했습니다.", HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<Object>(list, HttpStatus.OK);		
	}
	
	// 프로그램 목록 조회 - 대시보드용 조회 - 트랙별
	@GetMapping("/programs/count")
	public <T> ResponseEntity<?> findProgramCountsForDashboardByLogin(HttpServletRequest req) {
		
		HttpSession session = req.getSession(false);
		StaffDto staffDto = null;
		Staff staff = null;		
	
		try {			
		
			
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
				return programService.findProgramCountsForDashboardByLogin(staff);					
				
			} else {			
				return new ResponseEntity<>("사용자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}	
			
	}	
	// 프로그램 목록 조회 - 대시보드용 조회 - 트랙별
	@GetMapping("/programs/staff/ids/{id}/count")
	public <T> ResponseEntity<?> findProgramCountsForDashboardByStaff(HttpServletRequest req, @PathVariable String id) {
		
		HttpSession session = req.getSession(false);
		StaffDto staffDto = null;
		Staff staff = null;		
	
		try {
			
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
				staff= staffRepository.findById(id);
			} else {
				//dev 모드인 경우 admin으로 셋팅
				staff= staffRepository.findById("admin");
			}
			if(staff != null ) {	
				return programService.findProgramCountsForDashboardByLogin(staff);					
				
			} else {			
				return new ResponseEntity<>("사용자 정보가 없습니다.", HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("error : " + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}	
			
		}	
}
