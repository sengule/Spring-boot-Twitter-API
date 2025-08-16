package com.example.following_service.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;

import java.sql.Timestamp;

@Entity
public class UserFollow {

    @EmbeddedId
    private UserFollowId id;

    @Column(updatable = false, insertable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp followedAt;

    public UserFollow(){}

    public UserFollow(UserFollowId id) {
        this.id = id;
    }

    public UserFollowId getId() {
        return id;
    }

    public void setId(UserFollowId id) {
        this.id = id;
    }
}
