package com.example.tweet_service.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Tweet {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private UUID tweetId;

    private UUID userId;
    private String text;

    @Column(updatable = false, insertable = false)
    @CreationTimestamp
    private Timestamp createdAt;

    public Tweet() {}

    public Tweet(UUID tweetId, UUID userId, String text, Timestamp createdAt) {
        this.tweetId = tweetId;
        this.userId = userId;
        this.text = text;
        this.createdAt = createdAt;
    }


    public UUID getTweetId() {
        return tweetId;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getText() {
        return text;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setTweetId(UUID tweetId) {
        this.tweetId = tweetId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
