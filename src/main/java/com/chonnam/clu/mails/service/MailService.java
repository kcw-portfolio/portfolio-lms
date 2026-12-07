package com.chonnam.clu.mails.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.chonnam.clu.mails.mail.General;
import com.chonnam.clu.mails.mail.SendMail;
import com.chonnam.clu.mails.model.Account;
import com.chonnam.clu.mails.model.CommonMailForm;
import com.chonnam.clu.mails.repositories.AccountRepository;
import com.chonnam.clu.program.repositories.StaffContactRepository;
import com.chonnam.clu.program.repositories.StudentRepository;
import com.chonnam.clu.utils.MailSendThread;

@Service
public class MailService {

	private static Logger LOG = LogManager.getLogger(MailService.class);

	@Autowired
	AccountRepository accountRepository;
	
	@Autowired
	StaffContactRepository staffContactRepository;

	@Autowired
	General generalSend;

	SendMail reportSend;

	@Autowired
	private StudentRepository studentRepository;

	//type(0 : 사용자 seq 목록, 1 : 사용자 전화번호 목록)
	//mode(0:정상 모드 , 1:test 모드)
	public ResponseEntity sendMail(CommonMailForm commonMailForm, Integer type, Integer mode) throws IOException {

		ResponseEntity re = null;
		boolean a;

		try {

			// 사용할 smtp 메일 주소 get
			//Account account = accountRepository.findTop1ByLimitGreaterThan(0);
			Account account = accountRepository.findBySeq(2L);
			List<String> studentMails = null;
			//user seq 목록
            if(type == 0) {
				/* 사용자 seq 정보 Mail 정보로 변환 */
            	String[] studentSeqStrs = commonMailForm.getUsers().split(",");
				long[] studentSeqs = Arrays.asList(commonMailForm.getUsers().split(",")).stream().mapToLong(Long::parseLong).toArray();
				studentMails = studentRepository.findStudentMails(studentSeqs);

				//mail 목록
            } else {
            	String[] studentMailStrs = commonMailForm.getUsers().split(",");
            	studentMails = new ArrayList<String>(Arrays.asList(studentMailStrs));		//String Array -> List String
            }
            LOG.info("type : " + type + ", size : " + studentMails.size() );
            for (int i = 0; i < studentMails.size(); i++) {
            	LOG.info("studentMails : " + (studentMails.get(i)));
			} 
            
            int iCount = studentMails.size();
			if (studentMails.size() <= 0) {
				return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body("mail send : " + 0 + " 건");
			}
			
			//정상 모드 아니면 
			if(mode !=0 ) {
				return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body("mail send(test) : " + iCount + " 건");
			}  
			MailSendThread mailSendThread = new MailSendThread();
			mailSendThread.sendMails(generalSend, account, studentMails, commonMailForm);
			
			re = ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body("mail send : " + iCount + " 건");
			

		} catch (RuntimeException e) {
			e.printStackTrace();
			LOG.error("sendMail error : " + e.getMessage());
			re = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON).body("sendMail error : " + e.getMessage());
		}
		return re;
	}

	//연락망 메일보내기
	//type(0 : 사용자 seq 목록, 1 : 사용자 전화번호 목록)
    //mode(0:정상 모드 , 1:test 모드)
	public ResponseEntity sendMail2(CommonMailForm commonMailForm, Integer type, Integer mode) throws IOException {

		ResponseEntity re = null;
		boolean a;

		try {

			// 사용할 smtp 메일 주소 get
			//Account account = accountRepository.findTop1ByLimitGreaterThan(0);
			Account account = accountRepository.findBySeq(2L);
			//user seq 목록
			List<String> staffContactMails = null;
            if(type == 0) {
				/* 사용자 seq 정보 Mail 정보로 변환 */
				String staffContactSeqStrs[] = commonMailForm.getUsers().split(",");
				long[] staffContactSeqs = Arrays.asList(commonMailForm.getUsers().split(",")).stream().mapToLong(Long::parseLong).toArray();
				staffContactMails = staffContactRepository.findStaffContactMails(staffContactSeqs);
	
				//mail 목록
            } else {
            	String[] staffContactMailStrs = commonMailForm.getUsers().split(",");
            	staffContactMails = new ArrayList<String>(Arrays.asList(staffContactMailStrs));		//String Array -> List String
            }
            LOG.debug("type : " + type + ", size : " + staffContactMails.size() );
            
            int iCount = staffContactMails.size();
            if (staffContactMails.size() <= 0) {
            	return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body("mail send : " + 0 + " 건");
            }
            
            //정상 모드 아니면 
			if(mode !=0 ) {
				return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body("mail send(test) : " + iCount + " 건");
			}            
			MailSendThread mailSendThread = new MailSendThread();
			mailSendThread.sendMails(generalSend, account, staffContactMails, commonMailForm);
            re = ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body("mail send : " + iCount + " 건");
            

		} catch (RuntimeException e) {
			e.printStackTrace();
			LOG.error("sendMail error : " + e.getMessage());
			re = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON).body("sendMail error : " + e.getMessage());
		}
		return re;
	}

}
