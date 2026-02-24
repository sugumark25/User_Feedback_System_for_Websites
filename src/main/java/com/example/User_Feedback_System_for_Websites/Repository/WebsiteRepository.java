package com.example.User_Feedback_System_for_Websites.Repository;

import com.example.User_Feedback_System_for_Websites.Entity.WebsiteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WebsiteRepository extends JpaRepository<WebsiteEntity, Long> {

    // Check if a website URL already exists (to prevent duplicates)
    boolean existsByUrl(String url);

    // Get websites by name
    List<WebsiteEntity> findByName(String name);

    // Get websites by user ID (websites added by a specific user)
    List<WebsiteEntity> findByUserId(Long userId);

    // Get websites by keyword in name (case-insensitive search)
    @Query("SELECT w FROM WebsiteEntity w WHERE LOWER(w.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<WebsiteEntity> searchByKeyword(@Param("keyword") String keyword);

    // Get websites by domain extension (e.g., ".com", ".org")
    @Query("SELECT w FROM WebsiteEntity w WHERE LOWER(w.url) LIKE LOWER(CONCAT('%', :extension))")
    List<WebsiteEntity> findByDomainExtension(@Param("extension") String extension);

}
