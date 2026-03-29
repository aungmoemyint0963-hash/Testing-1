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

import com.springboot.entity.WatchLater;
import com.springboot.service.WatchLaterService;

@RestController
@RequestMapping("/api/watchlater")
public class WatchLaterController {

    @Autowired
    private WatchLaterService watchLaterService;

    @PostMapping("/{videoId}")
    public ResponseEntity<String> toggleWatchLater(
            @PathVariable Integer videoId,
            @RequestParam Integer userId) {
        
        watchLaterService.toggleWatchLater(userId, videoId);
        return ResponseEntity.ok("Watch Later list updated!");
    }
    
    // User ရဲ့ list တစ်ခုလုံးကို ပြန်ထုတ်ပေးတဲ့ API
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WatchLater>> getMyWatchLater(@PathVariable Integer userId) {
        return ResponseEntity.ok(watchLaterService.getUserWatchLater(userId));
    }
}
