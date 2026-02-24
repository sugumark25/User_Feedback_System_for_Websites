package com.example.User_Feedback_System_for_Websites.Service;

import com.example.User_Feedback_System_for_Websites.Entity.UserEntity;
import com.example.User_Feedback_System_for_Websites.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    // Get all users
    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }
    // Get user by ID
    public Optional<UserEntity> getUserById(Long id) {
        return userRepository.findById(id);
    }
    // Create new user
    public UserEntity createUser(UserEntity user) {
        return userRepository.save(user);
    }
    // Update existing user
    public UserEntity updateUser(Long id, UserEntity userDetails) {
        return userRepository.findById(id).map(user -> {
            user.setName(userDetails.getName());
            user.setEmail(userDetails.getEmail());
            user.setPassword(userDetails.getPassword());
            user.setAddress(userDetails.getAddress());
            return userRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }
    // Delete user
    public String deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return "User account deleted successfully";
        } else {
            throw new RuntimeException("User not found with id: " + id);
        }
    }
}
