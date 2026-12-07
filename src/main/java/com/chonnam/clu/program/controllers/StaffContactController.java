package com.chonnam.clu.program.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.StaffContactDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.CommonCode;
import com.chonnam.clu.program.models.StaffContact;
import com.chonnam.clu.program.repositories.StaffContactRepository;
import com.chonnam.clu.program.services.StaffContactService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.RegexUitls;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/staffcontacts")
public class StaffContactController {
	
	private final Logger LOG = LogManager.getLogger(StaffContactController.class);

	final String STAFF_CONTACT_LIST_FILE = "연락망 목록";
	
	@Autowired
	StaffContactService staffContactService;
	
	@Autowired
	StaffContactRepository staffContactRepository;

	
	// 연락망 목록 조회	
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping(produces = "application/json")
	public <T> ResponseEntity<?> findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
		
		SearchParam searchParam = null;
		SearchParameterSet searchParameterSet = new SearchParameterSet();
		T t = null;
		try {

			searchParam = searchParameterSet.setParams(parameters, null, StaffContact.DEFAULT_ORDER_STRING);
			t = staffContactService.findAll(searchParam, parameters);
			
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
	
		
	// 연락망 개별 조회1
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/{seq}")
	@ResponseBody
	public StaffContactDto getOneBySeq(@PathVariable Long seq) {
		return staffContactService.getOneBySeq(seq);
	}
	
	// 연락망 개별 조회2
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/ids/{id}")
	public StaffContactDto getOneById(@PathVariable String id) {
		return staffContactService.getOneById(id);
	}
	
	// 연락망 등록
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping()
	public ResponseEntity<?> insert(HttpServletRequest req, @RequestBody StaffContact staffContact) {
		
		//이메일 정규식 체크
		if(staffContact.getEmail()!= null && !"".equals(staffContact.getEmail().trim())) {
			if(!RegexUitls.isEmail(staffContact.getEmail())) {
				return new ResponseEntity<>("Email format not available !!!", HttpStatus.INTERNAL_SERVER_ERROR);
			}
		}	
		String clientIp=  NetWorkUtils.getClientIp(req);			
		return new ResponseEntity<Object>(staffContactService.insert(staffContact), HttpStatus.OK);
	}
	
	// 연락처 등록 정보 검색-id(=email)
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/ids/exists")
	public Boolean checkUserById(@RequestBody Map<String, String> param) {
		String id = (String) param.get("id");
		return staffContactService.existsIfId(id);
	}

	// 연락처 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping()
	public StaffContactDto update(HttpServletRequest req,@RequestBody StaffContact staffContact) {
		String clientIp=  NetWorkUtils.getClientIp(req);
		return staffContactService.update(staffContact);
	}

	// 연락처 개별 수정
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/{seq}")
	public StaffContactDto update(@PathVariable Long seq, @RequestBody StaffContact staffContact) {
		return staffContactService.update(seq, staffContact);
	}

	// 연락처 개별, 다중 삭제 (삭제여부)
	@IsAuth(isAuth = Auth.AUTH)
	@DeleteMapping("/{seqs}")
	public void delete(@PathVariable String seqs) {
		List<Long> seqList = new ArrayList<Long>();
		String[] arr = seqs.split(",");
		for (int i = 0; i < arr.length; i++) {
			seqList.add(Long.parseLong(arr[i]));
		}
		staffContactService.delete(seqList);
	}
	
	// 구분 목록 가져오기
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/affiliation")
	public List<CommonCode> list1() {
		return staffContactRepository.getList1();
	}
	
	@IsAuth(isAuth = Auth.AUTH)
	@GetMapping("/jobtitlename")
	public List<CommonCode> list2() {
		return staffContactRepository.getList2();
	}

}
