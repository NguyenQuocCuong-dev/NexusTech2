package com.nexustech.modules.iam.application.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nexustech.modules.iam.application.dto.request.RequestCreateNewAccountDTO;
import com.nexustech.modules.iam.application.dto.request.RequestUpdateAccountInforDTO;
import com.nexustech.modules.iam.application.dto.response.ResponseAccountRoleDTO;
import com.nexustech.modules.iam.application.dto.response.ResponseCreateNewAccountDTO;
import com.nexustech.modules.iam.application.dto.response.ResponseGetAccountInfoDTO;
import com.nexustech.modules.iam.domain.enums.AccountStatusEnum;
import com.nexustech.shared.exception.ResourceAlreadyExistsException;
import com.nexustech.shared.exception.ResourceNotFoundException;
import com.nexustech.modules.iam.application.mapper.AccountMapper;
import com.nexustech.modules.iam.domain.model.Account;
import com.nexustech.modules.iam.infrastructure.repository.AccountRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;
    private final AccountMapper accountMapper;
    private final AccountRoleService accountRoleService;

    @Transactional
    public ResponseCreateNewAccountDTO createNewAccount(RequestCreateNewAccountDTO request) {
        if (accountRepository.existsByEmail(request.email())) {
            throw new ResourceAlreadyExistsException("Emasil is already in use!");
        }
        if (request.phone() != null && !request.phone().isBlank() && accountRepository.existsByPhone(request.phone())) {
            throw new ResourceAlreadyExistsException("Phone number is already in use!");
        }

        Account newAccount = accountMapper.toAccount(request);
        newAccount.setPasswordHash(passwordEncoder.encode(request.password()));

        Account savedAccount = accountRepository.save(newAccount);
        return accountMapper.toResponseCreateNewAccountDTO(savedAccount);
    }

    @Transactional(readOnly = true)
    public List<ResponseGetAccountInfoDTO> getAllAccountInfo() {
        return accountRepository.findAll()
                .stream()
                .map(accountMapper::toAccountInfo)
                .toList();
    }

    @Transactional(readOnly = true)
    public ResponseGetAccountInfoDTO getAccountInfoByEmail(String email) {
        return accountRepository.findByEmail(email)
                .map(accountMapper::toAccountInfo)
                .orElseThrow(() -> new ResourceNotFoundException("Account with email '" + email + "' does not exist!"));
    }

    @Transactional
    public ResponseGetAccountInfoDTO updateAccountInfo(RequestUpdateAccountInforDTO account, long id) {
        Account savedAccount = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found!"));

        if (account.email() != null && !account.email().equals(savedAccount.getEmail())
                && accountRepository.existsByEmail(account.email())) {
            throw new ResourceAlreadyExistsException("Email is already in use!");
        }

        if (account.phone() != null && !account.phone().isBlank()
                && !account.phone().equals(savedAccount.getPhone())
                && accountRepository.existsByPhone(account.phone())) {
            throw new ResourceAlreadyExistsException("Phone number is already in use!");
        }

        savedAccount.setUpdatedAt(LocalDateTime.now());
        accountMapper.updateAccount(savedAccount, account);
        Account updatedAccount = accountRepository.save(savedAccount);

        return accountMapper.toAccountInfo(updatedAccount);
    }

    @Transactional
    public void deleteAccount(long id) {
        Account savedAccount = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found!"));

        savedAccount.setStatus(AccountStatusEnum.DELETED);

        accountRepository.save(savedAccount);
    }

    // chỉ phục vụ cho backend - không trả dữ liệu cho frontend
    @Transactional(readOnly = true)
    public Account getAccount(Long id) {
        return accountRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account isn't exist!"));
    }

    @Transactional(readOnly = true)
    public Account getAccountByEmail(String email) {
        return accountRepository.findByEmail(email)
                .orElseThrow(
                        () -> new ResourceAlreadyExistsException("Account with email " + email + " already exists!"));
    }

    @Transactional(readOnly = true)
    public Account getAccountByPhone(String phone) {
        return accountRepository.findByPhone(phone)
                .orElseThrow(
                        () -> new ResourceAlreadyExistsException("Account with phone " + phone + " already exists!"));
    }

    @Transactional(readOnly = true)
    public ResponseGetAccountInfoDTO getAccountWithRole(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found!"));

        List<ResponseAccountRoleDTO> roles = accountRoleService.getRolesByAccountId(id);

        List<String> roleNames = new ArrayList<>();
        for (ResponseAccountRoleDTO ar : roles) {
            roleNames.add(ar.roleName());
        }

        return accountMapper.toResponseAccountWithRole(account, roleNames);
    }

    @Transactional
    public Account createAccount(RequestCreateNewAccountDTO request) {
        if (accountRepository.existsByEmail(request.email())) {
            throw new ResourceAlreadyExistsException("Email is already in use!");
        }
        if (request.phone() != null && !request.phone().isBlank() &&
                accountRepository.existsByPhone(request.phone())) {
            throw new ResourceAlreadyExistsException("Phone number is already in use!");
        }

        Account newAccount = accountMapper.toAccount(request);
        newAccount.setPasswordHash(passwordEncoder.encode(request.password()));
        return accountRepository.save(newAccount);
    }
}
