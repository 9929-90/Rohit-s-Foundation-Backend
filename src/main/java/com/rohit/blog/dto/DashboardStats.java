package com.rohit.blog.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardStats {
    private Long totalBlogs;
    private Long totalSubscribers;
    private Long totalFeedback;
    private Long unreadFeedback;
    private Long totalLikes;
    private Long totalDislikes;
}