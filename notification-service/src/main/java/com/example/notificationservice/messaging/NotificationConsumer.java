
package com.example.notificationservice.messaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    @RabbitListener(queues = "notification.queue")
    public void receiveMessage(String message) {

        System.out.println("Message Received: " + message);

    }
}
