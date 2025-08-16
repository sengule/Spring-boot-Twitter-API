package com.example.auth_service.dto;

import lombok.Data;

@Data
public class UserLoginDto {
    private String username;
    private String password;
}
