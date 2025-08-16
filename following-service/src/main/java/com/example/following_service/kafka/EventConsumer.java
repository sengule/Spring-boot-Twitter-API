package com.example.following_service.kafka;

import com.example.following_service.repository.UserFollowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class EventConsumer {

    @Autowired
    private UserFollowRepository userFollowRepository;

    @KafkaListener(
            topicPartitions = @TopicPartition(
                    topic = "user-deleted",
                    partitions = {"1"}
            ),
            groupId = "follow-service"
    )
    public void consumeUserDeletionEvent(String id) {
        String userIdStr = id.replace("\"", "");
        UUID userId = UUID.fromString(userIdStr);
        System.out.println("Received User Deletion Event for user: " + userId);
        // delete follows
        userFollowRepository.deleteAllUserFollows(userId);
    }
}
