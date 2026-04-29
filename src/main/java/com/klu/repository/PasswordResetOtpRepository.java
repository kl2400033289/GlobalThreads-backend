package com.klu.repository;

import com.klu.entity.PasswordResetOtp;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PasswordResetOtpRepository extends JpaRepository<PasswordResetOtp, Long> {

    Optional<PasswordResetOtp> findByEmailAndOtp(String email, String otp);

    Optional<PasswordResetOtp> findByEmail(String email);
    Optional<PasswordResetOtp> findTopByEmailOrderByCreatedAtDesc(String email);
    void deleteByEmail(String email); // ✅ for cleanup
}