package com.rohit.blog.repository;


import com.rohit.blog.entity.BlogPost;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BlogPostRepository extends JpaRepository<BlogPost, Long> {
    Page<BlogPost> findAllByOrderByCreatedAtDesc(Pageable pageable);
    @Query("SELECT bp FROM BlogPost bp ORDER BY bp.createdAt DESC")
    Page<BlogPost> findAllOrderByCreatedAtDesc(Pageable pageable);
}