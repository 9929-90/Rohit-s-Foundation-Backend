package com.rohit.blog.repository;

import com.rohit.blog.entity.Feedback;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    Page<Feedback> findAllByOrderByCreatedAtDesc(Pageable pageable);

    @Query("SELECT COUNT(f) FROM Feedback f WHERE f.isRead = false")
    Long countUnreadFeedback();

    @Query("SELECT COUNT(f) FROM Feedback f")
    Long countTotalFeedback();

    Page<Feedback> findByIsReadOrderByCreatedAtDesc(Boolean isRead, Pageable pageable);
}