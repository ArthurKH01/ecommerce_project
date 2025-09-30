package com.example.demo.controller;

import com.example.demo.dto.ChangePassword;
import com.example.demo.dto.VerifyEmailRequest;
import com.example.demo.dto.VerifyOtpRequest;
import com.example.demo.service.ResetPasswordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth/password")
@RequiredArgsConstructor
public class ResetPasswordController {
    final ResetPasswordService resetPasswordService;

    @PostMapping("/forgot")
    public ResponseEntity<Void> forgot(
            @Valid @RequestBody VerifyEmailRequest request
    ) {
        resetPasswordService.verifyEmail(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<Void> verifyOtp(
            @Valid @RequestBody VerifyOtpRequest request
    ) {
        resetPasswordService.verifyOtp(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/reset")
    public ResponseEntity<Void> resetPassword(
            @Valid @RequestBody ChangePassword request,
            @RequestParam String email
    ) {
        resetPasswordService.changePassword(request, email);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/check-otp")
    public ResponseEntity<Boolean> checkOtpValidity(
            @RequestParam String otp
    ) {
        boolean isValid = resetPasswordService.isValidOtp(otp);
        return ResponseEntity.ok(isValid);
    }

    @PostMapping("/resend-otp")
    public ResponseEntity<Void> resendOtp(
            @Valid @RequestBody VerifyEmailRequest request
    ) {
        resetPasswordService.verifyEmail(request);
        return ResponseEntity.ok().build();
    }
}
