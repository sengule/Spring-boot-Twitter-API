package com.example.timeline_fanout_service.kafka;

import com.example.timeline_fanout_service.kafka.model.KafkaTweetCreatedModel;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

//@Service
//public class EventConsumer {
//
//    @KafkaListener(
//            topics ="tweet-created"
//    )
//    public void consumeTweetCreatedEvent(KafkaTweetCreatedModel kafkaTweetCreatedModel) {
//        System.out.println("Received Tweet created Event- Tweet id : " + kafkaTweetCreatedModel.getTweetId()+ " User id: "+kafkaTweetCreatedModel.getUserId());
//    }
//}
