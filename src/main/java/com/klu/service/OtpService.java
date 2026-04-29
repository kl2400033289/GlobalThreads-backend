package com.klu.service;

import com.klu.entity.SignupOtp;
import com.klu.repository.SignupOtpRepository;
import com.klu.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class OtpService {

    @Autowired
    private SignupOtpRepository signupOtpRepository;
    
    @Autowired
    private EmailService emailService;
   

    public String generateOtp() {
        return String.valueOf((int)(Math.random() * 900000) + 100000);
    }

    // ✅ SEND OTP
    public String sendSignupOtp(String email) {

        String otp = generateOtp();

        SignupOtp entity = new SignupOtp();
        entity.setEmail(email);
        entity.setOtp(otp);
        entity.setExpiresAt(LocalDateTime.now().plusMinutes(5));
        entity.setVerified(false);

        signupOtpRepository.save(entity);

        emailService.sendEmail(
        	    email,
        	    "Signup OTP",
        	    "Your signup OTP is: " + otp
        	);

        return otp;
    }

    // ✅ VERIFY OTP
    public boolean verifySignupOtp(String email, String otp) {

        Optional<SignupOtp> record =
                signupOtpRepository.findTopByEmailOrderByIdDesc(email);

        if (record.isPresent()) {
            SignupOtp data = record.get();

            if (data.getOtp().equals(otp) &&
                data.getExpiresAt().isAfter(LocalDateTime.now())) {

                data.setVerified(true);
                signupOtpRepository.save(data);
                return true;
            }
        }
        return false;
    }
}