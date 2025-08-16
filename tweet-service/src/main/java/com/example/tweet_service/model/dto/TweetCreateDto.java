package com.example.tweet_service.model.dto;

import org.antlr.v4.runtime.misc.NotNull;

import java.util.UUID;

public class TweetCreateDto {

    @NotNull
    private UUID userId;

    private String text;

    public TweetCreateDto(UUID userId, String text) {
        this.userId = userId;
        this.text = text;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
