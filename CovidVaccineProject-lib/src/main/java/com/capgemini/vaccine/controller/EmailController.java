package com.capgemini.vaccine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.capgemini.vaccine.entity.EmailDetails;
import com.capgemini.vaccine.service.EmailService;
@RestController
public class EmailController {
	@Autowired
	private EmailService emailService;


	@PostMapping("/sendMail")

	public String

	sendMail()

	{

	System.out.println("sending mail ....");

	EmailDetails details = new EmailDetails();

	details.setMsgBody("YOUR VACCINATION IS DONE ......");

	details.setRecipient("sharmilatentu007@gmail.com");

	details.setSubject("Test mail ..");

	String status

	= emailService.sendSimpleMail(details);

	

	return status;

	}

	@PostMapping("/sendMailWithAttachment")

	public String sendMailWithAttachment( )

	{

	EmailDetails details = new EmailDetails();

	details.setMsgBody("hello ......");

	details.setRecipient("pushyamimartha00@gmail.com");

	details.setSubject("Test mail ..");

	details.setAttachment("");

	String status= emailService.sendMailWithAttachment(details);

	return status;

	}

}
