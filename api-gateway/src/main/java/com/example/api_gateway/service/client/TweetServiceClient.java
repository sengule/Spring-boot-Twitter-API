package com.example.api_gateway.service.client;

import com.example.api_gateway.model.tweet.TweetDto;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface TweetServiceClient {
    Mono<TweetDto> getTweetById(UUID id);
}
