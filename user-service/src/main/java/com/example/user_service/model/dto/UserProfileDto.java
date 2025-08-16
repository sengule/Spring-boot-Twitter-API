package com.example.user_service.model.dto;

import java.sql.Timestamp;
import java.util.UUID;

public class UserProfileDto {

    private UUID userId;
    private String profileImageUrl;
    private String username;
    private Timestamp createdAt;

    public UserProfileDto(UUID userId, String username, String profileImageUrl, Timestamp createdAt) {
        this.userId = userId;
        this.profileImageUrl = profileImageUrl;
        this.username = username;
        this.createdAt = createdAt;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
