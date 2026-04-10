package org.example.consumer;

import org.example.config.RabbitMQConfig;
import org.example.dto.Order;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void receiveOrder(Order order) {
        System.out.println("Message received: " + order.getOrderId());
        System.out.println("Processing order for product: " + order.getProduct());
    }
}