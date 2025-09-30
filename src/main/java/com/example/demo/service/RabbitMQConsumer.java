package com.example.demo.service;

import com.example.demo.dto.event.EmailEvent;
import com.example.demo.dto.event.OrderEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RabbitMQConsumer {
    private final EmailService emailService;

    @RabbitListener(queues = "${rabbitmq.queue.order.name}")
    public void consumeOrderEvent(OrderEvent orderEvent) {
        log.info("Received order event: {}", orderEvent);
        processOrderEvent(orderEvent);
    }

    @RabbitListener(queues = "${rabbitmq.queue.email.name}")
    public void consumeEmailEvent(EmailEvent emailEvent) {
        log.info("Received email event: {}", emailEvent);

        emailService.sendSimpleMessage(
                com.example.demo.dto.MailBody.builder()
                        .to(emailEvent.to())
                        .subject(emailEvent.subject())
                        .text(emailEvent.content())
                        .build()
        );
    }

    private void processOrderEvent(OrderEvent orderEvent) {
        log.info("Processing order event for order: {}", orderEvent.orderId());

        if (orderEvent.orderStatus().toString().contains("FAILED") ||
                orderEvent.orderStatus().toString().contains("CANCELED")) {

            EmailEvent.builder()
                    .to("admin@example.com")
                    .subject("Order Issue - Order ID: " + orderEvent.orderId())
                    .content("Order with ID " + orderEvent.orderId() + " has status: " + orderEvent.orderStatus())
                    .build();
        }
    }
}
