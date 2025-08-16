package com.example.auth_service.kafka.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class UserCreatedEventModel {
    private UUID id;
    private String username;
    private String email;
}


