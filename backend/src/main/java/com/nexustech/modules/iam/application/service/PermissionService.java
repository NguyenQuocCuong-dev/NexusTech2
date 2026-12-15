package com.nexustech.modules.iam.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nexustech.modules.iam.application.dto.response.ResponsePermissionDTO;
import com.nexustech.shared.exception.ResourceNotFoundException;
import com.nexustech.modules.iam.application.mapper.PermissionMapper;
import com.nexustech.modules.iam.infrastructure.repository.PermissionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PermissionService {

    private final PermissionRepository permissionRepository;
    private final PermissionMapper permissionMapper;

    @Transactional(readOnly = true)
    public List<ResponsePermissionDTO> getAllPermissions() {
        return permissionRepository.findAll()
                .stream()
                .map(permissionMapper::toResponsePermissionDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ResponsePermissionDTO> getActivePermissions() {
        return permissionRepository.findByDeprecatedFalse()
                .stream()
                .map(permissionMapper::toResponsePermissionDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ResponsePermissionDTO getPermissionById(Long id) {
        return permissionRepository.findById(id)
                .map(permissionMapper::toResponsePermissionDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Permission not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public ResponsePermissionDTO getPermissionByKey(String permissionKey) {
        return permissionRepository.findByPermissionKey(permissionKey)
                .map(permissionMapper::toResponsePermissionDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Permission not found with key: " + permissionKey));
    }

    @Transactional(readOnly = true)
    public List<ResponsePermissionDTO> getPermissionsByDomain(String domain) {
        return permissionRepository.findByDomainIgnoreCase(domain)
                .stream()
                .map(permissionMapper::toResponsePermissionDTO)
                .toList();
    }
}
