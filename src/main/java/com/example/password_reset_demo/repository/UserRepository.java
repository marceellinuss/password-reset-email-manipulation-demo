package com.example.password_reset_demo.repository;

import com.example.password_reset_demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByPrimaryEmail(String primaryEmail);
    User findByResetPasswordToken(String resetPasswordToken);
}