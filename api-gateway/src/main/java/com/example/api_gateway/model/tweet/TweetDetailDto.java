package com.example.api_gateway.model.tweet;

import java.sql.Timestamp;
import java.util.UUID;

public class TweetDetailDto {

    private UUID tweetId;
    private UUID userId;
    private String username;
    private String profileImageUrl;
    private String text;
    private Timestamp createdAt;

    public TweetDetailDto(UUID tweetId, UUID userId, String username, String profileImageUrl, String text, Timestamp createdAt) {
        this.tweetId = tweetId;
        this.userId = userId;
        this.username = username;
        this.profileImageUrl = profileImageUrl;
        this.text = text;
        this.createdAt = createdAt;
    }
    public TweetDetailDto(){}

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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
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
