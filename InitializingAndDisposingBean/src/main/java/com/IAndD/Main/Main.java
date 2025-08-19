package com.IAndD.Main;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.IAndD.ServiceA;

public class Main {

	public static void main(String[] args) throws Exception {
		
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
		
		ServiceA sa = context.getBean(ServiceA.class);
		
		//sa.programmerCreationMethod();
		
		context.close();

	}

}
