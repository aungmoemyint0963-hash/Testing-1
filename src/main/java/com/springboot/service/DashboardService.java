package com.springboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.dto.StatsResponse;
import com.springboot.repository.ChannelRepository;
import com.springboot.repository.CommentRepository;
import com.springboot.repository.UserRepository;
import com.springboot.repository.VideoRepository;

@Service
public class DashboardService {
    @Autowired private VideoRepository videoRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private ChannelRepository channelRepository;
    @Autowired private CommentRepository commentRepository;

    public StatsResponse getSystemStats() {
        return new StatsResponse(
            videoRepository.count(),
            userRepository.count(),
            channelRepository.count(),
            commentRepository.count()
        );
    }
}
