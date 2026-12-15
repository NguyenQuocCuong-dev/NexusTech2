package com.nexustech.modules.procurement.application.dto.request;

import jakarta.validation.constraints.NotNull;

public record RequestConfirmGoodsReceiptDTO(
        @NotNull(message = "Confirmed by account ID is required")
        Long confirmedByAccountId) {
}
