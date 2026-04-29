package com.klu.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.klu.entity.PasswordResetOtp;
import com.klu.entity.SignupOtp;
import com.klu.entity.User;
import com.klu.repository.PasswordResetOtpRepository;
import com.klu.repository.SignupOtpRepository;
import com.klu.repository.UserRepository;
import com.klu.security.JwtUtil;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordResetOtpRepository otpRepository;
    private final SignupOtpRepository signupOtpRepository;
    private final JwtUtil jwtUtil;
    private final EmailService emailService;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // ✅ CONSTRUCTOR
    public AuthService(UserRepository userRepository,
                       PasswordResetOtpRepository otpRepository,
                       SignupOtpRepository signupOtpRepository,
                       JwtUtil jwtUtil,
                       EmailService emailService) {

        this.userRepository = userRepository;
        this.otpRepository = otpRepository;
        this.signupOtpRepository = signupOtpRepository;
        this.jwtUtil = jwtUtil;
        this.emailService = emailService;
    }

    // 🔐 REGISTER (NOW OTP PROTECTED)
    public String register(String username, String email, String password) {

        System.out.println("Email trying: " + email);

        // 🔴 CHECK IF OTP VERIFIED
        Optional<SignupOtp> otpRecord =
                signupOtpRepository.findTopByEmailOrderByIdDesc(email);

        if (otpRecord.isEmpty() || !otpRecord.get().isVerified()) {
            return "Please verify OTP first";
        }

        // 🔴 CHECK EXISTING USER
        Optional<User> existing = userRepository.findByEmail(email);
        if (existing.isPresent()) {
            return "User already exists";
        }

        // 🔴 PASSWORD VALIDATION
        if (password.length() < 6) {
            return "Weak password";
        }

        // ✅ CREATE USER
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(encoder.encode(password));

        userRepository.save(user);

        // ✅ OPTIONAL: CLEAN OTP AFTER SUCCESS
        signupOtpRepository.delete(otpRecord.get());

        return "User registered successfully";
    }

    // 🔐 LOGIN
    public String login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(email);
    }

    // =========================
    // 📧 FORGOT PASSWORD FLOW
    // =========================

    // 🔢 GENERATE OTP
    public String generateOtp() {
        return String.valueOf((int)(Math.random() * 900000) + 100000);
    }

    // 📧 SEND OTP
    @Transactional
    public String sendOtp(String email) {

        otpRepository.deleteByEmail(email);

        String otp = generateOtp();

        PasswordResetOtp entity = new PasswordResetOtp();
        entity.setEmail(email);
        entity.setOtp(otp);
        entity.setVerified(false);
        entity.setCreatedAt(LocalDateTime.now());
        entity.setExpiresAt(LocalDateTime.now().plusMinutes(5));

        otpRepository.save(entity);

        emailService.sendEmail(email, "Password Reset OTP", "Your OTP is: " + otp);

        return "OTP sent successfully";
    }

    // ✅ VERIFY OTP
    public String verifyOtp(String email, String otp) {

        PasswordResetOtp record = otpRepository
                .findByEmailAndOtp(email, otp)
                .orElseThrow(() -> new RuntimeException("Invalid OTP"));

        if (record.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        record.setVerified(true);
        otpRepository.save(record);

        return "OTP verified";
    }

    // 🔑 RESET PASSWORD
    @Transactional
    public String resetPassword(String email, String otp, String newPassword) {

        PasswordResetOtp record = otpRepository
                .findByEmailAndOtp(email, otp)
                .orElseThrow(() -> new RuntimeException("Invalid OTP"));

        if (record.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        if (!record.isVerified()) {
            throw new RuntimeException("OTP not verified");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(encoder.encode(newPassword));
        userRepository.save(user);

        otpRepository.delete(record);

        return "Password reset successful";
    }
}