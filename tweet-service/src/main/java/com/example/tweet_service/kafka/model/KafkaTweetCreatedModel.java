package com.example.tweet_service.kafka.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class KafkaTweetCreatedModel {
    UUID tweetId;
    UUID userId;
    Timestamp createdAt;
}
