package com.nexustech.modules.aftersales.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.nexustech.modules.aftersales.application.dto.response.ResponseRepairRecordDTO;
import com.nexustech.modules.aftersales.domain.model.RepairRecord;

@Mapper(componentModel = "spring")
public interface RepairRecordMapper {

    @Mapping(target = "warrantyRequestId", source = "warrantyRequest.id")
    @Mapping(target = "technicianAccountId", source = "technicianAccount.id")
    @Mapping(target = "closedByAccountId", source = "closedByAccount.id")
    ResponseRepairRecordDTO toResponseRepairRecordDTO(RepairRecord repairRecord);
}
