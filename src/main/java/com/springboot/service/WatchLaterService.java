package com.springboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.entity.User;
import com.springboot.entity.Video;
import com.springboot.entity.WatchLater;
import com.springboot.repository.UserRepository;
import com.springboot.repository.VideoRepository;
import com.springboot.repository.WatchLaterRepository;

import jakarta.transaction.Transactional;

@Service
public class WatchLaterService {
    @Autowired private WatchLaterRepository watchLaterRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private VideoRepository videoRepository;

    @Transactional
    public void toggleWatchLater(Integer userId, Integer videoId) {
        var existing = watchLaterRepository.findByUserIdAndVideoId(userId, videoId);

        if (existing.isPresent()) {
            watchLaterRepository.delete(existing.get()); // ရှိပြီးသားဆို ဖြုတ်မယ်
        } else {
            User user = userRepository.findById(userId).orElseThrow();
            Video video = videoRepository.findById(videoId).orElseThrow();

            WatchLater wl = new WatchLater();
            wl.setUser(user);
            wl.setVideo(video);
            watchLaterRepository.save(wl); // မရှိသေးရင် ထည့်မယ်
        }
    }
 // User တစ်ယောက်ချင်းစီရဲ့ Watch Later list ကို ပြန်ထုတ်ပေးတဲ့ method
    public List<WatchLater> getUserWatchLater(Integer userId) {
        return watchLaterRepository.findByUserIdOrderByAddedAtDesc(userId);
    }
}
