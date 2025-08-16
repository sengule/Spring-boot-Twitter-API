package com.example.tweet_service.repository;

import com.example.tweet_service.model.Tweet;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TweetRepository extends JpaRepository<Tweet, UUID> {

    List<Tweet> findByUserId(UUID userId);

    @Query("DELETE FROM Tweet t WHERE t.userId = :userId")
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Transactional
    void deleteAllUserTweets(UUID userId);

    @Query("UPDATE Tweet t SET t.text = :updatedText WHERE t.tweetId = :tweetId")
    @Modifying
    @Transactional
    void updateUser(@Param("tweetId") UUID tweetId, @Param("updatedText") String updatedText);


    Page<Tweet> findAllByUserId(UUID userId, Pageable pageable);

    Page<Tweet> findAll(Pageable pageable);

}
