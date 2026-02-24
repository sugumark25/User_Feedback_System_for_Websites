package com.example.User_Feedback_System_for_Websites.Repository;
import com.example.User_Feedback_System_for_Websites.Entity.FeedbackEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface FeedbackRepository extends JpaRepository<FeedbackEntity, Long> {
    // Get feedback by user ID
    List<FeedbackEntity> findByUserId(Long userId);
    // Get feedback by website ID
    List<FeedbackEntity> findByWebsiteId(Long websiteId);
    // Get feedback by status
    List<FeedbackEntity> findByStatus(String status);
    // Get feedback by category
    List<FeedbackEntity> findByCategory(String category);
    // JPQL Query: Find all feedback for a specific user
    @Query("SELECT f FROM FeedbackEntity f WHERE f.user.id = :userId")
    List<FeedbackEntity> findFeedbackByUser(Long userId);
    // JPQL Query: Find all feedback for a specific website
    @Query("SELECT f FROM FeedbackEntity f WHERE f.website.id = :websiteId")
    List<FeedbackEntity> findFeedbackByWebsite(Long websiteId);
    // JPQL Query: Get feedback based on rating
    @Query("SELECT f FROM FeedbackEntity f WHERE f.rating >= :minRating")
    List<FeedbackEntity> findFeedbackByMinimumRating(int minRating);
}
