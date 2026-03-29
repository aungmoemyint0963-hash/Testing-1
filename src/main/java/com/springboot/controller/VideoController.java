package com.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.springboot.entity.Channel;
import com.springboot.entity.Video;
import com.springboot.service.ChannelService;
import com.springboot.service.HistoryService;
import com.springboot.service.VideoService;

@RestController
@RequestMapping("/api/videos")
public class VideoController {
    @Autowired private VideoService videoService;
    @Autowired private ChannelService channelService; // findByChannelId logic လိုပါမယ်
    @Autowired private HistoryService historyService;
    
    @PostMapping("/upload")
    public ResponseEntity<?> uploadVideo(
            @RequestParam("title") String title,
            @RequestParam("description") String desc,
            @RequestParam("channelId") Integer channelId,
            @RequestParam(value = "categoryId", required = false) Integer categoryId, // Optional လုပ်ထားပါတယ်
            @RequestParam("video") MultipartFile videoFile,
            @RequestParam(value = "thumbnail", required = false) MultipartFile thumbFile) {

        try {
            // Channel ရှိမရှိ အရင်စစ်မယ် (ChannelService မှာ findById ဆောက်ထားဖို့လိုပါတယ်)
            Channel channel = channelService.findById(channelId);
            Video savedVideo = videoService.uploadVideo(title, desc, videoFile, thumbFile, channel, categoryId);
            return ResponseEntity.ok(savedVideo);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
    @GetMapping("/all")
    public ResponseEntity<List<Video>> getAllVideos() {
        List<Video> videos = videoService.getAllVideos();
        return ResponseEntity.ok(videos);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Video> getVideoDetails(@PathVariable Integer id) {
        Video video = videoService.getVideoById(id);
        return ResponseEntity.ok(video);
    }
    @GetMapping("/{id}/related")
    public ResponseEntity<List<Video>> getRelatedVideos(@PathVariable Integer id) {
        List<Video> relatedVideos = videoService.getRelatedVideos(id);
        return ResponseEntity.ok(relatedVideos);
    }
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Video>> getVideosByCategory(@PathVariable Integer categoryId) {
        List<Video> videos = videoService.getVideosByCategory(categoryId);
        return ResponseEntity.ok(videos);
    }
    @GetMapping("/search")
    public ResponseEntity<List<Video>> searchVideos(@RequestParam String query) {
        List<Video> results = videoService.searchVideos(query);
        return ResponseEntity.ok(results);
    }
    @GetMapping("/{videoId}")
    public ResponseEntity<Video> getVideoDetail(@PathVariable Integer videoId, @RequestParam Integer userId) {
        // ဗီဒီယို အချက်အလက် ရှာမယ်
        Video video = videoService.getVideoById(videoId);
        
        // ကြည့်လိုက်တာနဲ့ History ထဲ ထည့်မယ်
        historyService.addToHistory(userId, videoId);
        
        return ResponseEntity.ok(video);
    }
 // Trending API
    @GetMapping("/trending")
    public ResponseEntity<List<Video>> getTrending() {
        return ResponseEntity.ok(videoService.getTrendingVideos());
    }

    // Advanced Filter API (ဥပမာ- /api/videos/filter?period=today)
    @GetMapping("/filter")
    public ResponseEntity<List<Video>> getFiltered(@RequestParam String period) {
        return ResponseEntity.ok(videoService.getFilteredVideos(period));
    }
}
