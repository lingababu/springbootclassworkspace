package com.bean.Main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.bean.Config;
import com.bean.PDF;

public class Main {

	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext context = 
				new AnnotationConfigApplicationContext(Config.class);
		
		PDF pdf = context.getBean(PDF.class);

	}

}
