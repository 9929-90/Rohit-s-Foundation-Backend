package com.rohit.blog.dto;

import com.rohit.blog.entity.Feedback;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class FeedbackResponse {
    private Long id;
    private String name;
    private String email;
    private String subject;
    private String message;
    private Feedback.FeedbackType feedbackType;
    private LocalDateTime createdAt;
    private Boolean isRead;
    private String adminResponse;
    private LocalDateTime respondedAt;
    public static FeedbackResponse from(Feedback feedback) {
        FeedbackResponse response = new FeedbackResponse();
        response.setId(feedback.getId());
        response.setName(feedback.getName());
        response.setEmail(feedback.getEmail());
        response.setSubject(feedback.getSubject());
        response.setMessage(feedback.getMessage());
        response.setFeedbackType(feedback.getFeedbackType());
        response.setCreatedAt(feedback.getCreatedAt());
        response.setIsRead(feedback.getIsRead());
        response.setAdminResponse(feedback.getAdminResponse());
        response.setRespondedAt(feedback.getRespondedAt());
        return response;
    }
}
