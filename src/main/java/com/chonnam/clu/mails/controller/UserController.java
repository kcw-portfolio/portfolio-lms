package com.chonnam.clu.mails.controller;

import java.util.Map;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chonnam.clu.mails.mail.General;
import com.chonnam.clu.mails.mail.SendMail;
import com.chonnam.clu.mails.model.Account;
import com.chonnam.clu.mails.model.Template;
import com.chonnam.clu.mails.repositories.AccountRepository;

@RestController
@RequestMapping("/api/mails/template")

public class UserController {

	private static Logger LOG = LogManager.getLogger(General.class);

	@Autowired
	AccountRepository accountRepository;
	

	@Autowired
	General generalSend;

	SendMail reportSend;

//	public UserController(AccountRepository accountRepository){
//		this.accountRepository = accountRepository;
//		reportSend = new Report(this.accountRepository);
//		generalSend = new General(this.accountRepository);
//	}

//	 일반 user mail send
//	 미 테스트 상태
	@PostMapping
	public ResponseEntity sendUserMail(@RequestBody Template template) {
		ResponseEntity re = null;
		boolean a;

		a = Optional.of(template)
				.map(Template::getId)
				.isPresent();

		String templateId = template.getId();
		Map<String, String> argument = template.getArguments();

		String to = template.getTo();
		String subject = template.getSubject();
		String body = template.getBody();

		// 사용할 smtp 메일 주소 get
//		Account account = accountRepository.findTop1ByLimitGreaterThan(0);
		Account account = accountRepository.findBySeq(1L);

		if(a)
			re = ResponseEntity.ok(generalSend.sendMailtoTemplate(account, to, templateId, argument, account.getService()));
		else {
			re = ResponseEntity.ok(generalSend.sendMail(account, to, subject, body, account.getService()));
		}
		return re;
	}

	
	// admin에게 mail send
	@PostMapping("/report")
	public ResponseEntity adminReport(HttpServletRequest httpServletRequest, @RequestBody Template template, HttpSession session) {
		ResponseEntity re = null;

		Account UInfo = (Account) session.getAttribute("LOGIN");

		Optional<String> maybeTemp = Optional.ofNullable(template.getId());

		String templateId = template.getId();
		String subject = template.getSubject();
		String body = template.getBody();
		Map<String, String> argument = template.getArguments();

		Account UI = accountRepository.findBySeq(Long.parseLong("1"));

		if(maybeTemp.isPresent())
			re = ResponseEntity.ok(reportSend.sendMailtoTemplate(UI, null, templateId, argument, UInfo.getService()));
		else
			re = ResponseEntity.ok(reportSend.sendMail(UI, null, subject, body, UInfo.getService()));

		return re;
	}

//	@PostMapping("/login")
//	public void loign(@RequestBody UserInfo userInfo, HttpSession session){
//		userInfo = userRepository.findById(userInfo.getId());
//		session.setAttribute("LOGIN",userInfo);
//	}
//
//	@GetMapping("/logout")
//	public void logout(HttpSession session){
//		session.invalidate();
//	}
}