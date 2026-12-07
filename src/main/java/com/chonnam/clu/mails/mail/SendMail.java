package com.chonnam.clu.mails.mail;


import com.chonnam.clu.mails.model.Account;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public interface SendMail {
    ResponseEntity sendMail(Account UI, String receiveAddress, String subject, String content, String service);
    ResponseEntity sendMailtoTemplate(Account UI, String receiveAddress, String templateId, Map<String, String> argument, String service);
}