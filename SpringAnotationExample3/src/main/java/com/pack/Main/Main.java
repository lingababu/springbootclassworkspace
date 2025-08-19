package com.pack.Main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.pack.Employee;
import com.pack.config.Config;

public class Main {

	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext context =
				new AnnotationConfigApplicationContext(Config.class);
		
		Employee e =context.getBean(Employee.class);
		

	}

}
