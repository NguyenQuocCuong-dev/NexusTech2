package com.nexustech.modules.auth.presentation.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nexustech.modules.iam.application.dto.request.RequestCreateNewAccountDTO;
import com.nexustech.modules.auth.application.dto.request.RequestLoginDTO;
import com.nexustech.modules.auth.application.dto.request.RequestSendEmailOtpDTO;
import com.nexustech.modules.auth.application.dto.request.RequestVerifyEmail;
import com.nexustech.modules.auth.application.dto.response.ResponseSendEmailOPT;
import com.nexustech.modules.auth.application.service.AuthService;
import com.nexustech.modules.auth.application.service.EmailVerificationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final EmailVerificationService emailVerificationService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody RequestLoginDTO request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RequestCreateNewAccountDTO request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/email-sendOTP")
    private ResponseEntity<?> verifyEmail(@Valid @RequestBody RequestSendEmailOtpDTO request) {
        emailVerificationService.sendOtp(request.email());
        return ResponseEntity.ok().body(new ResponseSendEmailOPT(true, "Đã gửi OTP đến email của bạn!"));

    }

    @PostMapping("/email-verifyOTP")
    private ResponseEntity<?> verifyOTP(@Valid @RequestBody RequestVerifyEmail request) {
        return ResponseEntity.ok().body(emailVerificationService.verifyOtp(request.email(), request.otp()));
    }
    // @PostMapping("/refresh-token")
    // public ResponseEntity<?> refreshToken(@RequestBody RequestRefreshDTO request)
    // {
    // return ResponseEntity.ok(authService.refreshToken(request));
    // }

}
