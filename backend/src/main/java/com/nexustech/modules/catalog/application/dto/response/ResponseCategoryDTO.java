package com.nexustech.modules.catalog.application.dto.response;

import com.nexustech.modules.catalog.domain.enums.CategoryStatusEnum;

public record ResponseCategoryDTO(
        Long id,
        String name,
        Long parentId,
        String parentName,
        CategoryStatusEnum status) {
}
