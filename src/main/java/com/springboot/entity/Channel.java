package com.springboot.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "channels")
@Getter @Setter
public class Channel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "channel_name", nullable = false)
    private String channelName;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "channel_profile_image")
    private String channelProfileImage;

    @Column(name = "subscribers_count")
    private Integer subscribersCount = 0;

    @Column(name = "video_count")
    private Integer videoCount = 0;
    
    private String profileUrl;
    private String coverUrl;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user; // ဘယ် User ရဲ့ Channel လဲဆိုတာ ချိတ်တာပါ

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
