package com.rohit.blog.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
@Entity
@Table(name = "feedback")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    @NotBlank(message = "Name is required")
    private String name;
    @Column(nullable = false)
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;
    @Column(nullable = false)
    @NotBlank(message = "Subject is required")
    private String subject;
    @Column(columnDefinition = "TEXT", nullable = false)
    @NotBlank(message = "Message is required")
    private String message;
    @Enumerated(EnumType.STRING)
    @Column(name = "feedback_type")
    private FeedbackType feedbackType = FeedbackType.GENERAL;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "is_read")
    private Boolean isRead = false;
    @Column(name = "admin_response")
    private String adminResponse;
    @Column(name = "responded_at")
    private LocalDateTime respondedAt;
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    public enum FeedbackType {
        GENERAL, SUGGESTION, COMPLAINT, COMPLIMENT, BUG_REPORT
    }
}
