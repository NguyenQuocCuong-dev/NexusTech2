package com.nexustech.modules.iam.application.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.nexustech.modules.iam.application.dto.request.RequestCreateNewAccountDTO;
import com.nexustech.modules.iam.application.dto.request.RequestUpdateAccountInforDTO;
import com.nexustech.modules.iam.application.dto.response.ResponseCreateNewAccountDTO;
import com.nexustech.modules.iam.application.dto.response.ResponseGetAccountInfoDTO;
import com.nexustech.modules.iam.domain.model.Account;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "lastAdminProtected", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Account toAccount(RequestCreateNewAccountDTO requestDto);

    ResponseCreateNewAccountDTO toResponseCreateNewAccountDTO(Account account);

    @Mapping(target = "roles", ignore = true)
    ResponseGetAccountInfoDTO toAccountInfo(Account account);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "lastAdminProtected", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateAccount(@MappingTarget Account account, RequestUpdateAccountInforDTO dto);

    @Mapping(target = "roles", ignore = true)
    ResponseGetAccountInfoDTO toResponseAccountWithRole(Account account, List<String> roles);

}
