package com.nexustech.modules.customer.application.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.nexustech.modules.iam.application.dto.request.RequestCreateNewAccountDTO;
import com.nexustech.modules.customer.application.dto.response.ResponseCreateNewUserDTO;
import com.nexustech.modules.customer.application.dto.response.ResponseGetCustomerInfo;
import com.nexustech.shared.exception.ResourceNotFoundException;
import com.nexustech.modules.customer.application.mapper.CustomerMapper;
import com.nexustech.modules.iam.domain.model.Account;
import com.nexustech.modules.customer.domain.model.Customer;
import com.nexustech.modules.customer.infrastructure.repository.CustomerRepository;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import com.nexustech.modules.iam.application.service.AccountService;

@Service
@RequiredArgsConstructor
public class CustomerService {
    final private AccountService accountService;
    final private CustomerRepository customerRepository;
    final private CustomerMapper customerMapper;

    @Transactional
    public ResponseCreateNewUserDTO createNewCustomer(RequestCreateNewAccountDTO requestCreateNewUserDTO) {
        Account newAccount = accountService.createAccount(requestCreateNewUserDTO);
        Customer newCustomer = Customer.builder().account(newAccount).build();

        return customerMapper.toResponseCreateNewUserDTO(customerRepository.save(newCustomer));
    }

    @Transactional
    public Customer createNewCustomer(Account account) {
        return customerRepository.save(Customer.builder().account(account).build());
    }

    @Transactional(readOnly = true)
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Customer getCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer isn't exist!"));
    }

    @Transactional(readOnly = true)
    public Customer findCustomerByAccountId(Long accountId) {
        return customerRepository.findCustomerByAccountId(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer isn't exist!"));
    }

    @Transactional(readOnly = true)
    public ResponseGetCustomerInfo getCustomerInfoByCustomerId(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer isn't exist!"));

        Account account = accountService.getAccount(customer.getAccount().getId());

        return customerMapper.toCustomerInfo(account, customer);
    }

    @Transactional(readOnly = true)
    public ResponseGetCustomerInfo getCustomerInfoByAccountEmail(String email) {
        Account account = accountService.getAccountByEmail(email);

        Customer customer = customerRepository.findCustomerByAccountId(account.getId()).orElseThrow(() -> {
            throw new ResourceNotFoundException("Customer isn't exist!");
        });

        return customerMapper.toCustomerInfo(account, customer);
    }

    @Transactional(readOnly = true)
    public ResponseGetCustomerInfo getCustomerInfoByAccountPhone(String phone) {
        Account account = accountService.getAccountByPhone(phone);

        Customer customer = customerRepository.findCustomerByAccountId(account.getId()).orElseThrow(() -> {
            throw new ResourceNotFoundException("Customer isn't exist!");
        });

        return customerMapper.toCustomerInfo(account, customer);
    }
}
