package com.nexustech.modules.catalog.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nexustech.modules.catalog.application.dto.request.RequestCreateBrandDTO;
import com.nexustech.modules.catalog.application.dto.request.RequestUpdateBrandDTO;
import com.nexustech.modules.catalog.application.dto.response.ResponseBrandDTO;
import com.nexustech.shared.exception.ResourceAlreadyExistsException;
import com.nexustech.shared.exception.ResourceNotFoundException;
import com.nexustech.modules.catalog.application.mapper.BrandMapper;
import com.nexustech.modules.catalog.domain.model.Brand;
import com.nexustech.modules.catalog.infrastructure.repository.BrandRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BrandService {

    private final BrandRepository brandRepository;
    private final BrandMapper brandMapper;

    @Transactional
    public ResponseBrandDTO createBrand(RequestCreateBrandDTO request) {
        if (brandRepository.existsByName(request.name())) {
            throw new ResourceAlreadyExistsException("Brand '" + request.name() + "' already exists!");
        }

        Brand newBrand = brandMapper.toBrand(request);
        Brand savedBrand = brandRepository.save(newBrand);
        return brandMapper.toResponseBrandDTO(savedBrand);
    }

    @Transactional(readOnly = true)
    public List<ResponseBrandDTO> getAllBrands() {
        return brandRepository.findAll()
                .stream()
                .map(brandMapper::toResponseBrandDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ResponseBrandDTO getBrandById(Long id) {
        return brandRepository.findById(id)
                .map(brandMapper::toResponseBrandDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Brand not found with id: " + id));
    }

    @Transactional
    public ResponseBrandDTO updateBrand(Long id, RequestUpdateBrandDTO request) {
        Brand existingBrand = brandRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Brand not found with id: " + id));

        if (!request.name().equals(existingBrand.getName()) && brandRepository.existsByName(request.name())) {
            throw new ResourceAlreadyExistsException("Brand '" + request.name() + "' already exists!");
        }

        brandMapper.updateBrand(existingBrand, request);
        Brand updatedBrand = brandRepository.save(existingBrand);
        return brandMapper.toResponseBrandDTO(updatedBrand);
    }

    @Transactional
    public void deleteBrand(Long id) {
        Brand existingBrand = brandRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Brand not found with id: " + id));
        brandRepository.delete(existingBrand);
    }
}
