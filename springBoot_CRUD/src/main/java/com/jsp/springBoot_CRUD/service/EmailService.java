package com.jsp.springBoot_CRUD.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	
	@Autowired
	JavaMailSender sender;
	
	public String sendEmail(String setTo, String sub, String body) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom("sharatkumarhulli201@gmail.com");
		message.setTo(setTo);
		message.setSubject(sub);
		message.setText(body);
		sender.send(message);
		return "mail send successfully";
	}
}
