package com.example.User_Feedback_System_for_Websites.Controller;
import com.example.User_Feedback_System_for_Websites.Entity.WebsiteEntity;
import com.example.User_Feedback_System_for_Websites.Service.WebsiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/websites")
public class WebsiteController {
    @Autowired
    private WebsiteService websiteService;
    //  Add a new website
    @PostMapping
    public ResponseEntity<WebsiteEntity> addWebsite(@RequestBody WebsiteEntity website) {
        return ResponseEntity.ok(websiteService.addWebsite(website));
    }
    //  Get all websites
    @GetMapping
    public ResponseEntity<List<WebsiteEntity>> getAllWebsites() {
        return ResponseEntity.ok(websiteService.getAllWebsites());
    }
    //  Get website by name
    @GetMapping("/name/{name}")
    public ResponseEntity<List<WebsiteEntity>> getWebsitesByName(@PathVariable String name) {
        return ResponseEntity.ok(websiteService.getWebsitesByName(name));
    }
    // Get websites by user ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WebsiteEntity>> getWebsitesByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(websiteService.getWebsitesByUserId(userId));
    }
    // Search websites by keyword
    @GetMapping("/search")
    public ResponseEntity<List<WebsiteEntity>> searchWebsitesByKeyword(@RequestParam String keyword) {
        return ResponseEntity.ok(websiteService.searchWebsitesByKeyword(keyword));
    }
    // Get websites by domain extension
    @GetMapping("/domain")
    public ResponseEntity<List<WebsiteEntity>> getWebsitesByDomain(@RequestParam String extension) {
        return ResponseEntity.ok(websiteService.getWebsitesByDomain(extension));
    }
    // Check if a website URL exists
    @GetMapping("/exists")
    public ResponseEntity<Boolean> checkWebsiteExists(@RequestParam String url) {
        return ResponseEntity.ok(websiteService.existsByUrl(url));
    }
}
