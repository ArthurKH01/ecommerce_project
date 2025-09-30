package com.example.demo.dto;

public record UserCreateDto(
        String fullName,
        String email,
        String password,
        String phone
) {
}
