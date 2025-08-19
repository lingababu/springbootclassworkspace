package com.pack.Main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.pack.bean.Database;
import com.pack.bean.Email;
import com.pack.configuration.Config;

public class Main {

	public static void main(String[] args) {

		AnnotationConfigApplicationContext context =
				new AnnotationConfigApplicationContext(Config.class);

		Email e =	context.getBean(Email.class);
		
		System.out.println(e.sendEmail());
		
		System.out.println("======================");
		
		Database d = context.getBean(Database.class);
		
		d.seeDatabaseDetails();
	}

}
