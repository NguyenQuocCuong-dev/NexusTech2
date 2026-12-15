package com.nexustech.modules.auth.application.dto.request;

import jakarta.validation.constraints.NotBlank;

public record RequestLoginDTO(
        @NotBlank(message = "Vui lòng nhập Email hoặc Số điện thoại") String identifier,
        @NotBlank(message = "Vui lòng nhập mật khẩu") String password) {
}
