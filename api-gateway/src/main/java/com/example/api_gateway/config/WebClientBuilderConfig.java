package com.example.api_gateway.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.codec.json.Jackson2JsonDecoder;
import org.springframework.http.codec.json.Jackson2JsonEncoder;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Configuration
public class WebClientBuilderConfig {

    Map<String, String> baseUrls = Map.of(
            "user-service", "http://user-service",
            "tweet-service", "http://tweet-service",
            "timeline-service", "http://timeline-service"
    );

    private final String BASE_URL = "http://localhost:8765";

    //Customizing Jackson Serializations for Timestamp class
    @Bean
    public ObjectMapper objectMapper() {
        return Jackson2ObjectMapperBuilder
                .json()
                .simpleDateFormat("yyyy-MM-dd HH:mm:ss")
                .modules(new JavaTimeModule())
                .featuresToDisable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
                .build();
    }

    @Bean
    public ExchangeStrategies exchangeStrategies(ObjectMapper objectMapper){
        return ExchangeStrategies.builder()
                .codecs(configurer -> {
                    configurer.defaultCodecs().jackson2JsonDecoder(
                            new Jackson2JsonDecoder(objectMapper)
                    );
                    configurer.defaultCodecs().jackson2JsonEncoder(
                            new Jackson2JsonEncoder(objectMapper)
                    );
                })
                .build();
    }

    @Bean
    @LoadBalanced
    public WebClient.Builder builder(ExchangeStrategies exchangeStrategies){
        return WebClient.builder()
                .exchangeStrategies(exchangeStrategies);
    }

}