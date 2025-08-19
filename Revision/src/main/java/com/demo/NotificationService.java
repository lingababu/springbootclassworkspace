package com.demo;

public class NotificationService {

	private EmailSender emailSender;

	private ConsoleLogin consoleLogin;

	public void displayMessage(String message) {

		emailSender.sendMessage(message);
	}

	public NotificationService(EmailSender eSender) {
		this.emailSender = eSender;
	}

	public void setConsoleLogin(ConsoleLogin cLogin) {

		this.consoleLogin = cLogin;
	}
}
