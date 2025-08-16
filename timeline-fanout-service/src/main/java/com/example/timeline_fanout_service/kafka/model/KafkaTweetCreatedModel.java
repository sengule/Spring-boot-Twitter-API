package com.example.timeline_fanout_service.kafka.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class KafkaTweetCreatedModel {
    private UUID userId;
    private UUID tweetId;
    private Timestamp createdAt;
}
