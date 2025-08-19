package com.pack.bean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class Email {
	
	@Value("${from.email}")
	private String fromEmail;
	
	@Value("${to.email}")
	private String to;
	
	@Value("${smtp.port}")
	private int smtpPort;
	//private String smtpHost;
	
	public Email() {
		System.out.println("Email :: Constructor");
	}
	
	public String sendEmail() {
		
		return "Email sended from "+ fromEmail +" to "+ to+" with smtp port "+ smtpPort;
	}

}
