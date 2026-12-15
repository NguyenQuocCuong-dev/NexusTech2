package com.nexustech.modules.iam.infrastructure.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.iam.domain.model.Permission;

public interface PermissionRepository extends JpaRepository<Permission, Long> {

    Optional<Permission> findByPermissionKey(String permissionKey);

    boolean existsByPermissionKey(String permissionKey);

    List<Permission> findByDomainIgnoreCase(String domain);

    List<Permission> findByDeprecatedFalse();
}
