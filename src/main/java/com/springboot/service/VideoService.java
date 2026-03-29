package com.springboot.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.springboot.entity.Channel;
import com.springboot.entity.Video;
import com.springboot.repository.VideoRepository;

@Service
public class VideoService {
    @Autowired private VideoRepository videoRepository;
    @Autowired private FileStorageService fileStorageService;

    // ၁။ Video Upload Logic
    public Video uploadVideo(String title, String desc, MultipartFile videoFile, 
            MultipartFile thumbFile, Channel channel, Integer categoryId) throws IOException {
        Video video = new Video();
        video.setTitle(title);
        video.setDescription(desc);
        video.setChannel(channel);
        video.setCategoryId(categoryId); 

        String videoPath = fileStorageService.storeFile(videoFile, "videos");
        video.setVideoUrl(videoPath);

        if (thumbFile != null && !thumbFile.isEmpty()) {
            String thumbPath = fileStorageService.storeFile(thumbFile, "thumbnails");
            video.setThumbnailUrl(thumbPath);
        }

        video.setViewsCount(0); // View count ကို 0 ကနေ စပေးထားပါ
        return videoRepository.save(video);
    }

    // ၂။ Video အားလုံး ဆွဲထုတ်ခြင်း (Home Page & Admin Dashboard)
    public List<Video> getAllVideos() {
        return videoRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }

    // ၃။ Video တစ်ခုချင်းစီကြည့်ခြင်း + Views Count တိုးခြင်း
    public Video getVideoById(Integer id) {
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found"));
        
        video.setViewsCount(video.getViewsCount() + 1);
        return videoRepository.save(video);
    }

    // ၄။ Category တူတာတွေကို Related အနေနဲ့ ပြန်ပေးခြင်း
    public List<Video> getRelatedVideos(Integer videoId) {
        Video currentVideo = videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found"));
        
        Integer categoryId = currentVideo.getCategoryId();
        return videoRepository.findByCategoryIdAndIdNot(categoryId, videoId);
    }

    // ၅။ Admin အတွက် Video ဖျက်ခြင်း (DB + Files)
    @Transactional
    public void deleteVideoByAdmin(Integer videoId) {
        Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found with id: " + videoId));

        // Server ပေါ်က Video နဲ့ Thumbnail file တွေကို ဖျက်မယ်
        try {
            // Path တွေကို မင်းရဲ့ folder location အတိုင်း သေချာစစ်ပေးပါ
            Path videoFilePath = Paths.get("uploads/videos/").resolve(video.getVideoUrl());
            Files.deleteIfExists(videoFilePath);
            
            if (video.getThumbnailUrl() != null) {
                Path thumbFilePath = Paths.get("uploads/thumbnails/").resolve(video.getThumbnailUrl());
                Files.deleteIfExists(thumbFilePath);
            }
        } catch (IOException e) {
            // File ဖျက်လို့မရရင်တောင် DB က data ကိုတော့ ဆက်ဖျက်စေချင်လို့ log ပဲ ထုတ်ထားပါတယ်
            System.err.println("Could not delete files: " + e.getMessage());
        }

        videoRepository.delete(video);
    }

    // ၆။ Dashboard Stats အတွက် ရေတွက်ခြင်း
    public long countAllVideos() {
        return videoRepository.count();
    }
    public List<Video> getVideosByCategory(Integer categoryId) {
        return videoRepository.findByCategoryIdOrderByIdDesc(categoryId);
    }
    public List<Video> searchVideos(String query) {
        if (query == null || query.trim().isEmpty()) {
            return videoRepository.findAll(); // query မပါရင် အကုန်ပြမယ်
        }
        return videoRepository.searchByAllFields(query);
    }
 // Trending ဗီဒီယိုများ ရယူခြင်း
    public List<Video> getTrendingVideos() {
        return videoRepository.findTopTrendingVideos();
    }

    // Advanced Filter: အချိန်ကာလအလိုက် (Today, This Week)
    public List<Video> getFilteredVideos(String period) {
        LocalDateTime startDate;
        
        if ("today".equalsIgnoreCase(period)) {
            startDate = LocalDateTime.now().minusDays(1);
        } else if ("week".equalsIgnoreCase(period)) {
            startDate = LocalDateTime.now().minusWeeks(1);
        } else {
            return videoRepository.findAll();
        }
        
        return videoRepository.findByCreatedAtAfterOrderByViewsCountDesc(startDate);
    }
}