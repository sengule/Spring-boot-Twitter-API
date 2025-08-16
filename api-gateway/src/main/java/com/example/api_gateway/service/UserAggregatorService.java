package com.example.api_gateway.service;

import com.example.api_gateway.model.follow.UserFollowsCountDto;
import com.example.api_gateway.model.tweet.ProfileTweetDto;
import com.example.api_gateway.model.user.UserProfileDto;
import com.example.api_gateway.model.user.UserSummaryDto;
import com.example.api_gateway.model.follow.FollowerUsersDto;
import com.example.api_gateway.model.follow.FollowingUsersDto;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.util.List;
import java.util.UUID;

@Service
public class UserAggregatorService {

    private final WebClient userWebClient;
    private final WebClient followWebClient;

    public UserAggregatorService(
            @Qualifier("userWebClient") WebClient userWebClient,
            @Qualifier("followWebClient") WebClient followWebClient
    ){
        this.userWebClient = userWebClient;
        this.followWebClient = followWebClient;
    }

    public Mono<FollowingUsersDto> getFollowingUsersPage(UUID userId, int page, int size){

        return followWebClient.get()
                .uri(uriBuilder ->
                        uriBuilder.path("/api/userFollows/{userId}/followed")
                                .queryParam("page",page)
                                .queryParam("size", size)
                                .build(userId)
                        )
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<UUID>>() {})
                .flatMap(this::getUserSummaryById)
                .map(FollowingUsersDto::new);
    }

    public Mono<FollowerUsersDto> getFollowerUsersPage(UUID userId, int page, int size){
        return followWebClient.get()
                .uri(uriBuilder ->
                        uriBuilder.path("/api/userFollows/{userId}/follower")
                                .queryParam("page",page)
                                .queryParam("size", size)
                                .build(userId)
                )
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<UUID>>() {})
                .flatMap(this::getUserSummaryById)
                .map(FollowerUsersDto::new);
    }

    public Mono<UserProfileDto> getUserProfile(UUID id) {
        Mono<UserProfileDto> userMono = userWebClient
                .get()
                .uri("/api/users/{id}/profile", id)
                .retrieve()
                .bodyToMono(UserProfileDto.class);

        Mono<UserFollowsCountDto> followMono = followWebClient
                .get()
                .uri("/api/userFollows/{id}/follows/count", id)
                .retrieve()
                .bodyToMono(UserFollowsCountDto.class);

        return Mono.zip(userMono, followMono)
                .map(tuple -> new UserProfileDto(
                        tuple.getT1().getUserId(),
                        tuple.getT1().getProfileImageUrl(),
                        tuple.getT1().getUsername(),
                        tuple.getT1().getCreatedAt(),
                        tuple.getT2().getFollowingCount(),
                        tuple.getT2().getFollowerCount()
                ));
    }



    private Mono<List<UserSummaryDto>> getUserSummaryById(List<UUID> userIdList) {
        return userWebClient.post()
                .uri("/api/users/summary")
                .body(BodyInserters.fromValue(userIdList))
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<>() {});
    }


}
