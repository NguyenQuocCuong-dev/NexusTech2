package com.nexustech.modules.auth.application.service;

import java.time.Duration;
import java.util.Random;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

// import com.nexustech.modules.auth.application.dto.response.ResponseSendEmailOPT;
import com.nexustech.modules.auth.application.dto.response.ResponseVerifyOTP;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailVerificationService {

    private final JavaMailSender mailSender;
    private final StringRedisTemplate redisTemplate;

    @Async
    public void sendOtp(String email) {
        String otp = String.format("%06d", new Random().nextInt(999999));

        redisTemplate.opsForValue().set("OTP:" + email, otp, Duration.ofMinutes(5));

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Mã xác thực đăng ký tài khoản");
        message.setText("Mã OTP của bạn là: " + otp + ". Hiệu lực trong 5 phút.");

        mailSender.send(message);
    }

    public ResponseVerifyOTP verifyOtp(String email, String inputOtp) {
        String savedOtp = redisTemplate.opsForValue().get("OTP:" + email);
        if (savedOtp != null && savedOtp.equals(inputOtp)) {
            redisTemplate.delete("OTP:" + email);
            return new ResponseVerifyOTP(true, "Xác thực thành công!");
        }
        return new ResponseVerifyOTP(false, "Xác thực thất bại!");
    }
}