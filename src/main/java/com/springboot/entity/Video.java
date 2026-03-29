package com.springboot.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "videos")
@Getter @Setter
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "category_id")
    private Integer categoryId;

    @Column(name = "video_url", nullable = false)
    private String videoUrl; // Server ပေါ်က file path သို့မဟုတ် link

    @Column(name = "thumbnail_url")
    private String thumbnailUrl;

    @Column(name = "views_count")
    private Integer viewsCount = 0;

    @ManyToOne
    @JoinColumn(name = "channel_id")
    private Channel channel; // ဘယ် Channel က တင်တာလဲဆိုတာ ချိတ်တာပါ

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
