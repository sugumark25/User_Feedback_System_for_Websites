package com.example.User_Feedback_System_for_Websites.Controller;
import com.example.User_Feedback_System_for_Websites.Entity.AdminEntity;
import com.example.User_Feedback_System_for_Websites.Service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/admins")
public class AdminController {
    @Autowired
    private AdminService adminService;
    // Get all admins
    @GetMapping
    public ResponseEntity<List<AdminEntity>> getAllAdmins() {
        return ResponseEntity.ok(adminService.getAllAdmins());
    }
    // Get admin by ID
    @GetMapping("/{id}")
    public ResponseEntity<AdminEntity> getAdminById(@PathVariable Long id) {
        Optional<AdminEntity> admin = adminService.getAdminById(id);
        return admin.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    // Create new admin
    @PostMapping
    public ResponseEntity<AdminEntity> createAdmin(@RequestBody AdminEntity admin) {
        return ResponseEntity.ok(adminService.createAdmin(admin));
    }
    // Update existing admin
    @PutMapping("/{id}")
    public ResponseEntity<AdminEntity> updateAdmin(@PathVariable Long id, @RequestBody AdminEntity adminDetails) {
        try {
            AdminEntity updatedAdmin = adminService.updateAdmin(id, adminDetails);
            return ResponseEntity.ok(updatedAdmin);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(null);
        }
    }
    // Delete admin
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAdmin(@PathVariable Long id) {
        try {
            String message = adminService.deleteAdmin(id);
            return ResponseEntity.ok(message);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body("Admin not found with id: " + id);
        }
    }
}
