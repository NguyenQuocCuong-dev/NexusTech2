package com.nexustech.modules.auth.application.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RequestSendEmailOtpDTO(
        @NotBlank @Email String email) {
}