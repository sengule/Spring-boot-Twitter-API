package com.example.api_gateway.controller;

import com.example.api_gateway.model.timeline.TimelineTweetsDto;
import com.example.api_gateway.service.TimelineAggregatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/")
public class TimelineAggregatorController {

    private final TimelineAggregatorService timelineAggregatorService;

    @GetMapping("{id}/timeline/follower")
    Mono<TimelineTweetsDto> getFollowerUsersTweetsPage(
            @PathVariable("id") UUID userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ){
        int a = 10;
        return timelineAggregatorService.getUserFollowTimelineTweetPage(userId,page,size);
    }

}
