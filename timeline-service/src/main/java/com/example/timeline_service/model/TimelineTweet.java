package com.example.timeline_service.model;

import java.sql.Timestamp;
import java.util.UUID;

public class TimelineTweet {
    UUID tweetId;
    UUID userId;
    String userProfileImageUrl;
    String username;
    String text;
    Timestamp createdAt;



    public TimelineTweet(UUID tweetId, UUID userId, String userProfileImageUrl, String username, String text, Timestamp createdAt) {
        this.tweetId = tweetId;
        this.userId = userId;
        this.userProfileImageUrl = userProfileImageUrl;
        this.username = username;
        this.text = text;
        this.createdAt = createdAt;
    }

    public TimelineTweet() {
    }

    public UUID getTweetId() {
        return tweetId;
    }

    public void setTweetId(UUID tweetId) {
        this.tweetId = tweetId;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public String getUserProfileImageUrl() {
        return userProfileImageUrl;
    }

    public void setUserProfileImageUrl(String userProfileImageUrl) {
        this.userProfileImageUrl = userProfileImageUrl;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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
