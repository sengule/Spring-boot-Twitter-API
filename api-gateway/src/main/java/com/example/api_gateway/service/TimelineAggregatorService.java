package com.example.api_gateway.service;

import com.example.api_gateway.model.timeline.TimelineTweetsDto;
import com.example.api_gateway.model.tweet.TweetDetailDto;
import com.example.api_gateway.service.client.TimelineServiceClient;
import com.example.api_gateway.service.client.TweetServiceClient;
import com.example.api_gateway.service.client.UserServiceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class TimelineAggregatorService {

    private final TimelineServiceClient timelineServiceClient;
    private final TweetServiceClient tweetServiceClient;
    private final UserServiceClient userServiceClient;

    public Mono<TimelineTweetsDto> getUserFollowTimelineTweetPage(UUID userId, int page, int size){
        //Getting timeline tweet page from timeline: returns ids of tweet
        //Convert it to tweetdetaildto
        //Wrapp data with TimelineTweetDto
        return timelineServiceClient.getTimelineFollowerTweetPage(userId,page,size)
                .flatMapMany(Flux::fromIterable)
                .flatMapSequential(tweetId ->
                        tweetServiceClient.getTweetById(tweetId)
                                .flatMap(tweetDto ->
                                        userServiceClient.getUserSummaryById(tweetDto.getUserId())
                                                .map(userDto -> {
                                                    return new TweetDetailDto(
                                                            tweetDto.getTweetId(),
                                                            tweetDto.getUserId(),
                                                            userDto.getUsername(),
                                                            userDto.getProfileImageUrl(),
                                                            tweetDto.getText(),
                                                            tweetDto.getCreatedAt()
                                                    );
                                                })
                                )
                )
                .collectList()
                .map(tweetDetailList -> new TimelineTweetsDto(tweetDetailList, page, size));
    }



}
