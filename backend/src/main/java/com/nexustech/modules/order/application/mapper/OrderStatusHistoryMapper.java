package com.nexustech.modules.order.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.nexustech.modules.order.application.dto.response.ResponseOrderStatusHistoryDTO;
import com.nexustech.modules.order.domain.model.OrderStatusHistory;

@Mapper(componentModel = "spring")
public interface OrderStatusHistoryMapper {

    @Mapping(target = "orderId", source = "order.id")
    @Mapping(target = "changedByAccountId", source = "changedByAccount.id")
    ResponseOrderStatusHistoryDTO toResponseOrderStatusHistoryDTO(OrderStatusHistory history);
}
