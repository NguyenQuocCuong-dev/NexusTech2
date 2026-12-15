package com.nexustech.modules.iam.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.nexustech.modules.iam.application.dto.response.ResponseRolePermissionDTO;
import com.nexustech.modules.iam.domain.model.RolePermission;

@Mapper(componentModel = "spring")
public interface RolePermissionMapper {

    @Mapping(target = "roleId", source = "role.id")
    @Mapping(target = "roleName", source = "role.name")
    @Mapping(target = "permissionId", source = "permission.id")
    @Mapping(target = "permissionKey", source = "permission.permissionKey")
    @Mapping(target = "grantedByAccountId", source = "grantedByAccount.id")
    ResponseRolePermissionDTO toResponseRolePermissionDTO(RolePermission rolePermission);
}
