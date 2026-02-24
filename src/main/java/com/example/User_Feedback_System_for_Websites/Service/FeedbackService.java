package com.example.User_Feedback_System_for_Websites.Service;
import com.example.User_Feedback_System_for_Websites.Entity.FeedbackEntity;
import com.example.User_Feedback_System_for_Websites.Repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class FeedbackService {
    @Autowired
    private FeedbackRepository feedbackRepository;
    // Submit new feedback
    public FeedbackEntity submitFeedback(FeedbackEntity feedback) {
        return feedbackRepository.save(feedback);
    }
    // Get feedback by ID
    public FeedbackEntity getFeedbackById(Long id) {
        return feedbackRepository.findById(id).orElse(null);
    }
    // Get all feedback
    public List<FeedbackEntity> getAllFeedback() {
        return feedbackRepository.findAll();
    }
    // Get feedback by User ID
    public List<FeedbackEntity> getFeedbackByUser(Long userId) {
        return feedbackRepository.findFeedbackByUser(userId);
    }
    // Get feedback by Website ID
    public List<FeedbackEntity> getFeedbackByWebsite(Long websiteId) {
        return feedbackRepository.findFeedbackByWebsite(websiteId);
    }
    // Get feedback by Status
    public List<FeedbackEntity> getFeedbackByStatus(String status) {
        return feedbackRepository.findByStatus(status);
    }
    // Get feedback by Category
    public List<FeedbackEntity> getFeedbackByCategory(String category) {
        return feedbackRepository.findByCategory(category);
    }
    // Get feedback with a minimum rating
    public List<FeedbackEntity> getFeedbackByMinimumRating(int minRating) {
        return feedbackRepository.findFeedbackByMinimumRating(minRating);
    }
    // Update feedback status
    public FeedbackEntity updateFeedbackStatus(Long id, String status) {
        Optional<FeedbackEntity> existingFeedback = feedbackRepository.findById(id);

        if (existingFeedback.isPresent()) {
            FeedbackEntity feedback = existingFeedback.get();
            feedback.setStatus(status);
            return feedbackRepository.save(feedback);
        }
        return null; // Handle not found case
    }
    // Delete feedback
    public void deleteFeedback(Long id) {
        feedbackRepository.deleteById(id);
    }
}
