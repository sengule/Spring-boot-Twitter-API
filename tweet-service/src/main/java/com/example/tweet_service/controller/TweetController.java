package com.example.tweet_service.controller;

import com.example.tweet_service.model.Tweet;
import com.example.tweet_service.model.dto.ProfileTweetDto;
import com.example.tweet_service.model.dto.TweetCreateDto;
import com.example.tweet_service.model.dto.TweetUpdateDto;
import com.example.tweet_service.service.TweetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tweets")
public class TweetController {

    @Autowired
    private TweetService tweetService;

    @GetMapping("/{id}")
    public ResponseEntity<Tweet> getTweetById(@PathVariable UUID id) {
        Tweet t =  tweetService.getTweetById(id);
        return ResponseEntity.ok(t);
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public void createTweet(@RequestBody TweetCreateDto tweetCreateDto) {
        tweetService.createTweet(tweetCreateDto);
    }

    @DeleteMapping("/{tweetId}/delete")
    public ResponseEntity<Boolean> deleteTweetById(@PathVariable UUID tweetId){
        boolean isDeleted =  tweetService.deleteTweetById(tweetId);
        return ResponseEntity.ok(isDeleted);
    }

    @PutMapping("/update")
    public ResponseEntity<Boolean> updateTweet(@RequestBody TweetUpdateDto tweetUpdateDto){
        boolean isUpdated = tweetService.updateTweet(tweetUpdateDto);
        return ResponseEntity.ok(isUpdated);
    }

    @GetMapping("/users/{userId}/tweets")
    public ResponseEntity<List<ProfileTweetDto>> getUserProfileTweetsPage(
            @PathVariable UUID userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ){
        Pageable pageable = PageRequest.of(page ,size, Sort.by("createdAt").descending());
        List<ProfileTweetDto> profileTweetDtoList = tweetService.getUserProfileTweetPage(userId, pageable);
        return ResponseEntity.ok(profileTweetDtoList);
    }

}
