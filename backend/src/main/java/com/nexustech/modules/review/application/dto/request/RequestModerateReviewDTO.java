package com.nexustech.modules.review.application.dto.request;

import com.nexustech.modules.review.domain.enums.ReviewStatusEnum;

import jakarta.validation.constraints.NotNull;

public record RequestModerateReviewDTO(
        @NotNull(message = "Moderated by account ID is required")
        Long moderatedByAccountId,

        @NotNull(message = "Review status is required")
        ReviewStatusEnum status) {
}
