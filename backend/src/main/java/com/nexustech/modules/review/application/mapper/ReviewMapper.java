package com.nexustech.modules.review.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.nexustech.modules.review.application.dto.response.ResponseReviewDTO;
import com.nexustech.modules.review.domain.model.Review;

@Mapper(componentModel = "spring")
public interface ReviewMapper {

    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "product.name")
    @Mapping(target = "orderItemId", source = "orderItem.id")
    @Mapping(target = "moderatedByAccountId", source = "moderatedByAccount.id")
    ResponseReviewDTO toResponseReviewDTO(Review review);
}
