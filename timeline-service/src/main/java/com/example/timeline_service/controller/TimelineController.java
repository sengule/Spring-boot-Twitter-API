package com.example.timeline_service.controller;

import com.example.timeline_service.service.TimelineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/timeline")
public class TimelineController {

    @Autowired
    private TimelineService timelineService;

    @GetMapping("{id}/fanout")
    public ResponseEntity<List<UUID>> getUserFanoutTimelinePageTweetId(
            @PathVariable("id") UUID userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ){
        List<UUID> tweetIdList = timelineService.getUserFanoutTimelinePageTweetId(userId, page, size);
        return ResponseEntity.ok(tweetIdList);
    }

}
