package com.example.api_gateway.config;

import com.example.api_gateway.util.BaseUrl;
import com.example.api_gateway.util.BaseUrlProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    private final BaseUrlProvider baseUrlProvider;

    private final WebClient.Builder builder;

    public WebClientConfig(BaseUrlProvider baseUrlProvider,WebClient.Builder builder) {
        this.baseUrlProvider = baseUrlProvider;
        this.builder = builder;
    }

    @Bean
    public WebClient userWebClient(){
        String baseUrl = baseUrlProvider.getBaseUrl(BaseUrl.USER);
        return builder.baseUrl("http://user-service").build();
    }

    @Bean
    public WebClient tweetWebClient(){
        String baseUrl = baseUrlProvider.getBaseUrl(BaseUrl.TWEET);
        return builder.baseUrl("http://tweet-service").build();
    }

    @Bean
    public WebClient followWebClient(){
        String baseUrl = baseUrlProvider.getBaseUrl(BaseUrl.FOLLOW);
        return builder.baseUrl("http://following-service").build();
    }

    @Bean
    public WebClient timelineWebClient(){
        String baseUrl = baseUrlProvider.getBaseUrl(BaseUrl.TIMELINE);
        return builder.baseUrl(baseUrl).build();
    }

}
