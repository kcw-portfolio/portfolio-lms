package com.chonnam.clu.utils;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.chonnam.clu.mails.mail.General;
import com.chonnam.clu.mails.model.Account;
import com.chonnam.clu.mails.model.CommonMailForm;
import com.chonnam.clu.mails.model.Template;

//@Service
public class MailSendThread {
	
	private static final Logger LOG = LogManager.getLogger(MailSendThread.class);
	
	public void sendMailsOld(General generalSend, Account account, String to, String subject, String body, String service) {
		
	    ExecutorService executorService = Executors.newFixedThreadPool(5);
	    
        Runnable runnable = new Runnable() {
             
            @Override
            public void run() {
                //스레드에게 시킬 작업 내용
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;                 
                                
                String message = null;
                try {                
                	generalSend.sendMail(account, to, subject, body, account.getService());
	                
    			} catch (Exception e) {
					message="sendMails error : " + e.getMessage();
					e.printStackTrace();
					LOG.error(message);
				}
                
                
            }
        };
 
        //스레드풀에게 작업 처리 요청
        executorService.execute(runnable);
        //executorService.submit(runnable);         
        //콘솔 출력 시간을 주기 위해 메인스레드 0.1초 sleep을 걸어둠.
        try {
            Thread.sleep(100);
            LOG.debug(">>>>>>>>  end sendMails <<<<<< ");
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } 
	    //스레드풀 종료
	    executorService.shutdown();	 
	}

	public void sendMails(General generalSend, Account account, List<String> studentMails, CommonMailForm commonMailForm) {
		
	    ExecutorService executorService = Executors.newFixedThreadPool(5);
	    
        Runnable runnable = new Runnable() {
             
            @Override
            public void run() {
                //스레드에게 시킬 작업 내용
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;                 
                                
                String message = null;
                boolean a;
                try {                
                	
                	for (String studentMail : studentMails) {
                    	if(studentMail != null && !"".equals(studentMail)){
	                		Template template = new Template();
	                		template.setId(null);
	                		template.setTo(studentMail);
	                		template.setSubject(commonMailForm.getSubject());
	                		template.setBody(commonMailForm.getBody());
	                		a = Optional.of(template)
	        				.map(Template::getId)
	        				.isPresent();
	                		String templateId = template.getId();
	                		Map<String, String> argument = template.getArguments();
	
	                		String to = template.getTo();
	                		String subject = template.getSubject();
	                		String body = template.getBody();
	                		
	                		if(a) {            			
	                			generalSend.sendMailtoTemplate(account, to, templateId, argument, account.getService());
	                			
	                		}
	                		else {
	                			generalSend.sendMail(account, to, subject, body, account.getService());
	                		}
                    	}
                	}
	                
    			} catch (Exception e) {
					message="sendMails error : " + e.getMessage();
					e.printStackTrace();
					LOG.error(message);
				}
                
                
            }
        };
 
        //스레드풀에게 작업 처리 요청
        executorService.execute(runnable);
        //executorService.submit(runnable);         
        //콘솔 출력 시간을 주기 위해 메인스레드 0.1초 sleep을 걸어둠.
        try {
            Thread.sleep(100);
            LOG.debug(">>>>>>>>  end sendMails <<<<<< ");
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } 
	    //스레드풀 종료
	    executorService.shutdown();	 
	}
}
