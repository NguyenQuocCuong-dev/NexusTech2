package com.nexustech.modules.iam.application.mapper;

import org.mapstruct.Mapper;

import com.nexustech.modules.iam.application.dto.response.ResponsePermissionDTO;
import com.nexustech.modules.iam.domain.model.Permission;

@Mapper(componentModel = "spring")
public interface PermissionMapper {

    ResponsePermissionDTO toResponsePermissionDTO(Permission permission);
}
