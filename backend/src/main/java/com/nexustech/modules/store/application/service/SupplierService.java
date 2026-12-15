package com.nexustech.modules.store.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nexustech.modules.store.application.dto.request.RequestCreateSupplierDTO;
import com.nexustech.modules.store.application.dto.request.RequestUpdateSupplierDTO;
import com.nexustech.modules.store.application.dto.response.ResponseSupplierDTO;
import com.nexustech.modules.store.domain.enums.SupplierStatusEnum;
import com.nexustech.shared.exception.ResourceAlreadyExistsException;
import com.nexustech.shared.exception.ResourceNotFoundException;
import com.nexustech.modules.store.application.mapper.SupplierMapper;
import com.nexustech.modules.store.domain.model.Supplier;
import com.nexustech.modules.store.infrastructure.repository.SupplierRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SupplierService {

    private final SupplierRepository supplierRepository;
    private final SupplierMapper supplierMapper;

    @Transactional
    public ResponseSupplierDTO createSupplier(RequestCreateSupplierDTO request) {
        if (supplierRepository.existsByNameIgnoreCase(request.name())) {
            throw new ResourceAlreadyExistsException("Supplier already exists with name: " + request.name());
        }

        Supplier newSupplier = supplierMapper.toSupplier(request);
        if (request.status() != null) {
            newSupplier.setStatus(request.status());
        }

        Supplier savedSupplier = supplierRepository.save(newSupplier);
        return supplierMapper.toResponseSupplierDTO(savedSupplier);
    }

    @Transactional(readOnly = true)
    public List<ResponseSupplierDTO> getAllSuppliers() {
        return supplierRepository.findAll()
                .stream()
                .map(supplierMapper::toResponseSupplierDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ResponseSupplierDTO getSupplierById(Long id) {
        return supplierRepository.findById(id)
                .map(supplierMapper::toResponseSupplierDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<ResponseSupplierDTO> getSuppliersByStatus(SupplierStatusEnum status) {
        return supplierRepository.findByStatus(status)
                .stream()
                .map(supplierMapper::toResponseSupplierDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ResponseSupplierDTO> searchSuppliersByName(String keyword) {
        return supplierRepository.findByNameContainingIgnoreCase(keyword)
                .stream()
                .map(supplierMapper::toResponseSupplierDTO)
                .toList();
    }

    @Transactional
    public ResponseSupplierDTO updateSupplier(Long id, RequestUpdateSupplierDTO request) {
        Supplier existingSupplier = supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id: " + id));

        supplierRepository.findByNameIgnoreCase(request.name())
                .filter(other -> !other.getId().equals(id))
                .ifPresent(other -> {
                    throw new ResourceAlreadyExistsException("Supplier already exists with name: " + request.name());
                });

        supplierMapper.updateSupplier(existingSupplier, request);
        if (request.status() != null) {
            existingSupplier.setStatus(request.status());
        }

        Supplier updatedSupplier = supplierRepository.save(existingSupplier);
        return supplierMapper.toResponseSupplierDTO(updatedSupplier);
    }

    @Transactional
    public void deleteSupplier(Long id) {
        Supplier existingSupplier = supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id: " + id));

        existingSupplier.setStatus(SupplierStatusEnum.DELETED);
        supplierRepository.save(existingSupplier);
    }
}
