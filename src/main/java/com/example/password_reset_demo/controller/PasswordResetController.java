package com.example.password_reset_demo.controller;

import com.example.password_reset_demo.dto.PasswordResetRequest;
import com.example.password_reset_demo.model.User;
import com.example.password_reset_demo.repository.UserRepository;
import com.example.password_reset_demo.service.EmailService;
import com.example.password_reset_demo.service.PasswordResetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/users")
public class PasswordResetController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordResetService passwordResetService;

    @Autowired
    private EmailService emailService;

    @PostMapping("/password")
    public ResponseEntity<String> requestPasswordReset(@RequestBody PasswordResetRequest request) {
        Object emailParam = request.getEmail();

        List<String> emailTargets = resolveEmailTargets(emailParam);

        for (String email : emailTargets) {
            User user = userRepository.findByPrimaryEmail(emailTargets.get(0));
            if (user != null) {
                String resetToken = passwordResetService.generateToken(user);
                emailService.sendPasswordResetEmail(email, resetToken);
            }
        }

        return ResponseEntity.ok("Instruksi reset kata sandi telah dikirim.");
    }

    @SuppressWarnings("unchecked")
    private List<String> resolveEmailTargets(Object emailParam) {
        if (emailParam instanceof List) {
            return (List<String>) emailParam;
        }
        return Collections.singletonList((String) emailParam);
    }
}