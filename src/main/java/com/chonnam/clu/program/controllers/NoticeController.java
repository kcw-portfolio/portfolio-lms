package com.chonnam.clu.program.controllers;

import java.util.ArrayList;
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
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.NoticeDto;
import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.CommonSpec;
import com.chonnam.clu.program.models.Notice;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.repositories.StaffRepository;
import com.chonnam.clu.program.services.NoticeService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/notices")
public class NoticeController {

	private final Logger LOG = LogManager.getLogger(NoticeController.class);

	@Autowired
	NoticeService noticeService;

	@Autowired
	StaffRepository staffRepository;
	
	@Autowired
	ServiceModeProperties serviceModeProperties;
	
	// 공지사항 목록 조회
	@GetMapping()
	public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null);
			t = noticeService.findAll(searchParam, parameters);

		} catch (Exception e) {
			LOG.error("error : " + e.getMessage());
		}
		return t;
	}
	
	// 공지사항 개별 조회
	@GetMapping("/{seq}")
	public NoticeDto getOneBySeq(@PathVariable Long seq) {
		return noticeService.getOneBySeq(seq);
	}
	
	// 공지사항 개별 조회
	@GetMapping("/ids/{id}")
	public NoticeDto getOneById(@PathVariable String id) {
		return noticeService.getOneById(id);
	}
	
	// 공지사항 입력
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public <T> ResponseEntity<?> insert(HttpServletRequest req, @RequestBody Notice notice) {
		LOG.debug("notice body is: "+notice.getBody());
		LOG.debug("notice title is: "+notice.getTitle());
		String clientIp=  NetWorkUtils.getClientIp(req);
		HttpSession session = req.getSession();
		
		try {
			
			StaffDto staffDto = null;
			Staff staff = null;	
			//dev 모드가 아닌경우 로그인 체크 
			if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {			
				staffDto = (StaffDto)session.getAttribute("LOGIN");
				
				if(staffDto == null) {
					return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
				}
				staff= staffRepository.findById(staffDto.getId());
				
			} else {
				//dev 모드인 경우 admin으로 셋팅
				staff= staffRepository.findById("admin");
			}
			notice.setInsertedIp(clientIp);
			if(staff != null ) {
				notice.setInsertedId(staff.getSeq());
			}
			assert staff != null;
			notice.setName(staff.getName());
			NoticeDto noticeDto = noticeService.insert(notice);
			if(noticeDto != null ) {				
				return new ResponseEntity<Object>(noticeDto, HttpStatus.OK);
			}else {
				return new ResponseEntity<>("자료 등록중 오류가 발생 했습니다.", HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("Notice insert error :" + e.getMessage());
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}


	// 공지사항 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public <T> ResponseEntity<?> update(HttpServletRequest req, @RequestBody Notice notice) {
		HttpSession session = req.getSession();
		
		String clientIp=  NetWorkUtils.getClientIp(req);
		notice.setUpdatedIp(clientIp);		
		StaffDto staffDto = null;
		Staff staff = null;	
		//dev 모드가 아닌경우 로그인 체크 
		if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {			
			staffDto = (StaffDto)session.getAttribute("LOGIN");
			
			if(staffDto == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			staff= staffRepository.findById(staffDto.getId());
			
		} else {
			//dev 모드인 경우 admin으로 셋팅
			staff= staffRepository.findById("admin");
		}
		
		if(staff != null ) {
			notice.setUpdatedId(staff.getSeq());
		}
		NoticeDto noticeDto = noticeService.update(notice);
		if(noticeDto != null ) {				
			return new ResponseEntity<Object>(noticeDto, HttpStatus.OK);
		}else {
			return new ResponseEntity<>("자료 수정중 오류가 발생 했습니다.", HttpStatus.BAD_REQUEST);
		}
		
	}
	
	// 공지사항 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/ids/{id}")
	public  <T> ResponseEntity<?> update(HttpServletRequest req, @PathVariable String id, @RequestBody Notice notice) {
		HttpSession session = req.getSession();
		
		String clientIp=  NetWorkUtils.getClientIp(req);
		notice.setUpdatedIp(clientIp);		
		StaffDto staffDto = null;
		Staff staff = null;	
		//dev 모드가 아닌경우 로그인 체크 
		if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {			
			staffDto = (StaffDto)session.getAttribute("LOGIN");
			
			if(staffDto == null) {
				return new ResponseEntity<>("로그인 후 사용가능합니다..", HttpStatus.BAD_REQUEST);
			}
			staff= staffRepository.findById(staffDto.getId());
			
		} else {
			//dev 모드인 경우 admin으로 셋팅
			staff= staffRepository.findById("admin");
		}
		
		if(staff != null ) {
			notice.setUpdatedId(staff.getSeq());
		}
		NoticeDto noticeDto = noticeService.update(id, notice);
		if(noticeDto != null ) {				
			return new ResponseEntity<Object>(noticeDto, HttpStatus.OK);
		}else {
			return new ResponseEntity<>("자료 수정중 오류가 발생 했습니다.", HttpStatus.BAD_REQUEST);
		}
		
		
	}
	
	// 공개자료실 조회수
	@PutMapping("/{seq}")
	public void getClickCount(HttpServletRequest req, @PathVariable Long seq, @RequestParam Map<String, String> params) {
		HttpSession session = req.getSession();
		try {
//			StaffDto staffDto = null;
			
//			staffDto = (StaffDto)session.getAttribute("LOGIN");
			
			if(/*staffDto*/session.getAttribute("LOGIN") == null) {
				LOG.error("LOGIN 필요");
				if(params.get("visited") == "false" || "false".equals(params.get("visited"))) {
					noticeService.countUpdate(seq);
				}
			} else {
				if(params.get("visited") == "false" || "false".equals(params.get("visited"))) {
					noticeService.countUpdate(seq);		
				}
			}
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			LOG.error("notice count error :" + e.getMessage());
		}	
	}

	// 공지사항 개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		noticeService.delete(seqList);
	}

	//	공지사항 검색
	@GetMapping("/search")
	public Map<String,Object> searchNotice(@RequestParam Map<String, String> params,Pageable pageable) {
		Integer pageNum;
		pageNum = pageable.getPageNumber();

		if(pageNum > 0)
			pageNum--;

		pageable = PageRequest.of(pageNum, pageable.getPageSize(), Sort.by("seq").descending());
		Specification<Notice> noticeSpecification = CommonSpec.findNoticeByFilter(params);

		return noticeService.findByStartDateAndEndDate(noticeSpecification,pageable);
	}
}
