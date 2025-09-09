package com.rohit.blog.controller;

import com.rohit.blog.dto.JwtResponse;
import com.rohit.blog.dto.LoginRequest;
import com.rohit.blog.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            JwtResponse response = authService.authenticate(loginRequest);
            return ResponseEntity.ok(response);
        } catch (UsernameNotFoundException e) {
            return ResponseEntity.badRequest().body("Username not found: " + loginRequest.getUsername());
        } catch (BadCredentialsException e) {
            return ResponseEntity.badRequest().body("Invalid password");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Authentication failed: " + e.getMessage());
        }
    }
}