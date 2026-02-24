package com.example.User_Feedback_System_for_Websites.Entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "feedbacks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "feedback_id")
    private Long id;
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true) // Ensures one-to-one mapping
    @JsonIgnore
    private UserEntity user;
    @ManyToOne
    @JoinColumn(name = "website_id", nullable = false)
    private WebsiteEntity website;
    @Column(name = "feedback_title", nullable = false)
    private String title;
    @Column(name = "feedback_content", columnDefinition = "TEXT", nullable = false)
    private String content;
    @Column(name = "feedback_rating", nullable = false)
    private int rating;    
    @Column(name = "feedback_status", nullable = false)
    private String status = "OPEN"; // Default status
    @Column(name = "feedback_category", nullable = false)
    private String category="OTHER";
    public FeedbackEntity(UserEntity user, WebsiteEntity website, String title, String content, int rating) {
        this.user = user;
        this.website = website;
        this.title = title;
        this.content = content;
        this.rating = rating;  // Default category
    }
}
