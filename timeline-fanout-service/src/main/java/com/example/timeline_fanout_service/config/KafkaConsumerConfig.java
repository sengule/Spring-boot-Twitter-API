package com.example.timeline_fanout_service.config;

import com.example.timeline_fanout_service.kafka.model.KafkaTweetCreatedModel;
import com.example.timeline_fanout_service.kafka.model.KafkaTweetDeletedModel;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import java.util.HashMap;
import java.util.Map;

@EnableKafka
@Configuration
public class KafkaConsumerConfig {

//    private Map<String, Object> consumerConfigs() {
//        Map<String, Object> props = new HashMap<>();
//        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
//        props.put(ConsumerConfig.GROUP_ID_CONFIG, "group_id");
//        props.put(JsonDeserializer.TRUSTED_PACKAGES, "*");
//        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, KafkaTweetCreatedModel.class.getName());
//        props.put(JsonDeserializer.USE_TYPE_INFO_HEADERS, false);
//        return props;
//    }

    @Bean
    public ConsumerFactory<String, KafkaTweetCreatedModel> tweetCreatedConsumerFactory() {
        Map<String, Object> configProps = new HashMap<>();
        JsonDeserializer<KafkaTweetCreatedModel> jsonDeserializer = new JsonDeserializer<>(KafkaTweetCreatedModel.class);
//        jsonDeserializer.addTrustedPackages("com.example.timeline_fanout_service.kafka.model");
//        jsonDeserializer.setRemoveTypeHeaders(true);
//        jsonDeserializer.setUseTypeMapperForKey(false);

        configProps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        configProps.put(ConsumerConfig.GROUP_ID_CONFIG, "group_id");
        configProps.put(JsonDeserializer.VALUE_DEFAULT_TYPE, KafkaTweetCreatedModel.class.getName());
        return new DefaultKafkaConsumerFactory<>(configProps, new StringDeserializer(), jsonDeserializer);
    }

    @Bean
    public ConsumerFactory<String, KafkaTweetDeletedModel> tweetDeletedConsumerFactory() {
        Map<String, Object> configProps = new HashMap<>();
        JsonDeserializer<KafkaTweetDeletedModel> jsonDeserializer = new JsonDeserializer<>(KafkaTweetDeletedModel.class);
//        jsonDeserializer.addTrustedPackages("com.example.timeline_fanout_service.kafka.model");
//        jsonDeserializer.setRemoveTypeHeaders(true);
//        jsonDeserializer.setUseTypeMapperForKey(false);

        configProps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        configProps.put(ConsumerConfig.GROUP_ID_CONFIG, "group_id");
        configProps.put(JsonDeserializer.VALUE_DEFAULT_TYPE, KafkaTweetDeletedModel.class.getName());
        return new DefaultKafkaConsumerFactory<>(configProps, new StringDeserializer(), jsonDeserializer);
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, KafkaTweetCreatedModel> kafkaTweetCreatedListenerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, KafkaTweetCreatedModel> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(
                tweetCreatedConsumerFactory()
        );
        return factory;
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, KafkaTweetDeletedModel> kafkaTweetDeletedListenerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, KafkaTweetDeletedModel> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(
                tweetDeletedConsumerFactory()
        );
        return factory;
    }
}

//
//    @Bean
//    public ConsumerFactory<String, KafkaTweetCreatedModel> TweetCreatedModelConsumerFactory() {
//        Map<String, Object> configProps = new HashMap<>();
//        JsonDeserializer<KafkaTweetCreatedModel> jsonDeserializer = new JsonDeserializer<>(KafkaTweetCreatedModel.class);
//        jsonDeserializer.addTrustedPackages("*");
//        configProps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
//        configProps.put(ConsumerConfig.GROUP_ID_CONFIG, "group_id");
//        return new DefaultKafkaConsumerFactory<>(configProps, new StringDeserializer(), jsonDeserializer);
//    }
//
//    @Bean
//    public ConcurrentKafkaListenerContainerFactory<String, KafkaTweetCreatedModel> kafkaListenerContainerFactory() {
//        ConcurrentKafkaListenerContainerFactory<String, KafkaTweetCreatedModel> factory = new ConcurrentKafkaListenerContainerFactory<>();
//        factory.setConsumerFactory(TweetCreatedModelConsumerFactory());
//        return factory;
//    }