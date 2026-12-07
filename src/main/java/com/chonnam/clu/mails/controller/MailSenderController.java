package com.chonnam.clu.mails.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chonnam.clu.config.ServiceModeProperties;
import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.mails.mail.General;
import com.chonnam.clu.mails.model.CommonMailForm;
import com.chonnam.clu.mails.service.MailService;
import com.chonnam.clu.program.dto.ProgramApplyDto;
import com.chonnam.clu.program.dto.StaffContactDto;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.repositories.Impl.StaffContactRepositoryImpl;
import com.chonnam.clu.program.repositories.Impl.StudentRepositoryImpl;
import com.chonnam.clu.program.services.Impl.ProgramApplyServiceImpl;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/mails")
public class MailSenderController {

	private static Logger LOG = LogManager.getLogger(General.class);
	
	@Autowired
	MailService mailService;
		
	@Autowired
	StudentRepositoryImpl studentRepositoryImpl;
	
	@Autowired
	ProgramApplyServiceImpl programApplyServiceImpl;
	
	@Autowired
	StaffContactRepositoryImpl staffContactRepositoryImpl;
	
	@Autowired
	ServiceModeProperties serviceModeProperties;	
	
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/students")	
	public ResponseEntity sendStudentListMail(@RequestBody CommonMailForm commonMailForm) {
        
		ResponseEntity re;
		Integer mode = 0;		//(0:정상 모드 , 1:test 모드)
		try {
//			//dev 모드 아닌경우 정상 모드로 처리
//			if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//				mode = 0;
//			}
			re = mailService.sendMail(commonMailForm, 0, mode);
		} catch (IOException e) {			
			e.printStackTrace();
            LOG.error("sendMail error : "+ e.getMessage());
            re = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON)						
					.body("sendMail error : " +e.getMessage());
        
		}
		
