package com.example.demo.config;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Create a default user for testing
        if (!userRepository.existsByUsername("testuser")) {
            User user = new User("testuser", "test@example.com", "password123");
            userRepository.save(user);
            System.out.println("Default user created: testuser");
        }
    }
}
