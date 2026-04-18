package com.example.kafka.kafkaConsumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "order-topic", groupId = "group1")

    public void consume(String message) {
        System.out.println("Order received: " + message);
    }
}