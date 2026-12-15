package com.nexustech.modules.iam.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.iam.domain.model.AccountRole;
import com.nexustech.modules.iam.domain.model.AccountRoleId;

public interface AccountRoleRepository extends JpaRepository<AccountRole, AccountRoleId> {

    List<AccountRole> findByAccountId(Long accountId);

    List<AccountRole> findByRoleId(Long roleId);

    boolean existsByAccountIdAndRoleId(Long accountId, Long roleId);

    boolean existsByRoleId(Long roleId);
}
