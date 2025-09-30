package com.example.demo.dto;

import com.example.demo.model.enums.Gender;

import java.util.List;

public record ProductDto(
        Long id,
        String productName,
        String size,
        String color,
        String picture,
        Gender gender,
        List<CategoryDto> categories,
        Double currentPrice
) {
}
