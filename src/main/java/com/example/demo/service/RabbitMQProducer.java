package com.example.demo.service;

import com.example.demo.dto.event.EmailEvent;
import com.example.demo.dto.event.OrderEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RabbitMQProducer {
    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.order.key}")
    private String orderRoutingKey;

    @Value("${rabbitmq.routing.email.key}")
    private String emailRoutingKey;

    public void sendOrderEvent(OrderEvent orderEvent) {
        log.info("Sending order event: {}", orderEvent);
        rabbitTemplate.convertAndSend(exchange, orderRoutingKey, orderEvent);
    }

    public void sendEmailEvent(EmailEvent emailEvent) {
        log.info("Sending email event: {}", emailEvent);
        rabbitTemplate.convertAndSend(exchange, emailRoutingKey, emailEvent);
    }
}
