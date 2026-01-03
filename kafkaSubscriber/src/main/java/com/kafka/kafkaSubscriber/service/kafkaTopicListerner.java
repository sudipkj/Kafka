package com.kafka.kafkaSubscriber.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class kafkaTopicListerner {

    @KafkaListener(topics = "my_topic", groupId = "my_group")
    public void listenTopic(String message) {
        System.out.println("------------------- "+ message);
    }
}
