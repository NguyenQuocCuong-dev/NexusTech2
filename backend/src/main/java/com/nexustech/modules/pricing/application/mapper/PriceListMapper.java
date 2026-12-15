package com.nexustech.modules.pricing.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.nexustech.modules.pricing.application.dto.request.RequestCreatePriceListDTO;
import com.nexustech.modules.pricing.application.dto.request.RequestUpdatePriceListDTO;
import com.nexustech.modules.pricing.application.dto.response.ResponsePriceListDTO;
import com.nexustech.modules.pricing.domain.model.PriceList;

@Mapper(componentModel = "spring")
public interface PriceListMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proposedByAccount", ignore = true)
    @Mapping(target = "approvedByAccount", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "approvedAt", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    PriceList toPriceList(RequestCreatePriceListDTO requestDto);

    @Mapping(target = "proposedByAccountId", source = "proposedByAccount.id")
    @Mapping(target = "approvedByAccountId", source = "approvedByAccount.id")
    ResponsePriceListDTO toResponsePriceListDTO(PriceList priceList);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "proposedByAccount", ignore = true)
    @Mapping(target = "approvedByAccount", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "approvedAt", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updatePriceList(@MappingTarget PriceList priceList, RequestUpdatePriceListDTO dto);
}
