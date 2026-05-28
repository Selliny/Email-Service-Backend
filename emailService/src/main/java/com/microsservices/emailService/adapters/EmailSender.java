package com.microsservices.emailService.adapters;

public interface EmailSender {
    void sendEmail(String toEmail, String subject, String body);
}
