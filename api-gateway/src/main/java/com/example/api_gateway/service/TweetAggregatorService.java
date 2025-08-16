package com.example.api_gateway.service;

import com.example.api_gateway.model.tweet.TweetDetailDto;
import com.example.api_gateway.model.tweet.TweetDto;
import com.example.api_gateway.model.user.UserSummaryDto;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
public class TweetAggregatorService {

    private final WebClient userWebClient;
    private final WebClient tweetWebClient;

    public TweetAggregatorService(
            @Qualifier("userWebClient") WebClient userWebClient,
            @Qualifier("tweetWebClient") WebClient tweetWebClient
    ){
        this.userWebClient = userWebClient;
        this.tweetWebClient = tweetWebClient;
    }

    public Mono<TweetDetailDto> getTweetDetail(UUID tweetId){
       return getTweetDto(tweetId).flatMap(this::enrichTweetWithUser);
    }


    private Mono<TweetDto> getTweetDto(UUID tweetId){
        return tweetWebClient.get().uri("/api/tweet/{id}",tweetId)
                .retrieve()
                .bodyToMono(TweetDto.class);
    }

    private Mono<TweetDetailDto> enrichTweetWithUser(TweetDto tweetDto){
        return userWebClient.get()
                .uri("/api/users/{id}/summary", tweetDto.getUserId())
                .retrieve()
                .bodyToMono(UserSummaryDto.class)
                .map(userSummary-> new TweetDetailDto(
                        tweetDto.getTweetId(),
                        tweetDto.getUserId(),
                        userSummary.getUsername(),
                        userSummary.getProfileImageUrl(),
                        tweetDto.getText(),
                        tweetDto.getCreatedAt()
                ));
    }


}
