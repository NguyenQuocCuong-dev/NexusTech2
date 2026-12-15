package com.nexustech.modules.system.application.dto.request;

public record RequestUpdateSystemConfigDTO(
        String configValue,

        Long updatedByAccountId) {
}
