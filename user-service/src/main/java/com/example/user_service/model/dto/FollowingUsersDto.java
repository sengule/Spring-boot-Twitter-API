package com.example.user_service.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class FollowingUsersDto {

    @JsonProperty("following_users")
    List<UserSummaryDto> followingUsers;

    public FollowingUsersDto(List<UserSummaryDto> followingUsers) {
        this.followingUsers = followingUsers;
    }

    public List<UserSummaryDto> getFollowingUsers() {
        return followingUsers;
    }

    public void setFollowingUsers(List<UserSummaryDto> followingUsers) {
        this.followingUsers = followingUsers;
    }
}
