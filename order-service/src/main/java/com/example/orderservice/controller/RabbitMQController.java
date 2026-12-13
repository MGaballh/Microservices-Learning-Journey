package com.example.orderservice.controller;

import lombok.RequiredArgsConstructor;
import com.example.orderservice.messaging.OrderProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequiredArgsConstructor
@RequestMapping("rabbitmq")
public class RabbitMQController {

    private final OrderProducer orderProducer;

    @PostMapping("/send-message")
    public String sendMessage(@RequestParam String message) {

        orderProducer.sendOrderMessage(message);
        return "Message sent successfully!";
    }

}
