package com.example.demo.dto.event;

import com.example.demo.model.enums.OrderStatus;
import lombok.Builder;

import java.time.LocalDateTime;
@Builder
public record OrderEvent(
        Long orderId,
        String userEmail,
        OrderStatus orderStatus,
        Double totalAmount,
        LocalDateTime eventTime
) {
}
