package com.rohit.blog.config;

import com.rohit.blog.service.AuthService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DatabaseSeeder {
    @Autowired
    private AuthService authService;

    @PostConstruct
    public void init() {
        try {
            authService.createAdmin("admin", "admin123");
            System.out.println("Test admin created successfully");
        } catch (Exception e) {
            System.out.println("Failed to create test admin: " + e.getMessage());
        }
    }
}