package com.example.conversation.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class SmsConsumer {

    @KafkaListener(topics = "sms-staging-topic", groupId = "sms-group")
    public void consume(String message) {
        System.out.println("fire Received: " + message);
    }
}