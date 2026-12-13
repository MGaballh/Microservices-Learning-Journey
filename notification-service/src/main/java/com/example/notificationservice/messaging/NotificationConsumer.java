package com.example.notificationservice.messaging;

import com.rabbitmq.client.Channel;
import org.springframework.amqp.core.Message;
import org.springframework.stereotype.Service;
import org.springframework.amqp.rabbit.annotation.RabbitListener;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
public class NotificationConsumer {

    @RabbitListener(queues = "notification.queue")
    public void receiveMessage(Message message, Channel channel)
            throws IOException {

        long deliveryTag =
                message.getMessageProperties().getDeliveryTag();

        String body = new String(
                message.getBody(),
                StandardCharsets.UTF_8
        );

        try {
            System.out.println("Message Received: " + body);
            if (body.contains("fail")) {
                throw new RuntimeException("Simulated processing failure");
            }
            channel.basicAck(deliveryTag, false);

        } catch (Exception e) {
            System.err.println("Message processing failed: " + e.getMessage());

            channel.basicNack(deliveryTag, false, true);
        }
    }
}
