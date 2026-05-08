package com.rohit.blog.dto;

import com.rohit.blog.entity.BlogPost;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BlogPostResponse {
    private Long id;
    private String heading;
    private String content;
    private String media;        // <-- renamed
    private String mediaType;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long likesCount;
    private Long dislikesCount;

    public static BlogPostResponse from(BlogPost blogPost, Long likesCount, Long dislikesCount) {
        BlogPostResponse response = new BlogPostResponse();
        response.setId(blogPost.getId());
        response.setHeading(blogPost.getHeading());
        response.setContent(blogPost.getContent());
        response.setMedia(blogPost.getMedia());   // <-- use entity field directly
        response.setMediaType(blogPost.getMediaType());
        response.setCreatedAt(blogPost.getCreatedAt());
        response.setUpdatedAt(blogPost.getUpdatedAt());
        response.setLikesCount(likesCount != null ? likesCount : 0L);
        response.setDislikesCount(dislikesCount != null ? dislikesCount : 0L);
        return response;
    }
}
