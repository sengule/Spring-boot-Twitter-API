package com.example.api_gateway.service.client;

import com.example.api_gateway.model.user.UserSummaryDto;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface UserServiceClient {
    Mono<UserSummaryDto> getUserSummaryById(UUID id);
}
