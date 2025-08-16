package com.example.auth_service.kafka;

import com.example.auth_service.kafka.model.UserCreatedEventModel;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class KafkaEventProducer {

    private final KafkaTemplate<String, UserCreatedEventModel> kafkaTemplate;

    public void sendUserCreatedEvent(UserCreatedEventModel userCreatedEventModel) {
        kafkaTemplate.send("user-created", 1, "user-id", userCreatedEventModel);
    }
}

