package com.example.demo.repository;

import com.example.demo.model.ResetPassword;
import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ResetPasswordRepository extends JpaRepository<ResetPassword,Long> {
    Optional<ResetPassword> findByOtpAndUser(String otp, User user);

    Optional<ResetPassword> findByUserId(Long userId);

    Optional<ResetPassword> findByOtp(String otp);

    void deleteByUserId(Long userId);
}
