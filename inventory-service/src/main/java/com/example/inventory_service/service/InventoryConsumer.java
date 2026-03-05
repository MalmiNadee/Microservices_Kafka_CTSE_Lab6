package com.example.inventory_service.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class InventoryConsumer {
    @KafkaListener(topics = "order-topic",
            groupId = "inventory-group")
    public void consume(String message){

        System.out.println("Inventory Service Received → " + message);
        System.out.println("Inventory Updated Successfully");
    }
}
