package com.example.tweet_service.model.dto;

import java.sql.Timestamp;
import java.util.UUID;

public class ProfileTweetDto {

    private UUID tweetId;
    private String text;
    private Timestamp createdAt;

    public ProfileTweetDto(UUID tweetId, String text, Timestamp createdAt) {
        this.tweetId = tweetId;
        this.text = text;
        this.createdAt = createdAt;
    }

    public UUID getTweetId() {
        return tweetId;
    }

    public void setTweetId(UUID tweetId) {
        this.tweetId = tweetId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
