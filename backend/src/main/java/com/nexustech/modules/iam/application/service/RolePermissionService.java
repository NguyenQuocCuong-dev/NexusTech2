package com.nexustech.modules.iam.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nexustech.modules.iam.application.dto.request.RequestAssignRolePermissionDTO;
import com.nexustech.modules.iam.application.dto.response.ResponseRolePermissionDTO;
import com.nexustech.shared.exception.ResourceAlreadyExistsException;
import com.nexustech.shared.exception.ResourceNotFoundException;
import com.nexustech.modules.iam.application.mapper.RolePermissionMapper;
import com.nexustech.modules.iam.domain.model.Account;
import com.nexustech.modules.iam.domain.model.Permission;
import com.nexustech.modules.iam.domain.model.Role;
import com.nexustech.modules.iam.domain.model.RolePermission;
import com.nexustech.modules.iam.domain.model.RolePermissionId;
import com.nexustech.modules.iam.infrastructure.repository.AccountRepository;
import com.nexustech.modules.iam.infrastructure.repository.PermissionRepository;
import com.nexustech.modules.iam.infrastructure.repository.RolePermissionRepository;
import com.nexustech.modules.iam.infrastructure.repository.RoleRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RolePermissionService {

    private final RolePermissionRepository rolePermissionRepository;
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final AccountRepository accountRepository;
    private final RolePermissionMapper rolePermissionMapper;

    @Transactional
    public ResponseRolePermissionDTO assignPermissionToRole(RequestAssignRolePermissionDTO request) {
        if (rolePermissionRepository.existsByRoleIdAndPermissionId(request.roleId(), request.permissionId())) {
            throw new ResourceAlreadyExistsException(
                    "Permission " + request.permissionId() + " is already assigned to role " + request.roleId());
        }

        Role role = roleRepository.findById(request.roleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + request.roleId()));

        Permission permission = permissionRepository.findById(request.permissionId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Permission not found with id: " + request.permissionId()));

        if (permission.isDeprecated()) {
            throw new IllegalArgumentException(
                    "Cannot assign deprecated permission: " + permission.getPermissionKey());
        }

        Account grantedByAccount = null;
        if (request.grantedByAccountId() != null) {
            grantedByAccount = accountRepository.findById(request.grantedByAccountId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Granting account not found with id: " + request.grantedByAccountId()));
        }

        RolePermission rolePermission = RolePermission.builder()
                .id(new RolePermissionId(role.getId(), permission.getId()))
                .role(role)
                .permission(permission)
                .grantedByAccount(grantedByAccount)
                .build();

        RolePermission saved = rolePermissionRepository.save(rolePermission);
        return rolePermissionMapper.toResponseRolePermissionDTO(saved);
    }

    @Transactional(readOnly = true)
    public List<ResponseRolePermissionDTO> getPermissionsByRoleId(Long roleId) {
        if (!roleRepository.existsById(roleId)) {
            throw new ResourceNotFoundException("Role not found with id: " + roleId);
        }
        return rolePermissionRepository.findByRoleId(roleId)
                .stream()
                .map(rolePermissionMapper::toResponseRolePermissionDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ResponseRolePermissionDTO> getRolesByPermissionId(Long permissionId) {
        if (!permissionRepository.existsById(permissionId)) {
            throw new ResourceNotFoundException("Permission not found with id: " + permissionId);
        }
        return rolePermissionRepository.findByPermissionId(permissionId)
                .stream()
                .map(rolePermissionMapper::toResponseRolePermissionDTO)
                .toList();
    }

    @Transactional
    public void revokePermissionFromRole(Long roleId, Long permissionId) {
        RolePermissionId id = new RolePermissionId(roleId, permissionId);
        if (!rolePermissionRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "RolePermission not found for roleId=" + roleId + ", permissionId=" + permissionId);
        }
        rolePermissionRepository.deleteById(id);
    }
}
