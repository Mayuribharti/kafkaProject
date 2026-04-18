package com.example.kafka.kafkaProdcucerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Value("${kafka.topic.name}")
    private String topic;

    public void sendMessage(String message){
        System.out.println("Sending messsage :"+message);
        kafkaTemplate.send(topic,message);
    }

}
