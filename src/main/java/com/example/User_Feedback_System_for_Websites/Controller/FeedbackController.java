package com.example.User_Feedback_System_for_Websites.Controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.User_Feedback_System_for_Websites.Entity.FeedbackEntity;
import com.example.User_Feedback_System_for_Websites.Service.FeedbackService;
@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {
    @Autowired
    private FeedbackService feedbackService;
    // Submit new feedback
    @PostMapping
    public ResponseEntity<FeedbackEntity> submitFeedback(@RequestBody FeedbackEntity feedback) { 
        FeedbackEntity savedFeedback = feedbackService.submitFeedback(feedback);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedFeedback);
    }
    // Get feedback by ID
    @GetMapping("/{id}")
    public ResponseEntity<FeedbackEntity> getFeedback(@PathVariable Long id) {
        FeedbackEntity feedback = feedbackService.getFeedbackById(id);
        return ResponseEntity.ok(feedback);
    }
    // Get all feedback
    @GetMapping("/allFeedback")
    public ResponseEntity<List<FeedbackEntity>> getAllFeedback() {
        List<FeedbackEntity> feedbackList = feedbackService.getAllFeedback();
        return ResponseEntity.ok(feedbackList);
    }
    // Get feedback by User ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<FeedbackEntity>> getFeedbackByUser(@PathVariable Long userId) {
        List<FeedbackEntity> feedbackList = feedbackService.getFeedbackByUser(userId);
        return ResponseEntity.ok(feedbackList);
    }
    // Get feedback by Website ID
    @GetMapping("/website/{websiteId}")
    public ResponseEntity<List<FeedbackEntity>> getFeedbackByWebsite(@PathVariable Long websiteId) {
        List<FeedbackEntity> feedbackList = feedbackService.getFeedbackByWebsite(websiteId);
        return ResponseEntity.ok(feedbackList);
    }
    // Get feedback by Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<FeedbackEntity>> getFeedbackByStatus(@PathVariable String status) {
        List<FeedbackEntity> feedbackList = feedbackService.getFeedbackByStatus(status);
        return ResponseEntity.ok(feedbackList);
    }
    // Get feedback by Category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<FeedbackEntity>> getFeedbackByCategory(@PathVariable String category) {
        List<FeedbackEntity> feedbackList = feedbackService.getFeedbackByCategory(category);
        return ResponseEntity.ok(feedbackList);
    }
    // Get feedback by minimum rating
    @GetMapping("/rating/{minRating}")
    public ResponseEntity<List<FeedbackEntity>> getFeedbackByMinimumRating(@PathVariable int minRating) {
        List<FeedbackEntity> feedbackList = feedbackService.getFeedbackByMinimumRating(minRating);
        return ResponseEntity.ok(feedbackList);
    }
    // Update feedback status
    @PutMapping("/{id}/status")
    public ResponseEntity<FeedbackEntity> updateStatus(@PathVariable Long id, @RequestParam String status) { 
        FeedbackEntity updatedFeedback = feedbackService.updateFeedbackStatus(id, status);
        return ResponseEntity.ok(updatedFeedback);
    }
    // Delete feedback
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeedback(@PathVariable Long id) {
        feedbackService.deleteFeedback(id);
        return ResponseEntity.noContent().build();
    }
}
