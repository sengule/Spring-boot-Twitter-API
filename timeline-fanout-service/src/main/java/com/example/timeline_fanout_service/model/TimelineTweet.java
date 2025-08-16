package com.example.timeline_fanout_service.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class TimelineTweet {
    @EmbeddedId
    private TimelineTweetId id;
    private Timestamp createdAt;
}
