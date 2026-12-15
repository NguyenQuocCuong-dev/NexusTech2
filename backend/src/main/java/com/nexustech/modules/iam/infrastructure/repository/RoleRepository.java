package com.nexustech.modules.iam.infrastructure.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.iam.domain.enums.RoleStatusEnum;
import com.nexustech.modules.iam.domain.model.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);

    List<Role> findByStatus(RoleStatusEnum status);
}
