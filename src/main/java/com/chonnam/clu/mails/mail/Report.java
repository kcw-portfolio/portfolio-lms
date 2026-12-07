package com.chonnam.clu.mails.mail;

import com.chonnam.clu.mails.model.Account;
import com.chonnam.clu.mails.model.Template;
import com.chonnam.clu.mails.repositories.AccountRepository;
import com.chonnam.clu.mails.repositories.TemplateRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.ResponseEntity;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Map;
import java.util.Properties;

public class Report implements SendMail{

	private static String user = null;
	private static String password = null;

	private AccountRepository accountRepository;
	private static TemplateRepository templateRepository;

	private static Logger LOG = LogManager.getLogger(Report.class);

	public Report(AccountRepository repository){
		this.accountRepository = repository;
	}

	@Override
	public ResponseEntity sendMail(Account UI, String receiveAddress, String subject, String content, String service) {
		ResponseEntity re = null;

		user = UI.getId();
		password = UI.getPassword();

		Properties prop = new Properties();

		if(service.equalsIgnoreCase("gmail")) {
			prop.put("mail.smtp.host", "smtp.gmail.com");
			prop.put("mail.smtp.port", 465);
			prop.put("mail.smtp.auth", "true");
			prop.put("mail.smtp.ssl.enable", "true");
			prop.put("mail.smtp.ssl.trust", "smtp.gmail.com");
		} else if(service.equalsIgnoreCase("hotmail")) {
			prop.put("mail.smtp.host", "smtp-mail.outlook.com");
			prop.put("mail.smtp.port", 587);
			prop.put("mail.smtp.auth", "true");
			prop.put("mail.smtp.starttls.enable", "true");
		} else if(service.equalsIgnoreCase("standalone")) {
			prop.put("mail.smtp.host", "192.168.0.160");
			prop.put("mail.smtp.port", 25);
			prop.put("mail.smtp.auth", "true");
		} else {
			LOG.info("This account's service name is not exists: " + service);
			re = ResponseEntity.status(400).eTag("This account's service name is not exists: " + service).build();
			return re;
		}

		Session session = Session.getDefaultInstance(prop, new javax.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(user, password);
			}
		});

		Integer rtt = 0;
		
		try {
			MimeMessage message = new MimeMessage(session);
			message.setFrom(new InternetAddress(user));
			
			// TTL count check
			rtt = UI.getLimit();
			
			// reciever email address
			if (rtt > 0) {					// send email to admin
				message.addRecipient(Message.RecipientType.TO, new InternetAddress("yhs@imrbiz.co.kr"));
				re = ResponseEntity.ok("send mail to Administrator is success!!!");
				UI.setLimit(UI.getLimit() - 1);
				UI.setUsage(UI.getUsage() + 1);
				accountRepository.save(UI);
			}
			else {
				UI = accountRepository.findTop1ByLimitGreaterThan(0);
				user = UI.getId();
				password = UI.getPassword();
				session = Session.getDefaultInstance(prop, new javax.mail.Authenticator() {
					protected PasswordAuthentication getPasswordAuthentication() {
						return new PasswordAuthentication(user, password);
					}
				});
				message = new MimeMessage(session);
				message.setFrom(new InternetAddress(user));
				message.addRecipient(Message.RecipientType.TO, new InternetAddress(receiveAddress));
				re = ResponseEntity.ok("send mail to Administrator using other address is success!!!");
				UI.setLimit(UI.getLimit() - 1);
				UI.setUsage(UI.getUsage() + 1);
				accountRepository.save(UI);
			}

			// enter subject
			message.setSubject(subject);

			// enter content
			message.setText(content);

			// send message
			Transport.send(message);

			System.out.println("message sent successfully...");
		} catch (MessagingException e) {
			e.printStackTrace();
		}

		return re;
	}

	@Override
	public ResponseEntity sendMailtoTemplate(Account UI, String receiveAddress, String templateId, Map<String, String> argument, String service) {
		ResponseEntity re = null;

		user = UI.getId();
		password = UI.getPassword();

		Properties prop = new Properties();

		if(service.equalsIgnoreCase("gmail")) {
			prop.put("mail.smtp.host", "smtp.gmail.com");
			prop.put("mail.smtp.port", 465);
			prop.put("mail.smtp.auth", "true");
			prop.put("mail.smtp.ssl.enable", "true");
			prop.put("mail.smtp.ssl.trust", "smtp.gmail.com");
		} else if(service.equalsIgnoreCase("hotmail")) {
			prop.put("mail.smtp.host", "smtp-mail.outlook.com");
			prop.put("mail.smtp.port", 587);
			prop.put("mail.smtp.auth", "true");
			prop.put("mail.smtp.starttls.enable", "true");
		} else if(service.equalsIgnoreCase("standalone")) {
			prop.put("mail.smtp.host", "localhost");
			prop.put("mail.smtp.port", 25);
			prop.put("mail.smtp.auth", "true");
		} else {
			LOG.info("This account's service name is not exists: " + service);
			re = ResponseEntity.status(400).eTag("This account's service name is not exists: " + service).build();
			return re;
		}

		Session session = Session.getDefaultInstance(prop, new javax.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(user, password);
			}
		});

		Integer rtt = 0;

		try {
			Template template = templateRepository.getById(templateId);

			MimeMessage message = new MimeMessage(session);
			message.setFrom(new InternetAddress(user));

			// TTL count check
			rtt = UI.getLimit();

			// reciever email address
			if (rtt > 0) {					// send email to admin
				message.addRecipient(Message.RecipientType.TO, new InternetAddress("yhs@imrbiz.co.kr"));
				re = ResponseEntity.ok("send mail to Administrator is success!!!");
				UI.setLimit(UI.getLimit() - 1);
				UI.setUsage(UI.getUsage() + 1);
				accountRepository.save(UI);
			}
			else {
				UI = accountRepository.findTop1ByLimitGreaterThan(0);
				user = UI.getId();
				password = UI.getPassword();
				session = Session.getDefaultInstance(prop, new javax.mail.Authenticator() {
					protected PasswordAuthentication getPasswordAuthentication() {
						return new PasswordAuthentication(user, password);
					}
				});
				message = new MimeMessage(session);
				message.setFrom(new InternetAddress(user));
				message.addRecipient(Message.RecipientType.TO, new InternetAddress(receiveAddress));
				re = ResponseEntity.ok("send mail to Administrator using other address is success!!!");
				UI.setLimit(UI.getLimit() - 1);
				UI.setUsage(UI.getUsage() + 1);
				accountRepository.save(UI);
			}

			message.setSubject(template.getSubject());

			Map<String, String> accountmap = null;
			assert false;
			accountmap.put("password", UI.getPassword());

			if(template.getSubject().equalsIgnoreCase("reset-password")) {
				message.setText(accountmap.get("password"));
			} else
				message.setText(template.getBody());

			// send message
			Transport.send(message);

			System.out.println("message sent successfully...");
		} catch (MessagingException e) {
			e.printStackTrace();
		}

		return re;
	}
}
