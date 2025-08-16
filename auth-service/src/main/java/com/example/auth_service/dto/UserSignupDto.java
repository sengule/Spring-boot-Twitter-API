package com.example.auth_service.dto;

import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class UserSignupDto {

    private String username;

    @Email
    private String email;

    private String password;

}
