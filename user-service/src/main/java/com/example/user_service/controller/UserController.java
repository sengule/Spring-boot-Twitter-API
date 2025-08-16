package com.example.user_service.controller;

import com.example.user_service.model.dto.*;
import com.example.user_service.model.User;
import com.example.user_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;
//
//    @GetMapping("/hello")
//    public String hello(){
//        return "Hello world";
//    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable("id") UUID userId){
        User user = userService.getUser(userId);
        return ResponseEntity.ok(user);
    }
    
    @PostMapping("/summary")
    public ResponseEntity<List<UserSummaryDto>> getUserSummaries(@RequestBody List<UUID> userIds){
        List<UserSummaryDto> userSummaryDtos = userService.getUserSummaries(userIds);
        return ResponseEntity.ok(userSummaryDtos);
    }

    @GetMapping("{id}/profile")
    public ResponseEntity<UserProfileDto> getUserProfileData(@PathVariable UUID id){
        UserProfileDto userProfileDto = userService.getUserProfileData(id);
        return ResponseEntity.ok(userProfileDto);
    }

    @GetMapping("{id}/summary")
    public ResponseEntity<UserSummaryDto> getUserSummary(@PathVariable UUID id){
        UserSummaryDto userSummaryDto = userService.getUserSummary(id);
        return ResponseEntity.ok(userSummaryDto);
    }
}
