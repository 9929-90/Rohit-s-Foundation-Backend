package com.rohit.blog.service;


import com.rohit.blog.dto.DashboardStats;
import com.rohit.blog.repository.BlogEngagementRepository;
import com.rohit.blog.repository.BlogPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class DashboardService {
    @Autowired
    private BlogPostRepository blogPostRepository;
    @Autowired
    private SubscriptionService subscriptionService;
    @Autowired
    private FeedbackService feedbackService;
    @Autowired
    private BlogEngagementRepository blogEngagementRepository;
    public DashboardStats getDashboardStats() {
        Long totalBlogs = blogPostRepository.count();
        Long totalSubscribers = subscriptionService.getTotalActiveSubscribers();
        Long totalFeedback = feedbackService.getTotalFeedbackCount();
        Long unreadFeedback = feedbackService.getUnreadFeedbackCount();
        // Calculate total likes and dislikes
        Long totalLikes = blogEngagementRepository.findAll().stream()
                .mapToLong(engagement -> engagement.getLikesCount() != null ?
                        engagement.getLikesCount() : 0)
                .sum();
        Long totalDislikes = blogEngagementRepository.findAll().stream()
                .mapToLong(engagement -> engagement.getDislikesCount() != null ?
                        engagement.getDislikesCount() : 0)
                .sum();
        return new DashboardStats(totalBlogs, totalSubscribers, totalFeedback,
                unreadFeedback, totalLikes, totalDislikes);
    }
}