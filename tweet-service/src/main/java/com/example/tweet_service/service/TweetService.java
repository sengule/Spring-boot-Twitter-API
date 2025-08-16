package com.example.tweet_service.service;


import com.example.tweet_service.kafka.EventProducer;
import com.example.tweet_service.model.Tweet;
import com.example.tweet_service.model.dto.ProfileTweetDto;
import com.example.tweet_service.model.dto.TweetCreateDto;
import com.example.tweet_service.model.dto.TweetUpdateDto;
import com.example.tweet_service.repository.TweetRepository;
import com.example.tweet_service.util.TweetMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class TweetService {

    @Autowired
    private TweetRepository tweetRepository;

    @Autowired
    private TweetMapper tweetMapper;

    @Autowired
    private EventProducer eventProducer;

    public Tweet getTweetById(UUID id) {
        return tweetRepository.getReferenceById(id);
    }

    public String createTweet(TweetCreateDto tweetCreateDto) {
        Tweet tweet = tweetMapper.toTweet(tweetCreateDto);
        Tweet savedTweet = tweetRepository.save(tweet);
        eventProducer.sendTweetCreatedEvent(savedTweet);
        return "Tweet created";
    }

    public boolean deleteTweetById(UUID tweetId) {
        tweetRepository.deleteById(tweetId);
        eventProducer.sendTweetDeletedEvent(tweetId);
        return true;
    }

    public List<Tweet> getUserTweets(UUID userId) {
        return tweetRepository.findByUserId(userId);
    }

    @KafkaListener(
            topicPartitions = @TopicPartition(
                    topic = "user-deleted",
                    partitions = {"1"}
            ),
            groupId = "tweet-service"
    )
    public boolean deleteAllUserTweets(String id) {
        String userIdStr = id.replace("\"", "");
        UUID userId = UUID.fromString(userIdStr);
        tweetRepository.deleteAllUserTweets(userId);
        return true;
    }

    public boolean updateTweet(TweetUpdateDto tweetUpdateDto) {
        tweetRepository.updateUser(tweetUpdateDto.getTweetId(), tweetUpdateDto.getUpdatedText());
        return true;
    }

    public List<Tweet> getAllTweets() {
        return tweetRepository.findAll();
    }

    public List<ProfileTweetDto> getUserProfileTweets(UUID userId){
        List<Tweet> tweetList = tweetRepository.findByUserId(userId);
        List<ProfileTweetDto> userProfileTweets = new ArrayList<>();
        for (Tweet tweet: tweetList){
            ProfileTweetDto profileTweet = tweetMapper.toProfileTweetDto(tweet);
            userProfileTweets.add(profileTweet);
        }
        return userProfileTweets;
    }

    public List<ProfileTweetDto> getUserProfileTweetPage(UUID userId, Pageable pageable){
        return tweetRepository
                .findAllByUserId(userId, pageable)
                .map(tweetMapper::toProfileTweetDto)
                .getContent();
    }
    
}
