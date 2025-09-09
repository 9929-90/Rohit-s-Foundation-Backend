package com.rohit.blog.controller;


import com.rohit.blog.dto.BlogPostResponse;
import com.rohit.blog.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/blogs")
public class BlogController {
    @Autowired
    private BlogService blogService;
    @GetMapping
    public ResponseEntity<Page<BlogPostResponse>> getAllBlogs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<BlogPostResponse> blogs = blogService.getAllBlogPosts(pageable);
        return ResponseEntity.ok(blogs);
    }
    @GetMapping("/{id}")
    public ResponseEntity<BlogPostResponse> getBlogById(@PathVariable Long id) {
        try {
            BlogPostResponse blog = blogService.getBlogPostById(id);
            return ResponseEntity.ok(blog);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    @PostMapping("/{id}/like")
    public ResponseEntity<Void> likeBlog(@PathVariable Long id) {
        try {
            blogService.likeBlogPost(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    @PostMapping("/{id}/dislike")
    public ResponseEntity<Void> dislikeBlog(@PathVariable Long id) {
        try {
            blogService.dislikeBlogPost(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
