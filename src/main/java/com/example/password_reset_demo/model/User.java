package com.example.password_reset_demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String primaryEmail;
    private String password;
    private String resetPasswordToken;
    private LocalDateTime resetPasswordSentAt;

    public User() {
    }

    public User(String primaryEmail, String password) {
        this.primaryEmail = primaryEmail;
        this.password = password;
    }

    public Long getId() {
        return id;
    }

    public String getPrimaryEmail() {
        return primaryEmail;
    }

    public void setPrimaryEmail(String primaryEmail) {
        this.primaryEmail = primaryEmail;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getResetPasswordToken() {
        return resetPasswordToken;
    }

    public void setResetPasswordToken(String resetPasswordToken) {
        this.resetPasswordToken = resetPasswordToken;
    }

    public LocalDateTime getResetPasswordSentAt() {
        return resetPasswordSentAt;
    }

    public void setResetPasswordSentAt(LocalDateTime resetPasswordSentAt) {
        this.resetPasswordSentAt = resetPasswordSentAt;
    }
}