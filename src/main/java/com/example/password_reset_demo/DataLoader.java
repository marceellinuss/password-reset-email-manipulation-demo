package com.example.password_reset_demo;

import com.example.password_reset_demo.model.User;
import com.example.password_reset_demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository) {
        return args -> {
            userRepository.save(new User("victim@example.com", "password123"));
            userRepository.save(new User("admin@example.com", "admin123"));
        };
    }
}