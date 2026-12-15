package com.nexustech.modules.iam.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.nexustech.modules.iam.application.dto.response.ResponseAccountPermissionDTO;
import com.nexustech.modules.iam.domain.model.AccountPermission;

@Mapper(componentModel = "spring")
public interface AccountPermissionMapper {

    @Mapping(target = "accountId", source = "account.id")
    @Mapping(target = "accountUserName", source = "account.userName")
    @Mapping(target = "permissionId", source = "permission.id")
    @Mapping(target = "permissionKey", source = "permission.permissionKey")
    @Mapping(target = "grantedByAccountId", source = "grantedByAccount.id")
    ResponseAccountPermissionDTO toResponseAccountPermissionDTO(AccountPermission accountPermission);
}
