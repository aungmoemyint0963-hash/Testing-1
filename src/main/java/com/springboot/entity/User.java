package com.springboot.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter @Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    private String name;

    @Column(name = "display_name") // Database column name နဲ့ ချိတ်တာပါ
    private String displayName; 

    private String profileImage;
    
    @Column(name = "is_banned", nullable = false)
    private boolean isBanned = false;

    private String role; 

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}