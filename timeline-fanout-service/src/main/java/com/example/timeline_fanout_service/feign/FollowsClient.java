package com.example.timeline_fanout_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.UUID;

@FeignClient(value = "api-gateway", path = "following-service/api/follows")
public interface FollowsClient {

    @GetMapping("/{id}/follower/all")
    public ResponseEntity<List<UUID>> getUserFollowerIdList(@PathVariable UUID id);
}
