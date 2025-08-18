package com.example.fooddelivery.service;

import org.springframework.stereotype.Service;

@Service
public class SMSService {

    public void sendSMS(String phoneNumberOrEmail, String message) {
        // Dummy implementation – integrate with Twilio or other service for real SMS
        System.out.println("SMS sent to " + phoneNumberOrEmail + ": " + message);
    }
}
