package com.nexustech.modules.order.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.nexustech.modules.order.application.dto.request.RequestCreateOrderItemDTO;
import com.nexustech.modules.order.application.dto.request.RequestUpdateOrderItemDTO;
import com.nexustech.modules.order.application.dto.response.ResponseOrderItemDTO;
import com.nexustech.modules.order.domain.model.OrderItem;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "order", ignore = true)
    @Mapping(target = "productVariant", ignore = true)
    OrderItem toOrderItem(RequestCreateOrderItemDTO requestDto);

    @Mapping(target = "orderId", source = "order.id")
    @Mapping(target = "productVariantId", source = "productVariant.id")
    @Mapping(target = "productVariantSku", source = "productVariant.sku")
    ResponseOrderItemDTO toResponseOrderItemDTO(OrderItem orderItem);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "order", ignore = true)
    @Mapping(target = "productVariant", ignore = true)
    void updateOrderItem(@MappingTarget OrderItem orderItem, RequestUpdateOrderItemDTO dto);
}
