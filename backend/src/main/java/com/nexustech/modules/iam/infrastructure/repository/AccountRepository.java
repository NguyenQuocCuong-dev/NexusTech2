package com.nexustech.modules.iam.infrastructure.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.iam.domain.model.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findById(Long id);

    Optional<Account> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<Account> findByPhone(String phone);

    boolean existsByPhone(String phone);

}
