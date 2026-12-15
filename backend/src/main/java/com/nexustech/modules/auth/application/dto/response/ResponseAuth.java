package com.nexustech.modules.auth.application.dto.response;

import com.nexustech.modules.iam.application.dto.response.ResponseGetAccountInfoDTO;

public record ResponseAuth(
        String accessToken,
        String tokenType,
        long expiresInMs,
        ResponseGetAccountInfoDTO account) {
}