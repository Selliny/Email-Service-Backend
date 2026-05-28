package com.microsservices.emailService.core;

public record EmailRequest(String toEmail, String subject, String body) {
}
