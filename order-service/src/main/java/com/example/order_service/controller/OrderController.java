package com.example.order_service.controller;

import com.example.order_service.service.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    private final KafkaProducerService producerService;

    @PostMapping
    public String createOrder(@RequestBody String order){

        producerService.sendOrderEvent(order);

        return "Order Created and Event Published";
    }
}
