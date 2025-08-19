package com.demo;

public class ConsoleLogin implements Logger {

	@Override
	public void log(String message) {
		
		System.out.println("Console Login class msg :: "+ message);

	}

}
