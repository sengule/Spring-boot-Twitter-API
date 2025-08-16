package com.example.following_service.model;

import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Embeddable
public class UserFollowId implements Serializable {

    private UUID followerId;

    private UUID followedId;

    // --- Constructors ---
    public UserFollowId() {
    }

    public UserFollowId(UUID followerId, UUID followedId) {
        this.followerId = followerId;
        this.followedId = followedId;
    }

    // --- Getters and Setters ---
    public UUID getFollowerId() {
        return followerId;
    }

    public void setFollowerId(UUID followerId) {
        this.followerId = followerId;
    }

    public UUID getFollowedId() {
        return followedId;
    }

    public void setFollowedId(UUID followedId) {
        this.followedId = followedId;
    }

    // --- CRUCIAL: equals() and hashCode() implementations ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // Optimization: if same object reference, they are equal
        if (o == null || getClass() != o.getClass()) return false; // If null or different class, not equal
        UserFollowId that = (UserFollowId) o; // Cast to the correct type
        // Compare all fields that constitute the composite key
        return Objects.equals(followerId, that.followerId) && Objects.equals(followedId, that.followedId);
    }

    @Override
    public int hashCode() {
        // Generate hash code based on all fields that constitute the composite key
        return Objects.hash(followerId, followedId);
    }
}