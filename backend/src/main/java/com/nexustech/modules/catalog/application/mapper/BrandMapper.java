package com.nexustech.modules.catalog.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.nexustech.modules.catalog.application.dto.request.RequestCreateBrandDTO;
import com.nexustech.modules.catalog.application.dto.request.RequestUpdateBrandDTO;
import com.nexustech.modules.catalog.application.dto.response.ResponseBrandDTO;
import com.nexustech.modules.catalog.domain.model.Brand;

@Mapper(componentModel = "spring")
public interface BrandMapper {

    @Mapping(target = "id", ignore = true)
    Brand toBrand(RequestCreateBrandDTO requestDto);

    ResponseBrandDTO toResponseBrandDTO(Brand brand);

    @Mapping(target = "id", ignore = true)
    void updateBrand(@MappingTarget Brand brand, RequestUpdateBrandDTO dto);
}
