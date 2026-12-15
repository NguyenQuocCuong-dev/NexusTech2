package com.nexustech.modules.iam.application.dto.response;

public record ResponseCreateNewAccountDTO(
        Long id,
        String userName,
        String email,
        String phone) {
}
