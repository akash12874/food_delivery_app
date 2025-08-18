package com.example.fooddelivery.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    @Autowired
    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // ✅ General-purpose email method (used by AdminService)
    public void sendEmail(String to, String subject, String text) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("gangapraveenreddy4049@gmail.com"); // ✅ Your configured sender
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);
            mailSender.send(message);
            System.out.println("✅ Email sent to: " + to);
        } catch (Exception e) {
            System.err.println("❌ Failed to send email to " + to + ": " + e.getMessage());
        }
    }

    // ✅ Specific rejection email (used in controller or service)
    public void sendRejectionEmail(String email) {
        String subject = "Account Rejected - Food Delivery App";
        String body = "We're sorry, but your registration request has been rejected by the admin. "
                    + "Please contact support for more information.";
        sendEmail(email, subject, body);
    }
}
