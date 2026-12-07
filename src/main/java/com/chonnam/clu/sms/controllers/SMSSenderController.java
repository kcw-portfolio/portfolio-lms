package com.chonnam.clu.sms.controllers;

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
import com.chonnam.clu.program.dto.ProgramApplyDto;
import com.chonnam.clu.program.dto.StaffContactDto;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.repositories.Impl.StaffContactRepositoryImpl;
import com.chonnam.clu.program.repositories.Impl.StudentRepositoryImpl;
import com.chonnam.clu.program.services.Impl.ProgramApplyServiceImpl;
import com.chonnam.clu.sms.model.SMSTemplate;
import com.chonnam.clu.sms.service.SMSSerivce;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;

@RestController
@RequestMapping("/api/sms")
public class SMSSenderController {

	private final Logger LOG = LogManager.getLogger(SMSSenderController.class);

	@Autowired
	SMSSerivce sMSSerivce;
	
	@Autowired
	StudentRepositoryImpl studentRepositoryImpl;
	
	@Autowired
	ProgramApplyServiceImpl programApplyServiceImpl;
		
	@Autowired
	StaffContactRepositoryImpl staffContactRepositoryImpl;
	
	@Autowired
	ServiceModeProperties serviceModeProperties;
		
	//메세지 전송
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/students")
	public ResponseEntity<?> sendSMS(@RequestBody SMSTemplate sMSTemplate) {
		ResponseEntity rtnResponseEntity = null;		
		Integer mode = 0;		//(0:정상 모드 , 1:test 모드)
		try {
			
			if("".equals(sMSTemplate.getUsers()) || sMSTemplate.getUsers() == null) {
				return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)					
						.body("문자 메세지 대상 정보가 누락 됐습니다. 확인바랍니다.!!!");
			}
			if("".equals(sMSTemplate.getBody()) || sMSTemplate.getBody() == null) {
				return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)					
						.body("문자 메세지 내용이 누락 됐습니다. 확인바랍니다.!!!");
			}
//			//dev 모드 아닌경우 정상 모드로 처리
//			if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//				mode = 0;
//			}			
			Boolean rtnSMS= sMSSerivce.sendSMS(sMSTemplate, 0, mode);
			rtnResponseEntity =  ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)					
					.body(rtnSMS);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("sendStudentSMS error : " + e.getMessage());
			rtnResponseEntity =  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON)					
					.body("sendStudentSMS error : " + e.getMessage());
		}
		return rtnResponseEntity;
	}
	
	//메세지 전송
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/students/mass")
	public ResponseEntity<?> sendStudentSMS(@RequestParam Map<String, String> parameters, @RequestBody SMSTemplate sMSTemplate) {
		ResponseEntity rtnResponseEntity = null;
		Integer mode = 0;		//(0:정상 모드 , 1:test 모드)
		try {
			
			SearchParam searchParam = null;
			SearchParameterSet searchParameterSet = new SearchParameterSet();
			T t = null;
			List<StudentDto> studentList = null;
			String users="";
			try {
				
				if("".equals(sMSTemplate.getBody()) || sMSTemplate.getBody() == null) {
					return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)					
							.body("문자 메세지 내용이 누락 됐습니다. 확인바랍니다.!!!");
				}

				searchParam = searchParameterSet.setParams(parameters, null);
				searchParam.setLimit(null); //페이징 작업 없음
				studentList = studentRepositoryImpl.findAll(searchParam, parameters);
				int k=0;
				for (int i = 0; i < studentList.size(); i++) {	
					
					if(studentList.get(i).getPhone() != null && !"".equals(studentList.get(i).getPhone())) {						
						users += (studentList.get(i).getPhone().trim() + ",");
						if(i !=0 && (i%100)==0) {		//100건단위
							k++;
							if (users.lastIndexOf(",") > 0) {
								users = users.substring(0, users.length() - 1);
							}
							sMSTemplate.setUsers(users);				
							
//							//dev 모드 아닌경우 정상 모드로 처리
//							if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//								mode = 0;
//							}
							//문자 전송 처리
								Boolean rtnSMS= sMSSerivce.sendSMS(sMSTemplate, 1, mode);
								users="";
						}
					}
				}
				//나머지 문자 전송
				if(users.length() >0 ) {
					k++;
					if (users.lastIndexOf(",") > 0) {
						users = users.substring(0, users.length() - 1);
				    }				
					sMSTemplate.setUsers(users);
//					//dev 모드 아닌경우 정상 모드로 처리
//					if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//						mode = 0;
//					}
					Boolean rtnSMS= sMSSerivce.sendSMS(sMSTemplate, 1, mode);
					users="";
				}
				
				rtnResponseEntity =  ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON)					
						.body("sms send"+ (mode !=0 ? "(test)" : "") + " : " + k + " 건");
				
			}  catch (Exception e) {
				e.printStackTrace();
				LOG.error("error : " + e.getMessage());
				return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
			}
			//rtnResponseEntity =  ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(true);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("sendStudentSMS error : " + e.getMessage());
			rtnResponseEntity =  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON)					
					.body("sendStudentSMS error : " + e.getMessage());
		}
		return rtnResponseEntity;
	}
	
	//메세지 전송-프로그램 이수자 전체 대상 
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/programapplies/programs/{programSeq}/mass")
	public ResponseEntity<?> sendProgramApplySMS(@PathVariable Long programSeq, @RequestBody SMSTemplate sMSTemplate) {
		ResponseEntity rtnResponseEntity = null;
		Integer mode = 0;		//(0:정상 모드 , 1:test 모드)
		try {
			
			List<ProgramApplyDto> programApplyList = null;
			String users="";
			try {
				
				if("".equals(sMSTemplate.getBody()) || sMSTemplate.getBody() == null) {
					return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)					
							.body("문자 메세지 내용이 누락 됐습니다. 확인바랍니다.!!!");
				}
				programApplyList = programApplyServiceImpl.findAll(programSeq, null, null, 0);
				int k=0;
				for (int i = 0; i < programApplyList.size(); i++) {	
					
											
					if(programApplyList.get(i).getStudent() != null && programApplyList.get(i).getStudent().getPhone() != null && !"".equals(programApplyList.get(i).getStudent().getPhone())&& programApplyList.get(i).getStudent().getUseClass() != 0) {						
						users += (programApplyList.get(i).getStudent().getPhone().trim() + ",");
						
						if(i !=0 && (i%100)==0) {		//100건단위
							k++;
							if (users.lastIndexOf(",") > 0) {								
								users = users.substring(0, users.length() - 1);
							}
							sMSTemplate.setUsers(users);
//							//dev 모드 아닌경우 정상 모드로 처리
//							if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//								mode = 0;
//							}
							//문자 전송 처리
							Boolean rtnSMS= sMSSerivce.sendSMS(sMSTemplate, 1, mode);
							users="";
						}
					}
					
				}
				//나머지 문자 전송
				if(users.length() >0 ) {					
					k++;
					if (users.lastIndexOf(",") > 0) {
						users = users.substring(0, users.length() - 1);
					}			
					sMSTemplate.setUsers(users);
//					//dev 모드 아닌경우 정상 모드로 처리
//					if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//						mode = 0;
//					}
					Boolean rtnSMS= sMSSerivce.sendSMS(sMSTemplate, 1, mode);
					users="";
				}				
				rtnResponseEntity =  ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON)					
						.body("sms send"+ (mode !=0 ? "(test)" : "") + " : " + k + " 건");
				
			}  catch (Exception e) {
				e.printStackTrace();
				LOG.error("error : " + e.getMessage());
				return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
			}
			//rtnResponseEntity =  ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(true);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("sendStudentSMS error : " + e.getMessage());
			rtnResponseEntity =  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON)					
					.body("sendStudentSMS error : " + e.getMessage());
		}
		return rtnResponseEntity;
	}
	
	
	//연락망 메시지 전송
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/staffcontacts")
	public ResponseEntity<?> sendSMS2(@RequestParam Map<String, String> parameters, @RequestBody SMSTemplate sMSTemplate) {
		ResponseEntity rtnResponseEntity = null;		
		Integer mode = 0;		//(0:정상 모드 , 1:test 모드)
		try {
			
			if("".equals(sMSTemplate.getUsers()) || sMSTemplate.getUsers() == null) {
				return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)					
						.body("문자 메세지 대상 정보가 누락 됐습니다. 확인바랍니다.!!!");
			}
			if("".equals(sMSTemplate.getBody()) || sMSTemplate.getBody() == null) {
				return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)					
						.body("문자 메세지 내용이 누락 됐습니다. 확인바랍니다.!!!");
			}
