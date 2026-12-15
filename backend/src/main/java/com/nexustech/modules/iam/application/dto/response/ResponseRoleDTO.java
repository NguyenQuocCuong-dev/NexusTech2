package com.nexustech.modules.iam.application.dto.response;

import java.time.LocalDateTime;

import com.nexustech.modules.iam.domain.enums.RoleStatusEnum;

public record ResponseRoleDTO(
        Long id,
        String name,
        String description,
        boolean systemProtected,
        RoleStatusEnum status,
        LocalDateTime createdAt) {
}
