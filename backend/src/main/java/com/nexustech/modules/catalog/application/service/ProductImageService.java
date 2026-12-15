package com.nexustech.modules.catalog.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nexustech.modules.catalog.application.dto.request.RequestCreateProductImageDTO;
import com.nexustech.modules.catalog.application.dto.request.RequestUpdateProductImageDTO;
import com.nexustech.modules.catalog.application.dto.response.ResponseProductImageDTO;
import com.nexustech.shared.exception.ResourceNotFoundException;
import com.nexustech.modules.catalog.application.mapper.ProductImageMapper;
import com.nexustech.modules.catalog.domain.model.Product;
import com.nexustech.modules.catalog.domain.model.ProductImage;
import com.nexustech.modules.catalog.infrastructure.repository.ProductImageRepository;
import com.nexustech.modules.catalog.infrastructure.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductImageService {

    private final ProductImageRepository productImageRepository;
    private final ProductRepository productRepository;
    private final ProductImageMapper productImageMapper;

    @Transactional
    public ResponseProductImageDTO createProductImage(RequestCreateProductImageDTO request) {
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with id: " + request.productId()));

        ProductImage newImage = productImageMapper.toProductImage(request);
        newImage.setProduct(product);
        if (request.sortOrder() != null) {
            newImage.setSortOrder(request.sortOrder());
        }

        ProductImage savedImage = productImageRepository.save(newImage);
        return productImageMapper.toResponseProductImageDTO(savedImage);
    }

    @Transactional(readOnly = true)
    public List<ResponseProductImageDTO> getImagesByProductId(Long productId) {
        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException("Product not found with id: " + productId);
        }
        return productImageRepository.findByProductIdOrderBySortOrderAsc(productId)
                .stream()
                .map(productImageMapper::toResponseProductImageDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ResponseProductImageDTO getProductImageById(Long id) {
        return productImageRepository.findById(id)
                .map(productImageMapper::toResponseProductImageDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Product image not found with id: " + id));
    }

    @Transactional
    public ResponseProductImageDTO updateProductImage(Long id, RequestUpdateProductImageDTO request) {
        ProductImage existingImage = productImageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product image not found with id: " + id));

        productImageMapper.updateProductImage(existingImage, request);
        if (request.sortOrder() != null) {
            existingImage.setSortOrder(request.sortOrder());
        }

        ProductImage updatedImage = productImageRepository.save(existingImage);
        return productImageMapper.toResponseProductImageDTO(updatedImage);
    }

    @Transactional
    public void deleteProductImage(Long id) {
        ProductImage existingImage = productImageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product image not found with id: " + id));
        productImageRepository.delete(existingImage);
    }
}
