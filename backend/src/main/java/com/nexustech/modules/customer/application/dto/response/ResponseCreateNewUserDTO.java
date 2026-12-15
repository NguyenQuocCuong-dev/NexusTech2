package com.nexustech.modules.customer.application.dto.response;

import com.nexustech.modules.iam.application.dto.response.ResponseCreateNewAccountDTO;

public record ResponseCreateNewUserDTO(
        Long id,
        ResponseCreateNewAccountDTO account) {

}
