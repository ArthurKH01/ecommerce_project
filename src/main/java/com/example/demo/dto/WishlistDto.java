package com.example.demo.dto;

import java.time.LocalDateTime;

public record WishlistDto(
        Long id,
        Integer quantity,
        Double totalPrice,
        LocalDateTime createDate,
        LocalDateTime updateDate,
        Long productId,
        Long userId
) {
}
