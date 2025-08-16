package com.example.api_gateway.model.follow;

import com.example.api_gateway.model.user.UserSummaryDto;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class FollowingUsersDto {

    @JsonProperty("following_users")
    List<UserSummaryDto> followingUsers;

    public FollowingUsersDto(){}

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
