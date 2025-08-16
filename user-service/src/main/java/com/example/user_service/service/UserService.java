package com.example.user_service.service;

import com.example.user_service.exception.types.UserNotFoundException;
import com.example.user_service.kafka.EventProducer;
import com.example.user_service.kafka.model.UserCreatedEventModel;
import com.example.user_service.model.User;
import com.example.user_service.model.dto.UserCreateDto;
import com.example.user_service.model.dto.UserProfileDto;
import com.example.user_service.model.dto.UserSummaryDto;
import com.example.user_service.repository.UserRepository;
import com.example.user_service.util.DatabaseExceptionTranslator;
import com.example.user_service.util.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private EventProducer eventProducer;

    public User getUser(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(()->new UserNotFoundException("User not found"));
    }

    public boolean deleteUserById(UUID id) {
        if (!userRepository.existsById(id)) {
            return false;
        }

        userRepository.deleteById(id);
        eventProducer.sendUserDeletionEvent(id);
        return true;
    }

    public List<UserSummaryDto> getUserSummaries(List<UUID> userIds) {
        return userRepository.findAllById(userIds).stream()
                .map(user -> new UserSummaryDto(
                        user.getId(),
                        user.getUsername(),
                        user.getProfileImageUrl()
                ))
                .collect(Collectors.toList());
    }

    public UserProfileDto getUserProfileData(UUID id) {
        User user = userRepository.getReferenceById(id);
        return new UserProfileDto(
                user.getId(),
                user.getUsername(),
                user.getProfileImageUrl(),
                user.getCreatedAt()
        );
    }

    public UserSummaryDto getUserSummary(UUID id) {
        User user = userRepository.getReferenceById(id);
        return new UserSummaryDto(
                user.getId(),
                user.getUsername(),
                user.getProfileImageUrl()
        );
    }

    @KafkaListener(
            topicPartitions = @TopicPartition(
                    topic = "user-created",
                    partitions = {"1"}
            )
    )
    public void createUserProfile(UserCreatedEventModel userCreatedEventModel){
        User newUser = User.builder()
                .id(userCreatedEventModel.getId())
                .email(userCreatedEventModel.getEmail())
                .username(userCreatedEventModel.getUsername())
                .profileImageUrl(null)
                .build();
        userRepository.save(newUser);
    }


}
