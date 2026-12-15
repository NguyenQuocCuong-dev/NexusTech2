package com.nexustech.modules.procurement.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.nexustech.modules.procurement.application.dto.request.RequestCreatePurchaseOrderItemDTO;
import com.nexustech.modules.procurement.application.dto.request.RequestUpdatePurchaseOrderItemDTO;
import com.nexustech.modules.procurement.application.dto.response.ResponsePurchaseOrderItemDTO;
import com.nexustech.modules.procurement.domain.model.PurchaseOrderItem;

@Mapper(componentModel = "spring")
public interface PurchaseOrderItemMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "purchaseOrder", ignore = true)
    @Mapping(target = "productVariant", ignore = true)
    PurchaseOrderItem toPurchaseOrderItem(RequestCreatePurchaseOrderItemDTO requestDto);

    @Mapping(target = "purchaseOrderId", source = "purchaseOrder.id")
    @Mapping(target = "productVariantId", source = "productVariant.id")
    @Mapping(target = "productVariantSku", source = "productVariant.sku")
    ResponsePurchaseOrderItemDTO toResponsePurchaseOrderItemDTO(PurchaseOrderItem item);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "purchaseOrder", ignore = true)
    @Mapping(target = "productVariant", ignore = true)
    void updatePurchaseOrderItem(@MappingTarget PurchaseOrderItem item, RequestUpdatePurchaseOrderItemDTO dto);
}
