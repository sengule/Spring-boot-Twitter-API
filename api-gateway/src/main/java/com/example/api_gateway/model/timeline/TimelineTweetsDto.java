package com.example.api_gateway.model.timeline;

import com.example.api_gateway.model.tweet.TweetDetailDto;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;


@AllArgsConstructor
@Data
public class TimelineTweetsDto {
    List<TweetDetailDto> tweets;
    int page;
    int size;
}
