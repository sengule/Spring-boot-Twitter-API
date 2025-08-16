package com.example.tweet_service.kafka;

import com.example.tweet_service.kafka.model.KafkaTweetCreatedModel;
import com.example.tweet_service.kafka.model.KafkaTweetDeletedModel;
import com.example.tweet_service.model.Tweet;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class EventProducer {

    private final KafkaTemplate<String, KafkaTweetCreatedModel> kafkaTweetCreatedTemplate;
    private final KafkaTemplate<String, KafkaTweetDeletedModel> kafkaTweetDeletedTemplate;
    private final KafkaModelMapper modelMapper;

    public void sendTweetCreatedEvent(Tweet tweet) {
        KafkaTweetCreatedModel kafkaTweetCreatedModel = modelMapper.convertTweetToKafkaModel(tweet);
        System.out.println("Tweet created. Id is :" + kafkaTweetCreatedModel.getTweetId() + "User id " + kafkaTweetCreatedModel.getUserId());
        kafkaTweetCreatedTemplate.send("tweet-created", "tweet-id", kafkaTweetCreatedModel);
    }

    public void sendTweetDeletedEvent(UUID tweetId){
        KafkaTweetDeletedModel kafkaTweetDeletedModel = new KafkaTweetDeletedModel(tweetId);
        kafkaTweetDeletedTemplate.send("tweet-deleted",kafkaTweetDeletedModel);
    }


}
