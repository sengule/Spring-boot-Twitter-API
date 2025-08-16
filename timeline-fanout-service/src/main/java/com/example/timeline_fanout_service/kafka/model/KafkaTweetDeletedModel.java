package com.example.timeline_fanout_service.kafka.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class KafkaTweetDeletedModel {
    UUID tweetId;
}
