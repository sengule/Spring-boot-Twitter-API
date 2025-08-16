package com.example.tweet_service.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic tweetCreatedTopic() {
        return new NewTopic("tweet-created", 2, (short) 1); // 2 partitions, replication factor 1
    }

    @Bean
    public NewTopic tweetDeletedTopic(){
        return new NewTopic("tweet-deleted",2, (short) 1);
    }
}
