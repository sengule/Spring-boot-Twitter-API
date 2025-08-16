package com.example.user_service.util;

import com.example.user_service.model.User;
import com.example.user_service.model.dto.UserCreateDto;
import com.example.user_service.model.dto.UserSummaryDto;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserMapper() {}

    public User toUser(UserCreateDto userCreateDto){
        return new User(userCreateDto.getUsername(),userCreateDto.getEmail(),userCreateDto.getProfileImageUrl());
    }

    public UserSummaryDto toUserSummaryDto(User user){
        return new UserSummaryDto(
                user.getId(),
                user.getUsername(),
                user.getProfileImageUrl()
        );
    }
}
