package com.nexustech.modules.iam.application.dto.response;

import java.time.LocalDateTime;

public record ResponsePermissionDTO(
        Long id,
        String permissionKey,
        String domain,
        String description,
        boolean deprecated,
        LocalDateTime createdAt) {
}
