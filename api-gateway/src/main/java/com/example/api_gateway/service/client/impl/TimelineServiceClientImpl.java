package com.example.api_gateway.service.client.impl;

import com.example.api_gateway.service.client.TimelineServiceClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

@Service
public class TimelineServiceClientImpl implements TimelineServiceClient {

    private final WebClient timelineWebClient;

    public TimelineServiceClientImpl(
            @Qualifier("timelineWebClient") WebClient timelineWebClient
    ){
        this.timelineWebClient = timelineWebClient;
    }

    @Override
    public Mono<List<UUID>> getTimelineFollowerTweetPage(UUID userId, int page, int size) {
        return timelineWebClient.get()
                .uri(uriBuilder ->
                        uriBuilder.path("/api/timeline/{id}/fanout")
                                .queryParam("page", page)
                                .queryParam("size", size)
                                .build(userId)
                )
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<UUID>>() {})
                .onErrorResume(WebClientResponseException.class, ex -> {
                    System.out.println("Error occurred" + ex.getMessage());
                    return ex.getRawStatusCode() == 404
                            ? Mono.empty()
                            : Mono.error(ex);
                });

    }
}
