package com.microsservices.emailService.service;

import com.microsservices.emailService.adapters.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.microsservices.emailService.core.cases.*;

@Service
public class EmailSenderService implements EmailSenderUseCase {
    private final EmailSender emailSender;

    @Autowired
    public EmailSenderService(EmailSender emailSender) {
        this.emailSender = emailSender;
    }

    @Override
    public void sendEmail(String toEmail, String subject, String body) {
        emailSender.sendEmail(toEmail, subject, body);
    }
}
