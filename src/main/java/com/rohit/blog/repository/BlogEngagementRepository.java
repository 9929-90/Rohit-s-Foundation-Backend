package com.rohit.blog.repository;


import com.rohit.blog.entity.BlogEngagement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface BlogEngagementRepository extends JpaRepository<BlogEngagement, Long> {
    Optional<BlogEngagement> findByBlogPostId(Long blogPostId);
    @Modifying
    @Query("UPDATE BlogEngagement be SET be.likesCount = be.likesCount + 1 WHERE be.blogPostId = :blogPostId")
    void incrementLikes(@Param("blogPostId") Long blogPostId);
    @Modifying
    @Query("UPDATE BlogEngagement be SET be.dislikesCount = be.dislikesCount + 1WHERE be.blogPostId = :blogPostId")
    void incrementDislikes(@Param("blogPostId") Long blogPostId);

void deleteByBlogPostId(Long blogPostId);

}