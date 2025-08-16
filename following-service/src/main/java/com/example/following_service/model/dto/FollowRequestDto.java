package com.example.following_service.model.dto;

import java.util.UUID;

public class FollowRequestDto {

    UUID followerId;
    UUID followedId;

    FollowRequestDto() {}

    public UUID getFollowerId() {
        return followerId;
    }

    public UUID getFollowedId() {
        return followedId;
    }

    public void setFollowerId(UUID followerId) {
        this.followerId = followerId;
    }

    public void setFollowedId(UUID followedId) {
        this.followedId = followedId;
    }
}
