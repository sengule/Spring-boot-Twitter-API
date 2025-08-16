package com.example.following_service.model.dto;

public class UserFollowsCountDto {

    long followingCount;
    long followerCount;

    public UserFollowsCountDto(long followingCount, long followerCount) {
        this.followingCount = followingCount;
        this.followerCount = followerCount;
    }

    public long getFollowingCount() {
        return followingCount;
    }

    public void setFollowingCount(long followingCount) {
        this.followingCount = followingCount;
    }

    public long getFollowerCount() {
        return followerCount;
    }

    public void setFollowerCount(long followerCount) {
        this.followerCount = followerCount;
    }
}
