package com.example.timeline_service.model.dtos;

import java.util.UUID;

public class UserSummaryDto {

    UUID id;
    String username;
    String profileImageUrl;

    public UserSummaryDto(String profileImageUrl, UUID id, String username) {
        this.profileImageUrl = profileImageUrl;
        this.id = id;
        this.username = username;
    }

    public UserSummaryDto() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }
}
