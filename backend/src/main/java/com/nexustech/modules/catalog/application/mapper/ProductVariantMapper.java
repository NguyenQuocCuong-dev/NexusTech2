package com.nexustech.modules.catalog.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.nexustech.modules.catalog.application.dto.request.RequestCreateProductVariantDTO;
import com.nexustech.modules.catalog.application.dto.request.RequestUpdateProductVariantDTO;
import com.nexustech.modules.catalog.application.dto.response.ResponseProductVariantDTO;
import com.nexustech.modules.catalog.domain.model.ProductVariant;

@Mapper(componentModel = "spring")
public interface ProductVariantMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "product", ignore = true)
    @Mapping(target = "status", ignore = true)
    ProductVariant toProductVariant(RequestCreateProductVariantDTO requestDto);

    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "product.name")
    ResponseProductVariantDTO toResponseProductVariantDTO(ProductVariant variant);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "product", ignore = true)
    @Mapping(target = "status", ignore = true)
    void updateProductVariant(@MappingTarget ProductVariant variant, RequestUpdateProductVariantDTO dto);
}
