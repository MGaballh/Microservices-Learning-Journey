package com.example.orderservice.messaging;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

@Service
@RequiredArgsConstructor
public class OrderProducer {

    private final RabbitTemplate rabbitTemplate;

    public void sendOrderMessage(String message) {

        rabbitTemplate.convertAndSend(
                "order.exchange",
                "order.created",
                message
        );
    }
}
