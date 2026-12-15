package com.nexustech.modules.order.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.nexustech.modules.order.application.dto.response.ResponseOrderDTO;
import com.nexustech.modules.order.domain.model.Order;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "accountId", source = "account.id")
    @Mapping(target = "createdByAccountId", source = "createdByAccount.id")
    @Mapping(target = "storeId", source = "store.id")
    @Mapping(target = "storeName", source = "store.name")
    ResponseOrderDTO toResponseOrderDTO(Order order);
}
