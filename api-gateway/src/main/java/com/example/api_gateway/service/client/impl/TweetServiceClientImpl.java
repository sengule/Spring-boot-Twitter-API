package com.example.api_gateway.service.client.impl;

import com.example.api_gateway.model.tweet.TweetDto;
import com.example.api_gateway.service.client.TweetServiceClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
public class TweetServiceClientImpl implements TweetServiceClient {

    private final WebClient tweetWebClient;

    public TweetServiceClientImpl(

            @Qualifier("tweetWebClient") WebClient tweetWebClient
    ){
        this.tweetWebClient = tweetWebClient;
    }

    @Override
    public Mono<TweetDto> getTweetById(UUID id) {
        return tweetWebClient.get()
                .uri("/api/tweets/{id}", id)
                .retrieve()
                .bodyToMono(TweetDto.class);
    }
}
