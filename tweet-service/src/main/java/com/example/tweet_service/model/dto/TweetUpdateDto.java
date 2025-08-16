package com.example.tweet_service.model.dto;

import org.antlr.v4.runtime.misc.NotNull;

import java.util.UUID;

public class TweetUpdateDto {

    @NotNull
    UUID tweetId;

    String updatedText;


    public TweetUpdateDto(UUID tweetId, String updatedText) {
        this.tweetId = tweetId;
        this.updatedText = updatedText;
    }

    public UUID getTweetId() {
        return tweetId;
    }

    public String getUpdatedText() {
        return updatedText;
    }

    public void setTweetId(UUID tweetId) {
        this.tweetId = tweetId;
    }

    public void setUpdatedText(String updatedText) {
        this.updatedText = updatedText;
    }
}
