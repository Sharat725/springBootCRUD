package com.jsp.springBoot_CRUD.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.jsp.springBoot_CRUD.util.OtpGenerator;

@Service
public class EmailService {
	
	@Autowired
	JavaMailSender sender;
	
	@Autowired
	OtpGenerator generate;
	
	//email sending
	public String sendEmail(String setTo, String sub, String body) {
		SimpleMailMessage message = new SimpleMailMessage();
		String otp=generate.generateOtp();
		message.setFrom("sharatkumarhulli201@gmail.com");
		message.setTo(setTo);
		message.setSubject(sub);
		message.setText(body+" "+otp);
		sender.send(message);
		return "mail send successfully";
	}
	
	//otp sending
	public String sendOtp(String setTo, String otp) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom("sharatkumarhulli201@gmail.com");
		message.setTo(setTo);
		message.setSubject("Otp sent Successfully");
		message.setText("Otp is"+" "+otp);
		sender.send(message);
		return "otp send successfully";
	}
}
