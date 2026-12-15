package com.nexustech.modules.system.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.nexustech.modules.system.application.dto.request.RequestCreateSystemConfigDTO;
import com.nexustech.modules.system.application.dto.request.RequestUpdateSystemConfigDTO;
import com.nexustech.modules.system.application.dto.response.ResponseSystemConfigDTO;
import com.nexustech.modules.system.domain.model.SystemConfig;

@Mapper(componentModel = "spring")
public interface SystemConfigMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "updatedByAccount", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    SystemConfig toSystemConfig(RequestCreateSystemConfigDTO requestDto);

    @Mapping(target = "updatedByAccountId", source = "updatedByAccount.id")
    ResponseSystemConfigDTO toResponseSystemConfigDTO(SystemConfig systemConfig);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "configKey", ignore = true)
    @Mapping(target = "updatedByAccount", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateSystemConfig(@MappingTarget SystemConfig systemConfig, RequestUpdateSystemConfigDTO dto);
}
