package com.klu.controller;

import com.klu.service.AuthService;
import com.klu.service.OtpService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    private final AuthService service;
    private final OtpService otpService;

    // ✅ Constructor Injection
    public AuthController(AuthService service, OtpService otpService) {
        this.service = service;
        this.otpService = otpService;
    }

    // 🔐 REGISTER (only after OTP verified)
    @PostMapping("/register")
    public String register(@RequestBody Map<String, String> request) {

        String username = request.get("username");
        String email = request.get("email");
        String password = request.get("password");

        return service.register(username, email, password);
    }

    // 🔐 LOGIN
    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> request) {

        String email = request.get("email");
        String password = request.get("password");

        return service.login(email, password);
    }

    // =========================
    // 📧 SIGNUP OTP FLOW
    // =========================

    // 📩 SEND OTP for signup
    @PostMapping("/signup/send-otp")
    public String sendSignupOtp(@RequestBody Map<String, String> request) {

        String email = request.get("email");

        return otpService.sendSignupOtp(email);
    }

    // ✅ VERIFY OTP for signup
    @PostMapping("/signup/verify-otp")
    public boolean verifySignupOtp(@RequestBody Map<String, String> request) {

        String email = request.get("email");
        String otp = request.get("otp");

        return otpService.verifySignupOtp(email, otp);
    }

    // =========================
    // 📧 FORGOT PASSWORD FLOW
    // =========================

    // 📩 SEND OTP
    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestBody Map<String, String> request) {

        String email = request.get("email");

        return service.sendOtp(email);
    }

    // ✅ VERIFY OTP
    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestBody Map<String, String> request) {

        String email = request.get("email");
        String otp = request.get("otp");

        return service.verifyOtp(email, otp);
    }

    // 🔑 RESET PASSWORD
    @PostMapping("/reset-password")
    public String resetPassword(@RequestBody Map<String, String> request) {

        String email = request.get("email");
        String otp = request.get("otp");
        String newPassword = request.get("newPassword");

        return service.resetPassword(email, otp, newPassword);
    }
}