package com.example.demo.dto;

import java.time.LocalDateTime;

public record RecentlyViewedProductsDto(
        Long id,
        LocalDateTime viewedAt,
        LocalDateTime updateDate,
        Long productId,
        Long userId
) {
}
