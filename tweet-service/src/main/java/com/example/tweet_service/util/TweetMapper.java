package com.example.tweet_service.util;

import com.example.tweet_service.model.Tweet;
import com.example.tweet_service.model.dto.ProfileTweetDto;
import com.example.tweet_service.model.dto.TweetCreateDto;
import org.springframework.stereotype.Component;

@Component
public class TweetMapper {

    public Tweet toTweet(TweetCreateDto tweetCreateDto) {
        Tweet tweet = new Tweet();
        tweet.setText(tweetCreateDto.getText());
        tweet.setUserId(tweetCreateDto.getUserId());
        return tweet;
    }

    public ProfileTweetDto toProfileTweetDto(Tweet tweet){
        return new ProfileTweetDto(tweet.getTweetId(), tweet.getText(), tweet.getCreatedAt());
    }
}
