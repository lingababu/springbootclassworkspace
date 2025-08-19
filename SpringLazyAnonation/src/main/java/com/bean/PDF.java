package com.bean;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Lazy
@Service
public class PDF {
	
	public PDF() {
		
		System.out.println("PDF :: Constructor");
	}

}
