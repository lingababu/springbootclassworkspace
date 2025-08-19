package com.InterfaceInjection.Main;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.InterfaceInjection.ServiceA;

public class Main {

	public static void main(String[] args) {
		
		ClassPathXmlApplicationContext context = 
				new ClassPathXmlApplicationContext("config.xml");
		
		ServiceA sa = context.getBean(ServiceA.class);
		
		//   sa.setApplicationContext(context);
		
		context.close();
	}
}
