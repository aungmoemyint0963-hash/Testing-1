package com.springboot.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;

@Getter @Setter @AllArgsConstructor
public class StatsResponse {
    private long totalVideos;
    private long totalUsers;
    private long totalChannels;
    private long totalComments;
}