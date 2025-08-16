package com.example.api_gateway.controller;

import com.example.api_gateway.model.follow.FollowerUsersDto;
import com.example.api_gateway.model.follow.FollowingUsersDto;
import com.example.api_gateway.model.tweet.ProfileTweetDto;
import com.example.api_gateway.model.user.UserProfileDto;
import com.example.api_gateway.service.UserAggregatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;


import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserAggregatorController {

    @Autowired
    private UserAggregatorService userAggregatorService;

    @GetMapping("{id}/following")
    public Mono<FollowingUsersDto> getUserFollowingsPage(
            @PathVariable UUID id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        return userAggregatorService.getFollowingUsersPage(id,page,size);
    }

    @GetMapping("{id}/followers")
    public Mono<FollowerUsersDto> getUserFollowersPage(
            @PathVariable UUID id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        return userAggregatorService.getFollowerUsersPage(id,page,size);
    }

    @GetMapping("{id}/profile")
    public Mono<UserProfileDto> getUserProfile(@PathVariable UUID id){
        return userAggregatorService.getUserProfile(id);
    }

//    @GetMapping("{id}/tweets")
//    public List<ProfileTweetDto> getUserProfileTweetsPage(
//            @PathVariable UUID userId,
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "20") int size
//    ){
//        return userAggregatorService.getUserProfileTweetPage(userId,page,size);
//    }
}
