package com.nexustech.modules.iam.application.dto.response;

import java.util.List;

import com.nexustech.modules.iam.domain.enums.AccountStatusEnum;

public record ResponseGetAccountInfoDTO(
                Long id,
                String userName,
                AccountStatusEnum status,
                String email,
                String phone,
                List<String> roles) {
}
