package com.nexustech.modules.iam.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.nexustech.modules.iam.application.dto.request.RequestCreateRoleDTO;
import com.nexustech.modules.iam.application.dto.request.RequestUpdateRoleDTO;
import com.nexustech.modules.iam.application.dto.response.ResponseRoleDTO;
import com.nexustech.modules.iam.domain.model.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "systemProtected", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Role toRole(RequestCreateRoleDTO requestDto);

    ResponseRoleDTO toResponseRoleDTO(Role role);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "systemProtected", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateRole(@MappingTarget Role role, RequestUpdateRoleDTO dto);
}
