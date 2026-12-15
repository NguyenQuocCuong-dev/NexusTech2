package com.nexustech.modules.catalog.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.nexustech.modules.catalog.application.dto.request.RequestCreateCategoryDTO;
import com.nexustech.modules.catalog.application.dto.request.RequestUpdateCategoryDTO;
import com.nexustech.modules.catalog.application.dto.response.ResponseCategoryDTO;
import com.nexustech.modules.catalog.domain.model.Category;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "parent", ignore = true)
    @Mapping(target = "status", ignore = true)
    Category toCategory(RequestCreateCategoryDTO requestDto);

    @Mapping(target = "parentId", source = "parent.id")
    @Mapping(target = "parentName", source = "parent.name")
    ResponseCategoryDTO toResponseCategoryDTO(Category category);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "parent", ignore = true)
    @Mapping(target = "status", ignore = true)
    void updateCategory(@MappingTarget Category category, RequestUpdateCategoryDTO dto);
}
