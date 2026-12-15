package com.nexustech.modules.auth.application.dto.response;

public record ResponseVerifyOTP(
        Boolean isTrue,
        String message) {

}
