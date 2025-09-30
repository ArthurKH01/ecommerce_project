package com.example.demo.dto;

import java.time.LocalDateTime;

public record CartDto(
        Long id,
        Integer quantity,
        Integer shipping,
        Double addedTimePrice,
        Double totalPrice,
        LocalDateTime createDate,
        LocalDateTime updateDate,
        Long productId,
        Long userId
) {
}
