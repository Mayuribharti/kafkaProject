package com.example.kafka;


import com.example.kafka.kafkaProdcucerService.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private KafkaProducerService producerService;

    @PostMapping
    public String createOrder(@RequestBody Order order){
        producerService.sendMessage(order.getProductName());
        return "Order sent to kafka";
    }

}
