package com.example.demo.dto;

import com.example.demo.model.enums.Role;

public record RegisterRequest(
        String email,
        String password,
        Role role
) {
}
