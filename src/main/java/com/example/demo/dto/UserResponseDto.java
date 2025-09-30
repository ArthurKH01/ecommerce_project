package com.example.demo.dto;

import com.example.demo.model.enums.Role;

import java.time.LocalDateTime;

public record UserResponseDto(
        Long id,
        String fullName,
        String email,
        String phone,
        AddressDto addressDto
) {
}
