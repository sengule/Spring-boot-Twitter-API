package com.example.timeline_fanout_service.repository;

import com.example.timeline_fanout_service.model.TimelineTweet;
import com.example.timeline_fanout_service.model.TimelineTweetId;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TimelineFanoutRepository extends JpaRepository<TimelineTweet, TimelineTweetId> {

    List<TimelineTweet> findAllByIdUserId(UUID userId, Pageable pageable);
}
