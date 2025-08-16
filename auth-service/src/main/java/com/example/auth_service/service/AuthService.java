package com.example.auth_service.service;

import com.example.auth_service.dto.UserInfo;
import com.example.auth_service.dto.UserLoginDto;
import com.example.auth_service.dto.UserSignupDto;
import com.example.auth_service.kafka.KafkaEventProducer;
import com.example.auth_service.kafka.model.UserCreatedEventModel;
import com.example.auth_service.model.User;
import com.example.auth_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@RequiredArgsConstructor
@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final KafkaEventProducer kafkaEventProducer;

    public UserInfo signup(UserSignupDto userSignUpDto){
        User user = new User();
        user.setEmail(userSignUpDto.getEmail());
        user.setUsername(userSignUpDto.getUsername());
        user.setPassword(passwordEncoder.encode(userSignUpDto.getPassword()));
        User savedUser = userRepository.save(user);

        kafkaEventProducer.sendUserCreatedEvent(new UserCreatedEventModel(savedUser.getUserId(), savedUser.getUsername(), savedUser.getEmail()));

        UserInfo userInfo = UserInfo.builder()
                .id(savedUser.getUserId())
                .username(savedUser.getUsername())
                .email(savedUser.getEmail())
                .role("USER")
                .build();
        return userInfo;
    }

    public UserInfo login(UserLoginDto userLoginDto){
        User user = userRepository.findByUsername(userLoginDto.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        String encodedPassword = passwordEncoder.encode(userLoginDto.getPassword());

        if (!encodedPassword.equals(user.getPassword())){
            //password incorrect, give global exception handling
            System.out.println("Password is incorrect");
            return null;
        }

        UserInfo userInfo = UserInfo.builder()
                .id(user.getUserId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role("USER")
                .build();
        return userInfo;
    }
}
