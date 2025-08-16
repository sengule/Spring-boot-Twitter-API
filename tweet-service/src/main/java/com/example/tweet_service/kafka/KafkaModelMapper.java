package com.example.tweet_service.kafka;

import com.example.tweet_service.kafka.model.KafkaTweetCreatedModel;
import com.example.tweet_service.model.Tweet;
import org.springframework.stereotype.Component;

@Component
public class KafkaModelMapper {

    public KafkaTweetCreatedModel convertTweetToKafkaModel(Tweet tweet){
        return new KafkaTweetCreatedModel(tweet.getTweetId(), tweet.getUserId(), tweet.getCreatedAt());
    }
}
