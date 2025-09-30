package com.example.demo.dto;

import com.example.demo.model.enums.TokenType;

public record TokenDto(
        Long id,
        String token,
        TokenType tokenType,
        boolean revoked,
        boolean expired,
        Long userId
) {
}
