package com.springboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.entity.History;
import com.springboot.entity.User;
import com.springboot.entity.Video;
import com.springboot.repository.HistoryRepository;
import com.springboot.repository.UserRepository;
import com.springboot.repository.VideoRepository;

@Service
public class HistoryService {
    @Autowired private HistoryRepository historyRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private VideoRepository videoRepository;

    public void addToHistory(Integer userId, Integer videoId) {
        User user = userRepository.findById(userId).orElse(null);
        Video video = videoRepository.findById(videoId).orElse(null);

        if (user != null && video != null) {
            History history = new History();
            history.setUser(user);
            history.setVideo(video);
            historyRepository.save(history);
        }
    }
}
