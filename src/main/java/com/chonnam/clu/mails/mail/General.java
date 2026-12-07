package com.chonnam.clu.mails.mail;

import com.chonnam.clu.mails.model.Account;
import com.chonnam.clu.mails.model.Template;
import com.chonnam.clu.mails.repositories.AccountRepository;
import com.chonnam.clu.mails.repositories.TemplateRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.mail.*;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Map;
import java.util.Properties;

@Service
public class General implements SendMail {

	private static String user = null;
	private static String password = null;

	@Autowired
	private AccountRepository accountRepository;

	@Autowired
	TemplateRepository templateRepository;

	private static Logger LOG = LogManager.getLogger(General.class);

	@Override
	public ResponseEntity sendMailtoTemplate(Account UI, String receiveAddress, String templateid, Map<String, String> argument, String service) {
		ResponseEntity re = null;
		String customSMTP = "a";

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
			customSMTP = "y";
		} else {
			LOG.info("This account's service name is not exists: " + service);
			re = ResponseEntity.status(400).eTag("This account's service name is not exists: " + service).build();
			return re;
		}

		Session session = Session.getDefaultInstance(prop, new Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(user, password);
			}
		});

		LOG.info("prop: " + session.getDebug());
		Integer rtt = 0;

		try {
			Template template = templateRepository.getById(templateid);

			MimeMessage message = new MimeMessage(session);
			message.setFrom(new InternetAddress(user));

			// TTL count check
			rtt = UI.getLimit();

			// reciever email address
			if (customSMTP.equalsIgnoreCase("y")) {	// send email to user thru custom SMTP
				message.addRecipient(Message.RecipientType.TO, new InternetAddress(receiveAddress));
				re = ResponseEntity.ok("send mail is success!!!");
			} else if (rtt > 0) {	// send email to user from KNOWN SMTP
				message.addRecipient(Message.RecipientType.TO, new InternetAddress(receiveAddress));
				re = ResponseEntity.ok("send mail is success!!!");

				UI.setLimit(UI.getLimit() - 1);
				accountRepository.save(UI);
			} else {
				UI = accountRepository.findTop1ByLimitGreaterThan(0);
				user = UI.getId();
				password = UI.getPassword();
				session = Session.getDefaultInstance(prop, new Authenticator() {
					protected PasswordAuthentication getPasswordAuthentication() {
						return new PasswordAuthentication(user, password);
					}
				});
				message = new MimeMessage(session);
				message.setFrom(new InternetAddress(user));
				message.addRecipient(Message.RecipientType.TO, new InternetAddress(receiveAddress));
				re = ResponseEntity.ok("send mail using other address is success!!!");
				UI.setLimit(UI.getLimit() - 1);
				UI.setUsage(UI.getUsage() + 1);
				accountRepository.save(UI);
			}

			// enter subject
			message.setSubject(template.getSubject());

			if(template.getSubject().equalsIgnoreCase("reset-password")) {
				Account UInfo = accountRepository.findById(argument.get("id"));
				UInfo.setPassword(argument.get("password"));
				accountRepository.save(UInfo);
				message.setText(template.getBody() + "\n\nID: " + argument.get("id") + "\nPassword: " + argument.get("password"));
			} else
				message.setText(template.getBody());

			// send message
			Transport.send(message);
			LOG.info("i'm here  7");
			System.out.println("message sent successfully...");
		} catch (MessagingException e) {
			e.printStackTrace();
		}

		return re;
	}

	@Override
	public ResponseEntity sendMail(Account UI, String receiveAddress, String subject, String content, String service) {
		ResponseEntity re = null;
		String customSMTP = "a";

		user = UI.getId();
		password = UI.getPassword();
		
		Session session = null;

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
			customSMTP = "y";
		} else {
			LOG.info("This account's service name is not exists: " + service);
			re = ResponseEntity.status(400).eTag("This account's service name is not exists: " + service).build();
			return re;
		}

		session = Session.getDefaultInstance(prop, new Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(user, password);
			}
		});

		Integer rtt = 0;
		String msg = "failed to send mail";

		try {
			MimeMessage message = new MimeMessage(session);
			message.setFrom(new InternetAddress(user));

			// TTL count check
			rtt = UI.getLimit();

			// reciever email address
			if (customSMTP.equalsIgnoreCase("y")) {	// send email to user thru custom SMTP
				message.addRecipient(Message.RecipientType.TO, new InternetAddress(receiveAddress));
				re = ResponseEntity.ok("send mail is success!!!");
			} else if (rtt > 0) {	// send email to user
				message.addRecipient(Message.RecipientType.TO, new InternetAddress(receiveAddress));
				re = ResponseEntity.ok("send mail is success!!!");
				UI.setLimit(UI.getLimit() - 1);
				accountRepository.save(UI);
			} else {
				UI = accountRepository.findTop1ByLimitGreaterThan(0);
				user = UI.getId();
				password = UI.getPassword();
				session = Session.getDefaultInstance(prop, new Authenticator() {
					protected PasswordAuthentication getPasswordAuthentication() {
						return new PasswordAuthentication(user, password);
					}
				});
				message = new MimeMessage(session);
				message.setFrom(new InternetAddress(user));
				message.addRecipient(Message.RecipientType.TO, new InternetAddress(receiveAddress));
				re = ResponseEntity.ok("send mail using other address is success!!!");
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
			//System.out.println("message sent successfully...");
		} catch (AddressException e) {
			e.printStackTrace();
		} catch (MessagingException e) {
			e.printStackTrace();
		}

		return re;
	}
}
