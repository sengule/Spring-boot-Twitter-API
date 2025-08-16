package com.example.timeline_service.model.dtos;

import java.sql.Timestamp;
import java.util.UUID;

public class TweetDto {


    private UUID tweetId;

    private UUID userId;
    private String text;


    private Timestamp createdAt;

    public TweetDto() {}

    public TweetDto(UUID tweetId, UUID userId, String text, Timestamp createdAt) {
        this.tweetId = tweetId;
        this.userId = userId;
        this.text = text;
        this.createdAt = createdAt;
    }


    public UUID getTweetId() {
        return tweetId;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getText() {
        return text;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setTweetId(UUID tweetId) {
        this.tweetId = tweetId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
