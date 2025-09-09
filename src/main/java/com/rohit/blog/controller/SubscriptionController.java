package com.rohit.blog.controller;


import com.rohit.blog.dto.SubscribeRequest;
import com.rohit.blog.service.SubscriptionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
@RestController
@RequestMapping("/api/subscribe")
public class SubscriptionController {
    @Autowired
    private SubscriptionService subscriptionService;
    @PostMapping
    public ResponseEntity<Map<String, String>> subscribe(@Valid @RequestBody
                                                         SubscribeRequest request) {
        try {
            String message = subscriptionService.subscribe(request);
            Map<String, String> response = new HashMap<>();
            response.put("message", message);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    @GetMapping("/verify")
    public ResponseEntity<Map<String, String>> verifySubscription(@RequestParam
                                                                  String token) {
        try {
            String message = subscriptionService.verifySubscription(token);
            Map<String, String> response = new HashMap<>();
            response.put("message", message);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    @PostMapping("/unsubscribe")
    public ResponseEntity<Map<String, String>> unsubscribe(@RequestParam String
                                                                   email) {
        try {
            String message = subscriptionService.unsubscribe(email);
            Map<String, String> response = new HashMap<>();
            response.put("message", message);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}
