package com.nexustech.modules.customer.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.nexustech.modules.customer.application.dto.response.ResponseCreateNewUserDTO;
import com.nexustech.modules.customer.application.dto.response.ResponseGetCustomerInfo;
import com.nexustech.modules.iam.domain.model.Account;
import com.nexustech.modules.customer.domain.model.Customer;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    ResponseCreateNewUserDTO toResponseCreateNewUserDTO(Customer customer);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "loyaltyPoints", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Customer toCustomer(Account account);

    @Mapping(target = "accountId", source = "account.id")
    @Mapping(target = "customerId", source = "customer.id")
    ResponseGetCustomerInfo toCustomerInfo(Account account, Customer customer);
}