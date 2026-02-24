package com.example.User_Feedback_System_for_Websites.Service;
import com.example.User_Feedback_System_for_Websites.Entity.AdminEntity;
import com.example.User_Feedback_System_for_Websites.Repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class AdminService {
    @Autowired
    private AdminRepository adminRepository;
    // Get all admins
    public List<AdminEntity> getAllAdmins() {
        return adminRepository.findAll();
    }
    // Get admin by ID
    public Optional<AdminEntity> getAdminById(Long id) {
        return adminRepository.findById(id);
    }
    // Create new admin
    public AdminEntity createAdmin(AdminEntity admin) {
        return adminRepository.save(admin);
    }
    // Update existing admin
    public AdminEntity updateAdmin(Long id, AdminEntity adminDetails) {
        return adminRepository.findById(id).map(admin -> {
            admin.setName(adminDetails.getName());
            admin.setEmail(adminDetails.getEmail());
            admin.setPassword(adminDetails.getPassword());
            admin.setAddress(adminDetails.getAddress());
            return adminRepository.save(admin);
        }).orElseThrow(() -> new RuntimeException("Admin not found with id: " + id));
    }
    // Delete admin
    public String deleteAdmin(Long id) {
        if (adminRepository.existsById(id)) {
            adminRepository.deleteById(id);
            return "Account deleted successfully";
        } else {
            throw new RuntimeException("Admin not found with id: " + id);
        }
    }
}
