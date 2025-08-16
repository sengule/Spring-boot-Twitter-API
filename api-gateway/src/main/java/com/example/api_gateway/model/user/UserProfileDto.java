package com.example.api_gateway.model.user;

import java.sql.Timestamp;
import java.util.UUID;

public class UserProfileDto {

    private UUID userId;
    private String profileImageUrl;
    private String username;

    private Timestamp createdAt;

    private long followingCount;
    private long followerCount;

    public UserProfileDto(){}

    public UserProfileDto(
            UUID userId,
            String profileImageUrl,
            String username,
            Timestamp createdAt,
            long followingCount,
            long followerCount
    ) {
        this.userId = userId;
        this.profileImageUrl = profileImageUrl;
        this.username = username;
        this.createdAt = createdAt;
        this.followingCount = followingCount;
        this.followerCount = followerCount;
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

    public long getFollowingCount() {
        return followingCount;
    }

    public void setFollowingCount(long followingCount) {
        this.followingCount = followingCount;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public long getFollowerCount() {
        return followerCount;
    }

    public void setFollowerCount(long followerCount) {
        this.followerCount = followerCount;
    }

}
