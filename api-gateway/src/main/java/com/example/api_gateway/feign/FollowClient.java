package com.example.api_gateway.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;
import java.util.UUID;

@FeignClient("FOLLOWING-SERVICE")
public interface FollowClient {

    @GetMapping("/api/userFollows/{userId}/followed/page/{page}/size/{size}")
    public List<UUID> getUserFollowedIdPage(@PathVariable UUID userId, @PathVariable int page, @PathVariable int size);

    @GetMapping("/api/userFollows/{userId}/follower/page/{page}/size/{size}")
    public List<UUID> getUserFollowerIdPage(@PathVariable UUID userId, @PathVariable int page, @PathVariable int size);
}
