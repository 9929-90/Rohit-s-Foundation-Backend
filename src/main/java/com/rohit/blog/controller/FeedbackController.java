package com.rohit.blog.controller;


import com.rohit.blog.dto.FeedbackRequest;
import com.rohit.blog.dto.FeedbackResponse;
import com.rohit.blog.service.FeedbackService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {
    @Autowired
    private FeedbackService feedbackService;
    @PostMapping
    public ResponseEntity<?> submitFeedback(@Valid @RequestBody FeedbackRequest
                                                    request) {
        try {
            FeedbackResponse response = feedbackService.submitFeedback(request);
            Map<String, String> successResponse = new HashMap<>();
            successResponse.put("message", "Feedback submitted successfully! We'll get back to you soon.");
            return ResponseEntity.ok(successResponse);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}