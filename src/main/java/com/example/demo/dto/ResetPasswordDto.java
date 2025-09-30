package com.example.demo.dto;

import java.util.Date;

public record ResetPasswordDto(
        Long resetPasswordId,
        String otp,
        Date expirationTime,
        Long userId
) {
}
