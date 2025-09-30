package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.model.ResetPassword;
import com.example.demo.model.User;
import com.example.demo.repository.ResetPasswordRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Date;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ResetPasswordService {

    static final long OTP_EXPIRATION_TIME_MILLIS = 1000 * 60 * 15;
    static final int OTP_LENGTH = 6;

    final UserRepository userRepository;
    final ResetPasswordRepository resetPasswordRepository;
    final EmailService emailService;
    final PasswordEncoder passwordEncoder;

    @Transactional
    public void verifyEmail(VerifyEmailRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new UsernameNotFoundException("Please provide a valid email"));

        resetPasswordRepository.findByUserId(user.getId())
                .ifPresent(resetPassword -> {
                    resetPasswordRepository.deleteById(resetPassword.getResetPasswordId());
                });

        String otp = otpGenerator();

        MailBody mailBody = MailBody.builder()
                .to(request.email())
                .text("This is the OTP for your Forgot Password request: " + otp)
                .subject("OTP for forgot Password request")
                .build();

        ResetPassword resetPassword = ResetPassword.builder()
                .otp(otp)
                .expirationTime(new Date(System.currentTimeMillis() + OTP_EXPIRATION_TIME_MILLIS))
                .user(user)
                .build();

        emailService.sendSimpleMessage(mailBody);
        resetPasswordRepository.save(resetPassword);
    }

    @Transactional
    public void verifyOtp(VerifyOtpRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new UsernameNotFoundException("Please provide a valid email"));

        ResetPassword resetPassword = resetPasswordRepository.findByOtpAndUser(request.otp(), user)
                .orElseThrow(() -> new RuntimeException("Invalid OTP for email: " + request.email()));

        if (resetPassword.getExpirationTime().before(Date.from(Instant.now()))) {
            resetPasswordRepository.deleteById(resetPassword.getResetPasswordId());
            throw new RuntimeException("OTP has expired!");
        }
    }

    @Transactional
    public void changePassword(ChangePassword changePassword, String email) {
        if (!changePassword.password().equals(changePassword.confirmPassword())) {
            throw new RuntimeException("Please enter the password again!");
        }
        if ((changePassword.password().length() < 6)) {
            throw new RuntimeException("Password must be at least 6 characters long");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
        if (passwordEncoder.matches(changePassword.password(), user.getPassword())) {
            throw new RuntimeException("The new password cannot be the same as the current password!");
        }
        String encodedPassword = passwordEncoder.encode(changePassword.password());
        user.setPassword(encodedPassword);
        userRepository.save(user);

        resetPasswordRepository.findByUserId(user.getId())
                .ifPresent(resetPassword -> {
                    resetPasswordRepository.deleteById(resetPassword.getResetPasswordId());
                });
    }

    @Transactional(readOnly = true)
    public boolean isValidOtp(String otp) {
        if (otp.length() != OTP_LENGTH) {
            return false;
        }
        Optional<ResetPassword> resetPasswordOtp = resetPasswordRepository.findByOtp(otp);
        if (resetPasswordOtp.isEmpty()) {
            return false;
        }
        ResetPassword resetPassword = resetPasswordOtp.get();
        boolean isValid = resetPassword.getExpirationTime().after(new Date());
        if (!isValid) {
            resetPasswordRepository.deleteById(resetPassword.getResetPasswordId());
        }
        return isValid;
    }

    private String otpGenerator() {
        SecureRandom random = new SecureRandom();
        StringBuilder otp = new StringBuilder(OTP_LENGTH);
        for (int i = 0; i < OTP_LENGTH; i++) {
            otp.append(random.nextInt(10));
        }
        return otp.toString();
    }
}
