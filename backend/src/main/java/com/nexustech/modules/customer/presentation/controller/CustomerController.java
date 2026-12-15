package com.nexustech.modules.customer.presentation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import com.nexustech.modules.iam.application.dto.request.RequestCreateNewAccountDTO;
import com.nexustech.modules.customer.application.service.CustomerService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/customers")
public class CustomerController {
    final private CustomerService customerService;

    @PostMapping("/create")
    public ResponseEntity<?> createNewCustomer(
            @Valid @RequestBody RequestCreateNewAccountDTO requestCreateNewUserDTO) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(customerService.createNewCustomer(requestCreateNewUserDTO));
    }

    @GetMapping(params = "id")
    public ResponseEntity<?> getCustomerById(@RequestParam Long id) {
        return ResponseEntity.ok(customerService.getCustomer(id));
    }

    @GetMapping("/{id}/info")
    public ResponseEntity<?> getCustomerInfoByCustomerID(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.getCustomerInfoByCustomerId(id));
    }

    @GetMapping
    public ResponseEntity<?> getAllCustomer() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }
}