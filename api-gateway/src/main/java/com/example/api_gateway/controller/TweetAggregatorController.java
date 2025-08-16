package com.example.api_gateway.controller;

import com.example.api_gateway.model.tweet.TweetDetailDto;
import com.example.api_gateway.service.TweetAggregatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/api/tweets")
public class TweetAggregatorController {

    @Autowired
    private TweetAggregatorService tweetAggregatorService;

    @GetMapping("{id}/detail")
    public Mono<TweetDetailDto> getTweetDetail(@PathVariable UUID id){
        return tweetAggregatorService.getTweetDetail(id);
    }

}
