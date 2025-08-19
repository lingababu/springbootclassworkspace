package com.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.bean.helloworld.SpringhelloWorld;

@SpringBootApplication
public class SpringbootHelloworldApplication {
	
	static SpringhelloWorld sHelloWorld;
	
	@Autowired
	public SpringbootHelloworldApplication(SpringhelloWorld springhelloWorld) {
		this.sHelloWorld=springhelloWorld;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringbootHelloworldApplication.class, args);
		
		System.out.println(sHelloWorld.getMessage());
	}

}
