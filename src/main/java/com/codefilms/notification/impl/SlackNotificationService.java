package com.codefilms.notification.impl;

import java.util.concurrent.CompletableFuture;

import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

import com.codefilms.notification.AbstractNotificationService;
import com.codefilms.notification.DataPayload;
import com.codefilms.utils.LogUtil;
import com.codefilms.utils.Settings;

public class SlackNotificationService extends AbstractNotificationService {

	@Override
	public  AbstractNotificationService send(DataPayload data) {
	 
		  CompletableFuture.runAsync(() -> {
			  boolean isSent = false;
			  RestClient restClient = null;
			  String responseBody = null;
			  
			  Thread slackSendNsThread = Thread.currentThread();
			  slackSendNsThread.setName(SlackNotificationService.class.getName());
			  
	            // The code inside this lambda runs on a different thread
	            System.out.println("Task running asynchronously in thread: " + slackSendNsThread.getName());
	            // Simulate a time-consuming task
	    		try {
	    			
	 			   restClient = RestClient.builder()
	 			            .baseUrl(Settings.getProperty("slack.my_mtn_momo.webhook"))
	 			            .build();
	 			   

	 			   
	 			        // Assume 'someRequestBodyObject' is a Java object (e.g., a POJO) 
	 			        // that Spring will automatically serialize to JSON
	 			         responseBody = restClient.post()
	 			            .contentType(MediaType.APPLICATION_JSON) // Set content type for the request body
	 			            .body(data)
	 			            .retrieve()
	 			            .body(String.class); // Convert the response body to a custom class

	 			      	
	 			     if(responseBody.equalsIgnoreCase("ok")) {
	 			    	isSent = true;
	 			    	
	 			    	LogUtil.logger.info("transaction succcessfully posted on slack channel");

	 			     }    
	 			         
	 			         
	 			
	 		}catch(Exception e) {
	 			
	 			LogUtil.logger.error("sendSlackNotificationException", e);
	 			
	 			
	 		}
	            System.out.println("Async task completed.");
	        });
	
		
		return this;


	}
	
	










	public static void main(String[] args) {
		
		DataPayload data = new DataPayload();
		data.setText("source-code, datapayload construct");
		
		System.out.println(new SlackNotificationService().send(data));

	}


}
