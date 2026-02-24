package com.example.User_Feedback_System_for_Websites.Service;
import com.example.User_Feedback_System_for_Websites.Entity.WebsiteEntity;
import com.example.User_Feedback_System_for_Websites.Repository.WebsiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class WebsiteService {
    @Autowired
    private WebsiteRepository websiteRepository;
    // Add a new website
    public WebsiteEntity addWebsite(WebsiteEntity website) {
        return websiteRepository.save(website);
    }
    //  Get all websites
    public List<WebsiteEntity> getAllWebsites() {
        return websiteRepository.findAll();
    }
    //  Get website by name
    public List<WebsiteEntity> getWebsitesByName(String name) {
        return websiteRepository.findByName(name);
    }
    //  Get websites by user ID
    public List<WebsiteEntity> getWebsitesByUserId(Long userId) {
        return websiteRepository.findByUserId(userId);
    }
    //  Search websites by keyword
    public List<WebsiteEntity> searchWebsitesByKeyword(String keyword) {
        return websiteRepository.searchByKeyword(keyword);
    }
    //  Get websites by domain extension
    public List<WebsiteEntity> getWebsitesByDomain(String extension) {
        return websiteRepository.findByDomainExtension(extension);
    }

    // ✅ Check if a website URL exists
    public boolean existsByUrl(String url) {
        return websiteRepository.existsByUrl(url);
    }
}
