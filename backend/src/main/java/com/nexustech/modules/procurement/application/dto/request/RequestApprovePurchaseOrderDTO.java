package com.nexustech.modules.procurement.application.dto.request;

import jakarta.validation.constraints.NotNull;

public record RequestApprovePurchaseOrderDTO(
        @NotNull(message = "Approved by account ID is required")
        Long approvedByAccountId) {
}
