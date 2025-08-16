package com.example.api_gateway.feign;

import com.example.api_gateway.model.user.UserSummaryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.UUID;

@FeignClient("USER-SERVICE")
public interface UserClient {

    @PostMapping("/api/users/summary")
    public List<UserSummaryDto> getUserSummaries(@RequestBody List<UUID> userIds);
}
