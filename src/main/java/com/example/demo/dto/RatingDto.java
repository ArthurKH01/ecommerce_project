package com.example.demo.dto;

import java.time.LocalDateTime;

public record RatingDto(
        Long id,
        Long rating,
        LocalDateTime createDate,
        LocalDateTime updateDate,
        Long productId,
        Long userId
) {
}
