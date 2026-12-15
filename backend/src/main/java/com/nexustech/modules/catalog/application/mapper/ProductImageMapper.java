package com.nexustech.modules.catalog.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.nexustech.modules.catalog.application.dto.request.RequestCreateProductImageDTO;
import com.nexustech.modules.catalog.application.dto.request.RequestUpdateProductImageDTO;
import com.nexustech.modules.catalog.application.dto.response.ResponseProductImageDTO;
import com.nexustech.modules.catalog.domain.model.ProductImage;

@Mapper(componentModel = "spring")
public interface ProductImageMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "product", ignore = true)
    @Mapping(target = "sortOrder", ignore = true)
    ProductImage toProductImage(RequestCreateProductImageDTO requestDto);

    @Mapping(target = "productId", source = "product.id")
    ResponseProductImageDTO toResponseProductImageDTO(ProductImage productImage);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "product", ignore = true)
    @Mapping(target = "sortOrder", ignore = true)
    void updateProductImage(@MappingTarget ProductImage productImage, RequestUpdateProductImageDTO dto);
}
