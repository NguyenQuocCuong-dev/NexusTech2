package com.nexustech.modules.store.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.nexustech.modules.store.application.dto.request.RequestCreateSupplierDTO;
import com.nexustech.modules.store.application.dto.request.RequestUpdateSupplierDTO;
import com.nexustech.modules.store.application.dto.response.ResponseSupplierDTO;
import com.nexustech.modules.store.domain.model.Supplier;

@Mapper(componentModel = "spring")
public interface SupplierMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Supplier toSupplier(RequestCreateSupplierDTO requestDto);

    ResponseSupplierDTO toResponseSupplierDTO(Supplier supplier);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateSupplier(@MappingTarget Supplier supplier, RequestUpdateSupplierDTO dto);
}
