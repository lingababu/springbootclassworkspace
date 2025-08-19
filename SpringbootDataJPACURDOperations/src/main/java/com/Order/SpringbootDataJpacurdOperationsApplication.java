package com.Order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class SpringbootDataJpacurdOperationsApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootDataJpacurdOperationsApplication.class, args);
	}

}
