package com.example.password_reset_demo.service;

import com.example.password_reset_demo.model.User;
import com.example.password_reset_demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PasswordResetService {

    @Autowired
    private UserRepository userRepository;

    public String generateToken(User user) {
        String token = UUID.randomUUID().toString();
        user.setResetPasswordToken(token);
        user.setResetPasswordSentAt(LocalDateTime.now());
        userRepository.save(user);
        return token;
    }

    public boolean resetPassword(String token, String newPassword) {
        User user = userRepository.findByResetPasswordToken(token);

        if (user == null) {
            return false;
        }

        if (user.getResetPasswordSentAt().plusHours(2).isBefore(LocalDateTime.now())) {
            return false;
        }

        user.setPassword(newPassword);
        user.setResetPasswordToken(null);
        user.setResetPasswordSentAt(null);
        userRepository.save(user);

        return true;
    }
}