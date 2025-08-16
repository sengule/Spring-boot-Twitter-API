package com.example.auth_service.dto;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class UserInfo{
    private UUID id;
    private String username;
    private String email;
    private String role;
}