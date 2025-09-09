package com.rohit.blog.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class BlogPostRequest {
    @NotBlank(message = "Heading is required")
    private String heading;
    @NotBlank(message = "Content is required")
    private String content;
    private String mediaUrl;
    private String mediaType;
}