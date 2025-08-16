package com.example.api_gateway.service.client;

import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

public interface TimelineServiceClient {
    Mono<List<UUID>> getTimelineFollowerTweetPage(UUID userId, int page, int size);
}
