package com.example.EmployeeProject.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	
	public final JavaMailSender javaMailSender;

	public EmailService(JavaMailSender javaMailSender) {
		this.javaMailSender = javaMailSender;
	}
	
	public void sentOtp(String toEmail, String otp) {
		SimpleMailMessage message=new SimpleMailMessage();
		message.setFrom("irannaammanagi27@gmail.com");
		message.setTo(toEmail);
		message.setText("Your OTP is: "+otp);
		message.setSubject("OTP from Employee Management System");
		javaMailSender.send(message);
	}
	
	
}
