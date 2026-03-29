package com.springboot.service;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.springboot.entity.Channel;
import com.springboot.entity.User;
import com.springboot.repository.ChannelRepository;

@Service
public class ChannelService {
    @Autowired private ChannelRepository channelRepository;
    @Autowired private FileStorageService fileStorageService;

    public Channel createChannel(String name, String desc, MultipartFile image, User user) throws IOException {
        Channel channel = new Channel();
        channel.setChannelName(name);
        channel.setDescription(desc);
        channel.setUser(user);

        if (image != null && !image.isEmpty()) {
            // static/uploads/channels/ ထဲမှာ သိမ်းဖို့ logic
        	String fileName = fileStorageService.storeFile(image, "channels");
            channel.setChannelProfileImage(fileName);
        }
        return channelRepository.save(channel);
    }
    public Channel findById(Integer id) {
        return channelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Channel not found with id: " + id));
    }
    public Channel updateChannel(Integer channelId, String name, String desc, 
            MultipartFile profile, MultipartFile cover) throws IOException {
Channel channel = channelRepository.findById(channelId)
.orElseThrow(() -> new RuntimeException("Channel not found"));

if (name != null) channel.setChannelName(name);
if (desc != null) channel.setDescription(desc);

// Profile ပုံ အသစ်ပါရင် သိမ်းမယ်
if (profile != null && !profile.isEmpty()) {
String profilePath = fileStorageService.storeFile(profile, "profiles");
channel.setProfileUrl(profilePath);
}

// Cover ပုံ အသစ်ပါရင် သိမ်းမယ်
if (cover != null && !cover.isEmpty()) {
String coverPath = fileStorageService.storeFile(cover, "covers");
channel.setCoverUrl(coverPath);
}

return channelRepository.save(channel);
}
}