//			//dev 모드 아닌경우 정상 모드로 처리
//			if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//				mode = 0;
//			}
			Boolean rtnSMS= sMSSerivce.sendSMS2(sMSTemplate, 0, mode);
			rtnResponseEntity =  ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)					
					.body(rtnSMS);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("sendStaffContactSMS error : " + e.getMessage());
			rtnResponseEntity =  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON)					
					.body("sendStaffContactSMS error : " + e.getMessage());
		}
		return rtnResponseEntity;
	}
	
	//메세지 전송
	@IsAuth(isAuth = Auth.AUTH)
	@PostMapping("/staffcontacts/mass")
	public ResponseEntity<?> sendStaffContactSMS(@RequestParam Map<String, String> parameters, @RequestBody SMSTemplate sMSTemplate) {
		ResponseEntity rtnResponseEntity = null;
		Integer mode = 0;		//(0:정상 모드 , 1:test 모드)
		try {
			
			SearchParam searchParam = null;
			SearchParameterSet searchParameterSet = new SearchParameterSet();
			T t = null;
			List<StaffContactDto> staffContactList = null;
			String users="";
			try {
				
				if("".equals(sMSTemplate.getBody()) || sMSTemplate.getBody() == null) {
					return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)					
							.body("문자 메세지 내용이 누락 됐습니다. 확인바랍니다.!!!");
				}
				searchParam = searchParameterSet.setParams(parameters, null);
				searchParam.setLimit(null); //페이징 작업 없음
				staffContactList = staffContactRepositoryImpl.findAll(searchParam, parameters);
				int k=0;
				for (int i = 0; i < staffContactList.size(); i++) {	
					
					if(staffContactList.get(i).getMobile() != null && !"".equals(staffContactList.get(i).getMobile())) {						
						users += (staffContactList.get(i).getMobile().trim() + ",");
						if(i !=0 && (i%100)==0) {		//100건단위
							k++;
							if (users.lastIndexOf(",") > 0) {
								users = users.substring(0, users.length() - 1);
							}
							sMSTemplate.setUsers(users);				
//							//dev 모드 아닌경우 정상 모드로 처리
//							if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//								mode = 0;
//							}
							//문자 전송 처리
							Boolean rtnSMS= sMSSerivce.sendSMS2(sMSTemplate, 1, mode);
							users="";
						}
					}
				}
				//나머지 문자 전송
				if(users.length() >0 ) {
					k++;
					if (users.lastIndexOf(",") > 0) {
						users = users.substring(0, users.length() - 1);
				    }				
					sMSTemplate.setUsers(users);
//					//dev 모드 아닌경우 정상 모드로 처리
//					if(!"dev".equalsIgnoreCase(serviceModeProperties.getMode())) {
//						mode = 0;
//					}
					Boolean rtnSMS= sMSSerivce.sendSMS2(sMSTemplate, 1, mode);
					users="";
				}
				
				rtnResponseEntity =  ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON)					
						.body("sms send"+ (mode !=0 ? "(test)" : "") + " : " + k + " 건");
				
			}  catch (Exception e) {
				e.printStackTrace();
				LOG.error("error : " + e.getMessage());
				return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
			}
			//rtnResponseEntity =  ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(true);
		} catch (Exception e) {
			e.printStackTrace();
			LOG.error("sendStaffContactSMS error : " + e.getMessage());
			rtnResponseEntity =  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON)					
					.body("sendStaffContactSMS error : " + e.getMessage());
		}
		return rtnResponseEntity;
	}
}
