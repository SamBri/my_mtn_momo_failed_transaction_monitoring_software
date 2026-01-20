package com.codefilms.notification;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DataPayload {
	

	private String toEmail; // required by email service
	private String text; // required by slack service
	
	private String email_body; // required by email service

	public String getToEmail() {
		return toEmail;
	}
	public void setToEmail(String toEmail) {
		this.toEmail = toEmail;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public String getEmail_body() {
		return email_body;
	}
	public void setEmail_body(String email_body) {
		this.email_body = email_body;
	}
	
	
	@Override
	public String toString() {
		return "DataPayload [toEmail=" + toEmail + ", text=" + text + ", email_body=" + email_body + "]";
	}

	

}
