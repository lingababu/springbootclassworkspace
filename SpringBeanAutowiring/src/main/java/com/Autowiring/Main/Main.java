package com.Autowiring.Main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.Autowiring.ReportManager;

public class Main {
	
	public static void main(String[] args) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
		
		ReportManager rm =context.getBean(ReportManager.class);
		
		rm.printReport();
		
	}

}
