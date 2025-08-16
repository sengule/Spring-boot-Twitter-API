package com.example.timeline_service.service;

import com.example.timeline_service.feign.TimelineFanoutClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TimelineService {

    @Autowired
    private TimelineFanoutClient timelineFanoutClient;

    public List<UUID> getUserFanoutTimelinePageTweetId(UUID userId, int page, int size){
        return timelineFanoutClient.getUserFanoutTimelinePage(userId, page, size).getBody();
    }
}
