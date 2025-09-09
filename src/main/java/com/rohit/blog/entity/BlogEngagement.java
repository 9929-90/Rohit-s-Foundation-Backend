package com.rohit.blog.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name = "blog_engagement")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlogEngagement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "blog_post_id", nullable = false, unique = true)
    private Long blogPostId;
    @Column(name = "likes_count", nullable = false)
    private Long likesCount = 0L;
    @Column(name = "dislikes_count", nullable = false)
    private Long dislikesCount = 0L;
    public BlogEngagement(Long blogPostId) {
        this.blogPostId = blogPostId;
        this.likesCount = 0L;
        this.dislikesCount = 0L;
    }
}