package com.pack.bean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

@Repository
public class Database {
	
	public Database() {
		System.out.println("database construct");
	}
	
	@Value("${database.url}")
	private String databaseURL;
	
	@Value("${database.port}")
	private int port;
	
	@Value("${database.username}")
	private String username;
	
	@Value("${database.password}")
	private String password;
	
	public void seeDatabaseDetails() {
		
		System.out.println("Database url: "+ databaseURL);
		System.out.println("Port: "+ port);
		System.out.println("Username: "+ username);
		System.out.println("Password: "+password);
		
	}

}
