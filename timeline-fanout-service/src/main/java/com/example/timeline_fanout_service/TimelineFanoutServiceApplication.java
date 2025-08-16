package com.example.timeline_fanout_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class TimelineFanoutServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TimelineFanoutServiceApplication.class, args);
	}

}
