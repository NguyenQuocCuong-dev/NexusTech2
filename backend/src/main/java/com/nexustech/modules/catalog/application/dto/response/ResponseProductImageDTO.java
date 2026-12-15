package com.nexustech.modules.catalog.application.dto.response;

public record ResponseProductImageDTO(
        Long id,
        Long productId,
        String url,
        Integer sortOrder) {
}
