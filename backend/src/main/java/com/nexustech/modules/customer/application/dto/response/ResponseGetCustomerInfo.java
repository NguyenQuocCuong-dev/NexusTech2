package com.nexustech.modules.customer.application.dto.response;

public record ResponseGetCustomerInfo(
                long accountId,
                long customerId,
                int loyaltyPoints,
                String role,
                String userName,
                String email,
                String phone) {
}