package com.demo;

public class EmailSender implements MessageSender {

	@Override
	public void sendMessage(String message) {
		
		System.out.println("EmailSender class msg :: "+ message);

	}

}
