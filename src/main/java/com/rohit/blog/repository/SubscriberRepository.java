package com.rohit.blog.repository;

import com.rohit.blog.entity.Subscriber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
@Repository
public interface SubscriberRepository extends JpaRepository<Subscriber, Long> {
    boolean existsByEmail(String email);
    Optional<Subscriber> findByEmail(String email);
    Optional<Subscriber> findByVerificationToken(String token);
    List<Subscriber> findByIsActiveAndIsVerified(Boolean isActive, Boolean
            isVerified);
    @Query("SELECT COUNT(s) FROM Subscriber s WHERE s.isActive = true AND s.isVerified = true")
    Long countActiveSubscribers();
}

