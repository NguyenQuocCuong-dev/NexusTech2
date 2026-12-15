package com.nexustech.modules.auth.application.service;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nexustech.modules.iam.application.dto.request.RequestCreateNewAccountDTO;
import com.nexustech.modules.auth.application.dto.request.RequestLoginDTO;
import com.nexustech.modules.auth.application.dto.response.ResponseAuth;
import com.nexustech.modules.iam.application.dto.response.ResponseGetAccountInfoDTO;
import com.nexustech.shared.exception.ResourceAlreadyExistsException;
import com.nexustech.modules.iam.domain.model.Account;
import com.nexustech.modules.iam.infrastructure.repository.AccountRepository;
import com.nexustech.shared.security.JwtService;

import lombok.RequiredArgsConstructor;
import com.nexustech.modules.customer.application.service.CustomerService;
import com.nexustech.modules.iam.application.service.AccountRoleService;
import com.nexustech.modules.iam.application.service.AccountService;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AccountRepository accountRepository;
    // private final PasswordEncoder passwordEncoder;
    // private final CustomerRepository customerRepository;
    private final JwtService jwtService;
    // private final CustomerMapper customerMapper;
    private final AccountService accountService;
    private final CustomerService customerService;
    private final AccountRoleService accountRoleService;

    @Transactional(readOnly = true)
    public ResponseAuth login(RequestLoginDTO request) {
        String identifier = request.identifier().trim();

        Account account = null;
        if (identifier.contains("@")) {
            account = accountRepository.findByEmail(identifier)
                    .orElseThrow(() -> new BadCredentialsException("Invalid Credentials"));
        } else {
            account = accountRepository.findByPhone(identifier)
                    .orElseThrow(() -> new BadCredentialsException("Invalid Credentials"));
        }

        // if (!passwordEncoder.matches(request.password(), account.getPasswordHash()))
        // {
        // throw new BadCredentialsException("Invalid Credentials");
        // }

        // dùng cho dev
        if (!request.password().equals(account.getPasswordHash()))
            throw new BadCredentialsException("Invalid Credentials");

        return buildAuthResponse(accountService.getAccountWithRole(account.getId()));
    }

    @Transactional
    public ResponseAuth register(RequestCreateNewAccountDTO request) {
        Account account = accountService.createAccount(request); // đã kiểm tra email và phone rồi

        try {
            customerService.createNewCustomer(account);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create customer");
        }

        // gắn role [CUSTOMER] cho customer
        try {
            accountRoleService.initAccountRoleForCustomer(account);
        } catch (RuntimeException ex) {
            accountService.deleteAccount(account.getId());
            throw new RuntimeException("Failed to create account with role: [CUSTOMER]");
        }

        return buildAuthResponse(accountService.getAccountWithRole(account.getId()));
    }

    private ResponseAuth buildAuthResponse(ResponseGetAccountInfoDTO account) {
        String token = jwtService.generateToken(account);
        return new ResponseAuth(token, "Bearer", jwtService.getExpirationMs(), account);
    }
}