package com.chonnam.clu.program.controllers;

import static java.util.Objects.nonNull;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.dto.StaffDto;
import com.chonnam.clu.program.dto.StudentDto;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.program.models.AuthLevel;
import com.chonnam.clu.program.models.Staff;
import com.chonnam.clu.program.models.Student;
import com.chonnam.clu.program.services.AuthLevelService;
import com.chonnam.clu.program.services.StaffService;
import com.chonnam.clu.program.services.StudentService;
import com.chonnam.clu.sms.model.SMSTemplate;
import com.chonnam.clu.sms.service.SMSSerivce;
import com.chonnam.clu.utils.BCryptHelper;
import com.chonnam.clu.utils.Login;
import com.chonnam.clu.utils.RegexUitls;

@RestController
@RequestMapping("/api/users")
public class UserAuthController {

	private final Logger LOG = LogManager.getLogger(UserAuthController.class);

	@Autowired
	StudentService studentService;
	
	@Autowired
	StaffService staffService;

	@Autowired
	AuthLevelService authLevelService;

	@Autowired
    SMSSerivce smsSerivce;


	// 로그아웃 Get 방식
	@IsAuth
	@GetMapping("/logout")
	public void findLogoutGet(HttpSession session) {
		try {
			session.removeAttribute("LOGIN");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	// 로그인
	@IsAuth
	@PostMapping("/login")
	public <T> T login(@RequestBody Login login, HttpSession session) {
		StudentDto student = null;
		StaffDto staff = null;
		T t= null;
		try {
				if(session.getAttribute("LOGIN") != null) {
					session.removeAttribute("LOGIN");
				}
				boolean result = false;
				//아이디 - 이메일 정규식 체크
				if(RegexUitls.isEmail(login.getId())) {
					result= studentService.checkLogin(login.getId(), login.getPassword());
					if(result) {
						student = studentService.getOneById(login.getId());					
						if(student != null) {						
							session.setAttribute("LOGIN",  student);
							t =  (T) student;
						} else {
							LOG.error("user info not available");
						}
					} else {
						LOG.error("login fail");
					}
				} else {
					result= staffService.checkLogin(login.getId(), login.getPassword());
					
					if(result) {
						staff = staffService.getOneById(login.getId());					
						if(staff != null) {
							session.setAttribute("LOGIN",  staff);
							t =  (T) staff;
						} else {
							LOG.error("user info not available");
						}
					} else {
						LOG.error("login fail");
					}
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return t;
	}	
	
	// 로그아웃 Post 방식
	@IsAuth
	@PostMapping("/logout")
	public void findLogoutPost(@RequestBody Login login, HttpSession session) {
		try {
			session.removeAttribute("LOGIN");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}	

	// 로그인 정보 복원
	@IsAuth
	@PostMapping("/login/restore")
	public ResponseEntity<?> findLoginReload(@RequestBody Login login, HttpSession session) {
		StudentDto student = null;
		StaffDto staff = null;
		String message ="";			
		try {
			
			if(RegexUitls.isEmail(login.getId())) {
				student = (StudentDto) session.getAttribute("LOGIN");				
				if (student!=null && student.getId().equals(login.getId())) {
					return new ResponseEntity<Object>(student, HttpStatus.OK);
				} else {				         
	            	session.setAttribute("LOGIN", null);            	
	            	return new ResponseEntity<>("null", HttpStatus.NOT_FOUND);
				}
			} else {
				staff = (StaffDto) session.getAttribute("LOGIN");
				if (staff!=null && staff.getId().equals(login.getId())) {
					return new ResponseEntity<Object>(staff, HttpStatus.OK);
				} else {				         
	            	session.setAttribute("LOGIN", null);            	
	            	return new ResponseEntity<>("null", HttpStatus.NOT_FOUND);
				}
			}
		} catch (Exception e) {
			message=e.getMessage();
			LOG.error(message);
			e.printStackTrace();
			return new ResponseEntity<>("null", HttpStatus.BAD_REQUEST);
		}
	}

	//학생 기존 패스워드 동일 여부
	@IsAuth
	@PostMapping("/check")
	public boolean checkPassword(@RequestBody Map<String,Object> userInfo, HttpSession session){

		String password ="";

		if(nonNull(userInfo.get("p"))){
			password = (String)userInfo.get("p");
		}

		StudentDto studentDto = (StudentDto)session.getAttribute("LOGIN");
		return studentService.checkUserPassword(studentDto,password);

	}

	//학생 패스워드 변경
	@IsAuth(isAuth = Auth.AUTH)
	@PutMapping("/change")
	public boolean changePassword(@RequestBody Map<String,String> userInfo, HttpSession session){

		String password ="";
		if(nonNull(userInfo.get("p"))){
			password = userInfo.get("p");
		}

		StudentDto studentDto = (StudentDto)session.getAttribute("LOGIN");
		return studentService.updateUserPassword(studentDto,password);
	}

	//학생 아이디 찾기
	@IsAuth
	@PostMapping("/search")
	public String findUserId(@RequestBody Map<String,String> userInfo,HttpSession session){
		
		/* 이메일 정규식 */
		String rule ="^[0-9a-zA-Z]([-_.]?[0-9a-zA-Z])*@[0-9a-zA-Z]([-_.]?[0-9a-zA-Z])*.[a-zA-Z]{2,3}$";
		String userName="";
		String userEmail="";

		if(nonNull(userInfo.get("email"))){
			userEmail = userInfo.get("email");
		}

		if(nonNull(userInfo.get("name"))){
			userName = userInfo.get("name");
		}
		

		userName=userName.toLowerCase();
		userEmail = userEmail.toLowerCase();

		return studentService.findByNameAndEmail(userName,userEmail);
	}

	/**
	* @text
	* @author cjy
	* @since 2020-07-01 오전 11:26
	* @comments 비밀번호 초기화 전 이름 | 아이디 | 핸드폰 번호에 해당되는 사용자 존재 여부
	*
	**/
	@IsAuth
	@PostMapping("/reset")
    public ResponseEntity<?> resetPassword(@RequestBody Map<String,String> userInfo){

	    BCryptHelper bCryptHelper = new BCryptHelper();
	    if(nonNull(userInfo.get("id")) && nonNull(userInfo.get("name")) && nonNull(userInfo.get("phone"))){

	        LOG.info(userInfo.get("id"));
	        LOG.info(userInfo.get("name"));
	        LOG.info(userInfo.get("phone"));

	        if(RegexUitls.isEmail(userInfo.get("id"))){
	            //학생
                Student student = studentService.findByEmailAndNameAndPhone(userInfo);

                if(nonNull(student)) {

                    StringBuilder pw = new StringBuilder();
                    for (int i = 0; i < 8; i++) {
                        pw.append((char) ((Math.random() * 26) + 97));
                    }
                    StringBuilder body = new StringBuilder();
                    body.append("임시 비밀번호 ["+pw.toString()+"]");
                    SMSTemplate smsTemplate = new SMSTemplate();
                    smsTemplate.setUsers(userInfo.get("phone"));
                    smsTemplate.setBody(body.toString());
                    try {
                        smsSerivce.sendNewPassword(smsTemplate);
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                    student.setPassword(pw.toString());
                    student = bCryptHelper.SetStudentPW(student);
                    student = studentService.updatePassword(student);
                    return new ResponseEntity<>(true,HttpStatus.OK);
                }else{
                    return new ResponseEntity<>("empty Value",HttpStatus.OK);
                }

            }else{
	            //관리자
                Staff staff = staffService.findByIdAndPasswordAndPhone(userInfo);
                
           
                
            }
        }else{
	        return new ResponseEntity<>("empty Value",HttpStatus.OK);
        }

	    return new ResponseEntity<>(false,HttpStatus.OK);

    }
	
	@IsAuth
	@PostMapping("/use")
	public boolean checkUserUseClass(@RequestBody Login login) {
		boolean result = false;
		try {
				//아이디 - 이메일 정규식 체크
				if(RegexUitls.isEmail(login.getId())) {
					result= studentService.checkUseClass(login.getId());
//					if(result) {
//						return true;
//					} else {
//						return false;
//					}
				} else {
					result= staffService.checkUseClass(login.getId());
					
//					if(result) {
//						return true;
//					} else {
//						return false;
//					}
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}	

	@IsAuth
	@GetMapping("/levels")
	public List<AuthLevel> getUserLevels(){
		//임시 student 1 Admin 990 system 999
		return authLevelService.getAuthLevels();
	};

	@IsAuth
	@GetMapping("/certification")
    public boolean hasCertificate(HttpSession httpSession){

	    StaffDto staffDto;
	    StudentDto studentDto;

	    return false;
    }


    /**
    * @text
    * @author cjy
    * @since 2020-07-02 오후 5:57
    * @comments 현재 로그인한 관리자 seq번호
    *
    **/
	@IsAuth(isAuth = Auth.AUTH)
    @GetMapping("/info")
	public ResponseEntity currentUserInfo(HttpSession session){

    	ResponseEntity entity;
    	entity = new ResponseEntity<>("please login",HttpStatus.OK);
    	StaffDto staffDto;

    	if(nonNull(session.getAttribute("LOGIN"))){
    		staffDto = (StaffDto)session.getAttribute("LOGIN");
    		entity = new ResponseEntity<>(staffDto.getSeq(),HttpStatus.OK);
		}
    	return entity;
	};

}
