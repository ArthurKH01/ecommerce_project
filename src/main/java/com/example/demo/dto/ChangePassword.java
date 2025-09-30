package com.example.demo.dto;

import lombok.Builder;

@Builder
public record ChangePassword(
        String password,
        String confirmPassword
) {
}
