package com.example.auth_service.controller;

import com.example.auth_service.dto.AuthResponseDto;
import com.example.auth_service.dto.UserInfo;
import com.example.auth_service.dto.UserLoginDto;
import com.example.auth_service.dto.UserSignupDto;
import com.example.auth_service.service.AuthService;
import com.example.auth_service.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtUtil jwtUtil;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponseDto> signup(@RequestBody UserSignupDto userSignupDto){
        UserInfo userInfo = authService.signup(userSignupDto);
        String token = jwtUtil.generateToken(userSignupDto.getUsername());
        AuthResponseDto authResponseDto = AuthResponseDto.builder()
                .userInfo(userInfo)
                .token(token)
                .build();
        return ResponseEntity.ok(authResponseDto);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody UserLoginDto userLoginDto){
        UserInfo userInfo = authService.login(userLoginDto);
        String token = jwtUtil.generateToken(userLoginDto.getUsername());
        AuthResponseDto authResponseDto = AuthResponseDto.builder()
                .userInfo(userInfo)
                .token(token)
                .build();
        return ResponseEntity.ok(authResponseDto);
    }
}
