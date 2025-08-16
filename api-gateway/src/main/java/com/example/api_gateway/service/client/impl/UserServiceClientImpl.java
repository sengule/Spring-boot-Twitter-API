package com.example.api_gateway.service.client.impl;

import com.example.api_gateway.model.user.UserSummaryDto;
import com.example.api_gateway.service.client.UserServiceClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
public class UserServiceClientImpl implements UserServiceClient {

    private final WebClient userWebClient;

    public UserServiceClientImpl(
            @Qualifier("userWebClient") WebClient userWebClient
    ){
        this.userWebClient = userWebClient;
    }

    @Override
    public Mono<UserSummaryDto> getUserSummaryById(UUID id) {
        return userWebClient.get()
                .uri("/api/users/{id}/summary", id)
                .retrieve()
                .bodyToMono(UserSummaryDto.class);
    }
}
