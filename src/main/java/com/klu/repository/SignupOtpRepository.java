package com.klu.repository;

import com.klu.entity.SignupOtp;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SignupOtpRepository extends JpaRepository<SignupOtp, Long> {

    Optional<SignupOtp> findTopByEmailOrderByIdDesc(String email);
}