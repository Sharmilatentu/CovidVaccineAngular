package com.capgemini.vaccine.service;

import com.capgemini.vaccine.entity.EmailDetails;

public interface EmailService {
	String sendSimpleMail(EmailDetails details);
	String sendMailWithAttachment(EmailDetails details);

}
