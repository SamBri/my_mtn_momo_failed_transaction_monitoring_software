package com.codefilms.notification.impl;

import java.util.Properties;
import java.util.concurrent.CompletableFuture;

import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;

import com.codefilms.notification.AbstractNotificationService;
import com.codefilms.notification.DataPayload;
import com.codefilms.notification.impl.EmailNotificationService.EmailAuthenticator;
import com.codefilms.utils.EmailUtil;
import com.codefilms.utils.LogUtil;
import com.codefilms.utils.Settings;


public class EmailNotificationService extends AbstractNotificationService {


	class EmailAuthenticator extends Authenticator {

		String senderEmailId;
	  	String senderEmailPwd;

		@Override
		protected PasswordAuthentication getPasswordAuthentication() {
			return new PasswordAuthentication(senderEmailId, senderEmailPwd);

		}

	}
	
	
	@Override
	public EmailNotificationService send(DataPayload data) {
		
		
		CompletableFuture.runAsync(() -> {
			boolean isSent = false;

			  Thread emailSendNsThread = Thread.currentThread();
			  emailSendNsThread.setName(EmailNotificationService.class.getName());
			  
            // The code inside this lambda runs on a different thread
            System.out.println("Task running asynchronously in thread: " + emailSendNsThread.getName());
            // Simulate a time-consuming task
    		
    		try {
    			
    			final String fromEmail = Settings.getProperty("sender_email_id"); //requires valid gmail id
    			final String password = Settings.getProperty("sender_email_pwd");; // correct password for gmail id
    			
    			System.out.println("SSLEmail Start");
    			Properties props = new Properties();
    			props.put("mail.smtp.host", Settings.getProperty("mail.smtp.host")); //SMTP Host
    			props.put("mail.smtp.socketFactory.port", Settings.getProperty("mail.smtp.socketFactory.port")); //SSL Port
    			props.put("mail.smtp.socketFactory.class",
    					 Settings.getProperty("mail.smtp.socketFactory.class")); //SSL Factory Class
    			props.put("mail.smtp.auth",  Settings.getProperty("mail.smtp.auth")); //Enabling SMTP Authentication
    			props.put("mail.smtp.port",  Settings.getProperty("mail.smtp.port")); //SMTP Port
    			
    			EmailAuthenticator auth = new EmailAuthenticator();
    			auth.senderEmailId = fromEmail;
    			auth.senderEmailPwd = password;
    			
    			Session session = Session.getDefaultInstance(props, auth);
    			System.out.println("Session created");
    		    EmailUtil.sendEmail(session, data.getToEmail(),Settings.getProperty("mail.subject"), data.getEmail_body());
                isSent  = true;
    	    	LogUtil.logger.info("transaction succcessfully posted on email channel");

    			
    		} catch(Exception e) {
    			
    			LogUtil.logger.error("EmailNotificationServiceException", e);
    		}
    		

            System.out.println("Async task completed.");
        });
		

		
 return this;
	}
	
	

	public static void main(String[] args) {
		
		DataPayload data = new DataPayload();
		data.setEmail_body("source-code, email, datapayload construct");
		data.setToEmail("lunarhive@gmail.com");
		
		System.out.println(new EmailNotificationService().send(data));

	}

}

