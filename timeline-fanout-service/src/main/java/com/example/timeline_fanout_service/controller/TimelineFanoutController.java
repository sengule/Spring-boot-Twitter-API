package com.example.timeline_fanout_service.controller;

import com.example.timeline_fanout_service.service.TimelineFanoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.UUID;

@RestController
public class TimelineFanoutController {

    @Autowired
    private TimelineFanoutService timelineFanoutService;

    @GetMapping("{id}/timeline/fanout")
    ResponseEntity<List<UUID>> getUserFanoutTimelinePage(
            @PathVariable("id") UUID userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ){
        List<UUID> response = timelineFanoutService.getUserTimelineTweetIdPage(userId, page, size);
        return ResponseEntity.ok(response);
    }
}
