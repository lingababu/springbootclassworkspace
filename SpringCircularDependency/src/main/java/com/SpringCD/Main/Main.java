package com.SpringCD.Main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.SpringCD.ServiceA;

public class Main {
	
	public static void main(String[] args) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
		
		Object object = context.getBean("sA");
		
		ServiceA serviceA = (ServiceA) object;
		
		serviceA.m1();
		System.out.println("=========================");
		serviceA.m2();
		
	}

}
