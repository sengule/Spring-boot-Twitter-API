package com.example.following_service.service;

import com.example.following_service.model.UserFollow;
import com.example.following_service.model.UserFollowId;
import com.example.following_service.model.dto.UserFollowsCountDto;
import com.example.following_service.repository.UserFollowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.UUID;

@Service
public class UserFollowService {
    @Autowired
    UserFollowRepository userFollowRepository;

    public void followUser(UUID followedId, UUID followerId) {
        UserFollowId userFollowId = new UserFollowId();
        userFollowId.setFollowerId(followerId);
        userFollowId.setFollowedId(followedId);
        userFollowRepository.save(new UserFollow(userFollowId));
    }

    public void unfollowUser(UUID followerId, UUID followedId) {
        UserFollowId userFollowId = new UserFollowId();
        userFollowId.setFollowerId(followerId);
        userFollowId.setFollowedId(followedId);
        userFollowRepository.delete(new UserFollow(userFollowId));
    }

    public UserFollowsCountDto getUserFollowsCount(UUID id) {
        long followingCount = userFollowRepository.getFollowingCount(id);
        long followerCount = userFollowRepository.getFollowerCount(id);
        return new UserFollowsCountDto(followingCount, followerCount);
    }

    public List<UUID> getUserFollowedPage(UUID userId, Pageable pageable) {
        return userFollowRepository.findFollowedIdsByFollowerId(userId, pageable).getContent();
    }

    public List<UUID> getUserFollowerPage(UUID userId, Pageable pageable) {
        return userFollowRepository.findFollowerIdsByFollowedId(userId, pageable).getContent();
    }

    public List<UUID> getUserFollowerIdList(UUID id){
        return userFollowRepository.getFollowerIds(id);
    }
}
