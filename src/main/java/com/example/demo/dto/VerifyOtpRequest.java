package com.example.demo.dto;

public record VerifyOtpRequest(
        String email,
        String otp
) {
}
