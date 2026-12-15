package com.nexustech.modules.order.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.nexustech.modules.order.application.dto.response.ResponsePaymentDTO;
import com.nexustech.modules.order.domain.model.Payment;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    @Mapping(target = "orderId", source = "order.id")
    @Mapping(target = "recordedByAccountId", source = "recordedByAccount.id")
    ResponsePaymentDTO toResponsePaymentDTO(Payment payment);
}