		return re;
	}
	
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/students/mass")
	public ResponseEntity sendStudentListMail(@RequestParam Map<String, String> parameters, @RequestBody CommonMailForm commonMailForm) {
        
		ResponseEntity re;
		Integer mode = 0;		//(0:정상 모드 , 1:test 모드)
		try {
			
			SearchParam searchParam = null;
			SearchParameterSet searchParameterSet = new SearchParameterSet();
			T t = null;
			List<StudentDto> studentList = null;
			String users="";
			try {
				
				if("".equals(commonMailForm.getBody()) || commonMailForm.getBody() == null) {
					return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)					
							.body("메일 내용이 누락 됐습니다. 확인바랍니다.!!!");
				}

				searchParam = searchParameterSet.setParams(parameters, null);
				searchParam.setLimit(null); //페이징 작업 없음
				studentList = studentRepositoryImpl.findAll(searchParam, parameters);
				int k=0;
				for (int i = 0; i < studentList.size(); i++) {	
				
					if(studentList.get(i).getEmail() != null && !"".equals(studentList.get(i).getEmail())) {						
						users += (studentList.get(i).getEmail().trim() + ",");
						if(i !=0 && (i%100)==0) {		//100건단위
							k++;
							if (users.lastIndexOf(",") > 0) {
								users = users.substring(0, users.length() - 1);
							}
							commonMailForm.setUsers(users);				//전송 대상 셋팅
//							//dev 모드 아닌경우 정상 모드로 처리
//							if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//								mode = 0;
//							}
							//메일 전송 처리
							re = mailService.sendMail(commonMailForm, 1, mode);
							users="";
						}
					}
				}
				//메일 전송 처리
				if(users.length() >0 ) {
					k++;
					if (users.lastIndexOf(",") > 0) {
						users = users.substring(0, users.length() - 1);
				    }
					commonMailForm.setUsers(users);		//전송 대상 셋팅
//					//dev 모드 아닌경우 정상 모드로 처리
//					if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//						mode = 0;
//					}
					re = mailService.sendMail(commonMailForm, 1, mode);
					users="";
				}
				
			}  catch (Exception e) {
				e.printStackTrace();
				LOG.error("error : " + e.getMessage());
				return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
			}
			re =  ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(true);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("sendMail error : " + e.getMessage());
			re =  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON)					
					.body("sendMail error : " + e.getMessage());
		}
		return re;
	}
	
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/programapplies/programs/{programSeq}/mass")
	public ResponseEntity sendProgramApplyListMail(@PathVariable Long programSeq, @RequestBody CommonMailForm commonMailForm) {
        
		ResponseEntity re;
		Integer mode = 0;		//(0:정상 모드 , 1:test 모드)
		try {
			
			List<ProgramApplyDto> programApplyList = null;
			String users="";
			try {
				
				if("".equals(commonMailForm.getBody()) || commonMailForm.getBody() == null) {
					return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)					
							.body("메일 내용이 누락 됐습니다. 확인바랍니다.!!!");
				}
				programApplyList = programApplyServiceImpl.findAll(programSeq, null, null, 0);
				int k=0;
				for (int i = 0; i < programApplyList.size(); i++) {	
				
					if(programApplyList.get(i).getStudent() != null && programApplyList.get(i).getStudent().getEmail() != null && !"".equals(programApplyList.get(i).getStudent().getEmail()) && programApplyList.get(i).getStudent().getUseClass() != 0) {						
						
						users += (programApplyList.get(i).getStudent().getEmail().trim() + ",");
						if(i !=0 && (i%100)==0) {		//100건단위
							k++;
							if (users.lastIndexOf(",") > 0) {
								users = users.substring(0, users.length() - 1);
							}
							commonMailForm.setUsers(users);				//전송 대상 셋팅
//							//dev 모드 아닌경우 정상 모드로 처리
//							if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//								mode = 0;
//							}
							//메일 전송 처리
							re = mailService.sendMail(commonMailForm, 1, mode);
							users="";
						}
					}
				}
				//메일 전송 처리
				if(users.length() >0 ) {
					k++;
					if (users.lastIndexOf(",") > 0) {
						users = users.substring(0, users.length() - 1);
				    }					
					commonMailForm.setUsers(users);		//전송 대상 셋팅
//					//dev 모드 아닌경우 정상 모드로 처리
//					if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//						mode = 0;
//					}
					re = mailService.sendMail(commonMailForm, 1, mode);
					users="";
				}
				
			}  catch (Exception e) {
				e.printStackTrace();
				LOG.error("error : " + e.getMessage());
				return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
			}
			re =  ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(true);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("sendMail error : " + e.getMessage());
			re =  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON)					
					.body("sendMail error : " + e.getMessage());
		}
		return re;
	}
	 
	//연락망 메일보내기
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/staffcontacts")
	public ResponseEntity sendstaffcontactListMail(@RequestBody CommonMailForm commonMailForm) {
        
		ResponseEntity re;
		Integer mode = 0;		//(0:정상 모드 , 1:test 모드)
		try {
//			//dev 모드 아닌경우 정상 모드로 처리
//			if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//				mode = 0;
//			}
			re = mailService.sendMail2(commonMailForm, 0, mode);
		} catch (IOException e) {			
			e.printStackTrace();
            LOG.error("sendMail error : "+ e.getMessage());
            re = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON)						
					.body("sendMail error : " +e.getMessage());
        
		}
		
		return re;
	}
	
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/staffcontacts/mass")
	public ResponseEntity sendStaffcontactsListMail(@RequestParam Map<String, String> parameters, @RequestBody CommonMailForm commonMailForm) {
        
		ResponseEntity re;
		Integer mode = 0;		//(0:정상 모드 , 1:test 모드)
		try {
			
			SearchParam searchParam = null;
			SearchParameterSet searchParameterSet = new SearchParameterSet();
			T t = null;
			List<StaffContactDto> staffcontactList = null;
			String users="";
			try {
				
				if("".equals(commonMailForm.getBody()) || commonMailForm.getBody() == null) {
					return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)					
							.body("메일 내용이 누락 됐습니다. 확인바랍니다.!!!");
				}

				searchParam = searchParameterSet.setParams(parameters, null);
				searchParam.setLimit(null); //페이징 작업 없음
				staffcontactList = /*studentRepositoryImpl*/staffContactRepositoryImpl.findAll(searchParam, parameters);
//				LOG.info("크기 : " + staffcontactList.size());
				int k=0;
				for (int i = 0; i < staffcontactList.size(); i++) {	
				
					if(staffcontactList.get(i).getEmail() != null && !"".equals(staffcontactList.get(i).getEmail())) {						
						users += (staffcontactList.get(i).getEmail().trim() + ",");
						if(i !=0 && (i%100)==0) {		//100건단위
							k++;
							if (users.lastIndexOf(",") > 0) {
								users = users.substring(0, users.length() - 1);
							}
							commonMailForm.setUsers(users);				//전송 대상 셋팅
//							//dev 모드 아닌경우 정상 모드로 처리
//							if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//								mode = 0;
//							}
							//메일 전송 처리
							re = mailService.sendMail(commonMailForm, 1, mode);
							users="";
						}
					}
				}
				//메일 전송 처리
				if(users.length() >0 ) {
					k++;
					if (users.lastIndexOf(",") > 0) {
						users = users.substring(0, users.length() - 1);
				    }
					commonMailForm.setUsers(users);		//전송 대상 셋팅
//					//dev 모드 아닌경우 정상 모드로 처리
//					if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//						mode = 0;
//					}
					re = mailService.sendMail(commonMailForm, 1, mode);
					users="";
				}
				
			}  catch (Exception e) {
				e.printStackTrace();
				LOG.error("error : " + e.getMessage());
				return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
			}
			re =  ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(true);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("sendMail error : " + e.getMessage());
			re =  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON)					
					.body("sendMail error : " + e.getMessage());
		}
		return re;
	}
}
