package com.example.User_Feedback_System_for_Websites.Entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
@Entity
@Data
@Table(name = "admins")
public class AdminEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "admin_id")
    private Long id;
    @Column(name = "admin_name", nullable = false)
    private String name;
    @Column(name = "admin_email", nullable = false, unique = true)
    private String email;
    @Column(name = "admin_password", nullable = false)
    private String password;
    @Column(name = "admin_address", nullable = false)
    private String address;
    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    @JsonIgnore
    private UserEntity user;
}
