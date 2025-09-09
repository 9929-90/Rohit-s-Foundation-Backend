package com.rohit.blog.service;

import com.rohit.blog.dto.AdminResponseRequest;
import com.rohit.blog.dto.FeedbackRequest;
import com.rohit.blog.dto.FeedbackResponse;
import com.rohit.blog.entity.Feedback;
import com.rohit.blog.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
@Service
public class FeedbackService {
    @Autowired
    private FeedbackRepository feedbackRepository;
    @Autowired
    private EmailService emailService;
    public FeedbackResponse submitFeedback(FeedbackRequest request) {
        Feedback feedback = new Feedback();
        feedback.setName(request.getName());
        feedback.setEmail(request.getEmail());
        feedback.setSubject(request.getSubject());
        feedback.setMessage(request.getMessage());
        feedback.setFeedbackType(request.getFeedbackType());
        Feedback savedFeedback = feedbackRepository.save(feedback);
        emailService.sendFeedbackConfirmation(feedback.getEmail(),
                feedback.getName());
        return FeedbackResponse.from(savedFeedback);
    }
    public Page<FeedbackResponse> getAllFeedback(Pageable pageable) {
        return feedbackRepository.findAllByOrderByCreatedAtDesc(pageable)
                .map(FeedbackResponse::from);
    }
    public Page<FeedbackResponse> getUnreadFeedback(Pageable pageable) {
        return feedbackRepository.findByIsReadOrderByCreatedAtDesc(false,
                        pageable)
                .map(FeedbackResponse::from);
    }
    public FeedbackResponse markAsRead(Long id) {
        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found"));
        feedback.setIsRead(true);
        Feedback updatedFeedback = feedbackRepository.save(feedback);
        return FeedbackResponse.from(updatedFeedback);
    }
    public FeedbackResponse respondToFeedback(Long id, AdminResponseRequest
            request) {
        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found"));
        feedback.setAdminResponse(request.getResponse());
        feedback.setRespondedAt(LocalDateTime.now());
        feedback.setIsRead(true);
        Feedback updatedFeedback = feedbackRepository.save(feedback);
        emailService.sendFeedbackResponse(feedback.getEmail(),
                feedback.getName(), request.getResponse());
        return FeedbackResponse.from(updatedFeedback);
    }
    public void deleteFeedback(Long id) {
        if (!feedbackRepository.existsById(id)) {
            throw new RuntimeException("Feedback not found");
        }
        feedbackRepository.deleteById(id);
    }
    public Long getTotalFeedbackCount() {
        return feedbackRepository.countTotalFeedback();
    }
    public Long getUnreadFeedbackCount() {
        return feedbackRepository.countUnreadFeedback();
    }
}
