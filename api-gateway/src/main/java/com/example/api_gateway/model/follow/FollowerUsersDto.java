package com.example.api_gateway.model.follow;

import com.example.api_gateway.model.user.UserSummaryDto;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class FollowerUsersDto {

    @JsonProperty("follower_users")
    List<UserSummaryDto> followerUsers;

    public FollowerUsersDto(List<UserSummaryDto> followerUsers) {
        this.followerUsers = followerUsers;
    }

    public List<UserSummaryDto> getFollowerUsers() {
        return followerUsers;
    }

    public void setFollowerUsers(List<UserSummaryDto> followerUsers) {
        this.followerUsers = followerUsers;
    }
}
