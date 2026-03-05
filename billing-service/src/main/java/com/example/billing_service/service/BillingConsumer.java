package com.example.billing_service.service;

import org.springframework.stereotype.Service;
import org.springframework.kafka.annotation.KafkaListener;

@Service
public class BillingConsumer {
    @KafkaListener(
            topics = "order-topic",
            groupId = "billing-group")
    public void consume(String message){

        System.out.println("Billing Service Processing → " + message);
        System.out.println("Invoice Generated");
    }
}
