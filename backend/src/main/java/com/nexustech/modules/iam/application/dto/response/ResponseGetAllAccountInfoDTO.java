package com.nexustech.modules.iam.application.dto.response;

import java.util.List;

public record ResponseGetAllAccountInfoDTO(
        List<ResponseGetAccountInfoDTO> accounts) {
}
