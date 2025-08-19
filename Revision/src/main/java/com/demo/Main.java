package com.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	
	public static void main(String[] args) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
		
		Object obj = context.getBean("emailSender");
		
		EmailSender eSender = (EmailSender) obj;
		
		eSender.sendMessage("Hi");
		
	}

}
