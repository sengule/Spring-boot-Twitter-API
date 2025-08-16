package com.example.following_service.controller;


import com.example.following_service.model.dto.FollowRequestDto;
import com.example.following_service.model.dto.UserFollowsCountDto;
import com.example.following_service.service.UserFollowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController()
@RequestMapping("/api/follows")
public class UserFollowController {

    @Autowired
    private UserFollowService userFollowService;

    @PostMapping("")
    @ResponseStatus(HttpStatus.CREATED)
    public void followUser(@RequestBody FollowRequestDto followRequestDto) {
        userFollowService.followUser(followRequestDto.getFollowedId(), followRequestDto.getFollowerId());
    }

    @DeleteMapping("")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void unfollowUser(@PathVariable UUID followerId, @PathVariable UUID followedId){
        userFollowService.unfollowUser(followerId, followedId);
    }

    @GetMapping("{id}/follows/count")
    public ResponseEntity<UserFollowsCountDto> getUserFollowsCount(@PathVariable UUID id){
        UserFollowsCountDto dto = userFollowService.getUserFollowsCount(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("{userId}/followed")
    public ResponseEntity<List<UUID>> getUserFollowedIdPage(
            @PathVariable UUID userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ){
        Pageable pageable = PageRequest.of(page, size, Sort.by("followedAt").descending());
        List<UUID> idPage = userFollowService.getUserFollowedPage(userId, pageable);
        return ResponseEntity.ok(idPage);
    }


    @GetMapping("{userId}/follower")
    public ResponseEntity<List<UUID>>getUserFollowerIdPage(
            @PathVariable UUID userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ){
        Pageable pageable = PageRequest.of(page, size, Sort.by("followedAt").descending());
        List<UUID> idPage = userFollowService.getUserFollowerPage(userId, pageable);
        return ResponseEntity.ok(idPage);
    }

    @GetMapping("/{id}/follower/all")
    public ResponseEntity<List<UUID>> getUserFollowerIdList(@PathVariable UUID id){
        List<UUID> followerIdList = userFollowService.getUserFollowerIdList(id);
        return ResponseEntity.ok(followerIdList);
    }
}
/*


 */