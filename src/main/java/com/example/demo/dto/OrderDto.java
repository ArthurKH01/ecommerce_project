package com.example.demo.dto;

import com.example.demo.model.enums.OrderStatus;
import com.example.demo.model.enums.PaymentMethod;

import java.time.LocalDateTime;
import java.util.Date;

public record OrderDto(
        Long id,
        Integer orderNumber,
        Integer quantity,
        LocalDateTime orderDate,
        Date deliveryDate,
        Double totalPrice,
        OrderStatus orderStatus,
        PaymentMethod paymentMethod,
        LocalDateTime updateDate,
        Long productId,
        Long userId
) {
}
