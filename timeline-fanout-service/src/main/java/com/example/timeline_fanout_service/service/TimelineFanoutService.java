package com.example.timeline_fanout_service.service;

import com.example.timeline_fanout_service.feign.FollowsClient;
import com.example.timeline_fanout_service.kafka.model.KafkaTweetCreatedModel;
import com.example.timeline_fanout_service.kafka.model.KafkaTweetDeletedModel;
import com.example.timeline_fanout_service.model.TimelineTweet;
import com.example.timeline_fanout_service.model.TimelineTweetId;
import com.example.timeline_fanout_service.repository.TimelineFanoutRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class TimelineFanoutService {

    private final FollowsClient followsClient;
    private final TimelineFanoutRepository timelineFanoutRepository;

    @KafkaListener(
            topics ="tweet-created",
            containerFactory = "kafkaTweetCreatedListenerFactory"
    )
    public void consumeTweetCreatedEvent(KafkaTweetCreatedModel kafkaTweetCreatedModel) {
        //Take tweet id and user id from model
        //fetch users id from follower server
        //write userId timeline to tweet id
        List<TimelineTweet> timelineTweetList = new LinkedList<>();
        List<UUID> followerIdList = followsClient.getUserFollowerIdList(kafkaTweetCreatedModel.getUserId()).getBody();
        for (UUID followerId: followerIdList){
            TimelineTweetId timelineTweetId = new TimelineTweetId(followerId, kafkaTweetCreatedModel.getTweetId());
            TimelineTweet timelineTweet = new TimelineTweet(timelineTweetId, kafkaTweetCreatedModel.getCreatedAt());
            timelineTweetList.add(timelineTweet);
            System.out.println(timelineTweet.getId().getUserId());
        }
        timelineFanoutRepository.saveAll(timelineTweetList);
    }

    @KafkaListener(
            topics = "tweet-deleted",
            containerFactory = "kafkaTweetDeletedListenerFactory"
    )
    public void consumeTweetDeletedEvent(KafkaTweetDeletedModel kafkaTweetDeletedModel){
        //Delete tweets from timelines
        System.out.println("Tweet deleted message reached id: "+ kafkaTweetDeletedModel.getTweetId().toString());
    }

    public List<UUID> getUserTimelineTweetIdPage(UUID userId, int page, int size){
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return timelineFanoutRepository.findAllByIdUserId(userId, pageable).stream()
                .map(timelineTweet-> timelineTweet.getId().getTweetId())
                .collect(Collectors.toList());
    }

}
