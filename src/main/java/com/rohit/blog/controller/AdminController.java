package com.rohit.blog.controller;

import com.rohit.blog.dto.*;
import com.rohit.blog.service.BlogService;
import com.rohit.blog.service.DashboardService;
import com.rohit.blog.service.FeedbackService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private BlogService blogService;

    @Autowired
    private FeedbackService feedbackService;
    @Autowired
    private DashboardService dashboardService;

    @PostMapping(value = "/blogs", consumes = {"multipart/form-data"})
    public ResponseEntity<?> createBlogPost(
            @RequestPart("blogPost") @Valid BlogPostRequest request,
            @RequestPart(value = "file", required = false) MultipartFile file,
            HttpServletRequest httpRequest) {

        try {
            BlogPostResponse response = blogService.createBlogPost(request, file, httpRequest);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping(value = "/blogs/{id}", consumes = {"multipart/form-data"})
    public ResponseEntity<?> updateBlogPost(
            @PathVariable Long id,
            @RequestPart("blogPost") @Valid BlogPostRequest request,
            @RequestPart(value = "file", required = false) MultipartFile file,
            HttpServletRequest httpRequest) {

        try {
            BlogPostResponse response = blogService.updateBlogPost(id, request, file, httpRequest);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", e.getMessage()));
        }
    }



    @DeleteMapping("/blogs/{id}")
    public ResponseEntity<Void> deleteBlogPost(@PathVariable Long id) {
        try {
            blogService.deleteBlogPost(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/blogs")
    public ResponseEntity<Page<BlogPostResponse>> getAllBlogPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<BlogPostResponse> blogs = blogService.getAllBlogPosts(pageable);
            return ResponseEntity.ok(blogs);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Dashboard endpoint
    @GetMapping("/dashboard/stats")
    public ResponseEntity<DashboardStats> getDashboardStats() {
        DashboardStats stats = dashboardService.getDashboardStats();
        return ResponseEntity.ok(stats);
    }
    // Feedback management endpoints
    @GetMapping("/feedback")
    public ResponseEntity<Page<FeedbackResponse>> getAllFeedback(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<FeedbackResponse> feedback = feedbackService.getAllFeedback(pageable);
        return ResponseEntity.ok(feedback);
    }
    @GetMapping("/feedback/unread")
    public ResponseEntity<Page<FeedbackResponse>> getUnreadFeedback(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<FeedbackResponse> feedback =
                feedbackService.getUnreadFeedback(pageable);
        return ResponseEntity.ok(feedback);
    }
    @PutMapping("/feedback/{id}/read")
    public ResponseEntity<FeedbackResponse> markFeedbackAsRead(@PathVariable Long
                                                                       id) {
        try {
            FeedbackResponse response = feedbackService.markAsRead(id);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    @PostMapping("/feedback/{id}/respond")
    public ResponseEntity<FeedbackResponse> respondToFeedback(@PathVariable Long id,
                                                              @Valid @RequestBody AdminResponseRequest request) {
        try {
            FeedbackResponse response = feedbackService.respondToFeedback(id, request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    @DeleteMapping("/feedback/{id}")
    public ResponseEntity<Void> deleteFeedback(@PathVariable Long id) {
        try {
            feedbackService.deleteFeedback(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
