package com.rohit.blog.service;

import com.rohit.blog.dto.BlogPostRequest;
import com.rohit.blog.dto.BlogPostResponse;
import com.rohit.blog.entity.BlogEngagement;
import com.rohit.blog.entity.BlogPost;
import com.rohit.blog.repository.BlogEngagementRepository;
import com.rohit.blog.repository.BlogPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class BlogService {
    @Autowired
    private BlogPostRepository blogPostRepository;
    @Autowired
    private BlogEngagementRepository blogEngagementRepository;
    public BlogPostResponse createBlogPost(BlogPostRequest request) {
        BlogPost blogPost = new BlogPost();
        blogPost.setHeading(request.getHeading());
        blogPost.setContent(request.getContent());
        blogPost.setMedia(request.getMediaUrl());
        blogPost.setMediaType(request.getMediaType());
        BlogPost savedBlogPost = blogPostRepository.save(blogPost);
        // Create engagement record
        BlogEngagement engagement = new BlogEngagement(savedBlogPost.getId());
        blogEngagementRepository.save(engagement);
        return BlogPostResponse.from(savedBlogPost, 0L, 0L);
    }
    public BlogPostResponse updateBlogPost(Long id, BlogPostRequest request, MultipartFile file) throws IOException {
        BlogPost blogPost = blogPostRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Blog post not found"));

        blogPost.setHeading(request.getHeading());
        blogPost.setContent(request.getContent());
        blogPost.setMediaType(request.getMediaType());

        // Handle file upload
        if (file != null && !file.isEmpty()) {
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path filePath = Paths.get("uploads/" + fileName); // save in /uploads folder
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            blogPost.setMedia("/uploads/" + fileName); // store relative URL
        }

        BlogPost updatedBlogPost = blogPostRepository.save(blogPost);

        BlogEngagement engagement = blogEngagementRepository.findByBlogPostId(id)
                .orElse(new BlogEngagement(id));

        return BlogPostResponse.from(
                updatedBlogPost,
                engagement.getLikesCount(),
                engagement.getDislikesCount()
        );
    }

    @Transactional
    public void deleteBlogPost(Long id) {
        if (!blogPostRepository.existsById(id)) {
            throw new RuntimeException("Blog post not found");
        }
        blogEngagementRepository.deleteByBlogPostId(id);
        blogPostRepository.deleteById(id);
    }
    public Page<BlogPostResponse> getAllBlogPosts(Pageable pageable) {
        return blogPostRepository.findAllOrderByCreatedAtDesc(pageable)
                .map(blogPost -> {
                    BlogEngagement engagement =
                            blogEngagementRepository.findByBlogPostId(blogPost.getId())
                                    .orElse(new BlogEngagement(blogPost.getId()));
                    return BlogPostResponse.from(blogPost,
                            engagement.getLikesCount(), engagement.getDislikesCount());
                });
    }
    public BlogPostResponse getBlogPostById(Long id) {
        BlogPost blogPost = blogPostRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Blog post not found"));
        BlogEngagement engagement =
                blogEngagementRepository.findByBlogPostId(id)
                        .orElse(new BlogEngagement(id));
        return BlogPostResponse.from(blogPost, engagement.getLikesCount(),
                engagement.getDislikesCount());
    }
    @Transactional
    public void likeBlogPost(Long id) {
        if (!blogPostRepository.existsById(id)) {
            throw new RuntimeException("Blog post not found");
        }
        BlogEngagement engagement =
                blogEngagementRepository.findByBlogPostId(id)
                        .orElse(new BlogEngagement(id));
        if (engagement.getId() == null) {
            blogEngagementRepository.save(engagement);
        }
        blogEngagementRepository.incrementLikes(id);
    }
    @Transactional
    public void dislikeBlogPost(Long id) {
        if (!blogPostRepository.existsById(id)) {
            throw new RuntimeException("Blog post not found");
        }
        BlogEngagement engagement =
                blogEngagementRepository.findByBlogPostId(id)
                        .orElse(new BlogEngagement(id));
        if (engagement.getId() == null) {
            blogEngagementRepository.save(engagement);
        }
        blogEngagementRepository.incrementDislikes(id);
    }
}