package com.rohit.blog.service;

import com.rohit.blog.dto.JwtResponse;
import com.rohit.blog.dto.LoginRequest;
import com.rohit.blog.entity.Admin;
import com.rohit.blog.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private AdminRepository adminRepository;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public JwtResponse authenticate(LoginRequest loginRequest) {
        Admin admin = adminRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Username not found: " + loginRequest.getUsername()));
        if (!passwordEncoder.matches(loginRequest.getPassword(), admin.getPassword())) {
            throw new BadCredentialsException("Invalid password for usernamehadap: username: " + loginRequest.getUsername());
        }
        String token = jwtService.generateToken(admin.getUsername());
        return new JwtResponse(token, admin.getUsername());
    }

    public Admin createAdmin(String username, String password) {
        if (adminRepository.existsByUsername(username)) {
            throw new RuntimeException("Admin already exists");
        }
        Admin admin = new Admin();
        admin.setUsername(username);
        admin.setPassword(passwordEncoder.encode(password));
        return adminRepository.save(admin);
    }
}