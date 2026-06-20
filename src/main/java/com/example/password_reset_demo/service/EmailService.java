package com.example.password_reset_demo.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {

    public void sendPasswordResetEmail(String email, String resetToken) {
        System.out.println("=== EMAIL TERKIRIM ===");
        System.out.println("Kepada : " + email);
        System.out.println("Token  : " + resetToken);
        System.out.println("======================");
    }
}