package com.example.orderservice.service;

import com.example.orderservice.dto.OrderDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class OrderPublisher {

    private static final Logger logger = LoggerFactory.getLogger(OrderPublisher.class);

    private final RabbitTemplate rabbitTemplate;

    @Value("${app.rabbitmq.exchange}")
    private String exchangeName;

    public OrderPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendOrder(OrderDTO order) {
        String routingKey = determineRoutingKey(order.getRegion());

        logger.info("ОТПРАВЛЯЮ ЗАКАЗ:");
        logger.info("Регион: {}", order.getRegion());
        logger.info("Routing Key: {}", routingKey);
        logger.info("Ресторан: {}", order.getRestaurant());

        rabbitTemplate.convertAndSend(exchangeName, routingKey, order);

        logger.info("УСПЕШНО ОТПРАВЛЕНО с ключом: {}", routingKey);
    }

    private String determineRoutingKey(String region) {
        String regionLower = region.toLowerCase().trim();

        switch (regionLower) {
            case "almaty":
                return "almaty.orders";
            case "astana":
                return "astana.orders";
            default:
                return "other.orders";
        }
    }
}