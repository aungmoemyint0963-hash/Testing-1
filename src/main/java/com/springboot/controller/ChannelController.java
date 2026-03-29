package com.springboot.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.springboot.entity.Channel;
import com.springboot.entity.User;
import com.springboot.service.ChannelService;
import com.springboot.service.UserService;

@RestController
@RequestMapping("/api/channels")
public class ChannelController {
    @Autowired private ChannelService channelService;
    @Autowired private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<?> createChannel(
            @RequestParam("channelName") String name,
            @RequestParam("description") String desc,
            @RequestParam("userId") Integer userId, // လက်ရှိမှာ ID နဲ့ပဲ အရင်စမ်းမယ်
            @RequestParam(value = "image", required = false) MultipartFile file) {
        
        try {
            User user = userService.findById(userId); // UserService မှာ findById method လိုပါမယ်
            Channel channel = channelService.createChannel(name, desc, file, user);
            return ResponseEntity.ok(channel);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
        @PutMapping("/{id}/update")
        public ResponseEntity<Channel> updateChannel(
                @PathVariable Integer id,
                @RequestParam(required = false) String name,
                @RequestParam(required = false) String description,
                @RequestParam(value = "profile", required = false) MultipartFile profile,
                @RequestParam(value = "cover", required = false) MultipartFile cover) {
            
            try {
                Channel updated = channelService.updateChannel(id, name, description, profile, cover);
                return ResponseEntity.ok(updated);
            } catch (IOException e) {
                return ResponseEntity.status(500).build();
            }
    }
}
