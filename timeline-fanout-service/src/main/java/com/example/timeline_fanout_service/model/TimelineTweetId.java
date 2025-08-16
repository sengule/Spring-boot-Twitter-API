package com.example.timeline_fanout_service.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class TimelineTweetId implements Serializable {
    @Column(name = "user_id")
    private UUID userId;
    private UUID tweetId;
}
