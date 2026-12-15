package com.nexustech.modules.procurement.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nexustech.modules.procurement.application.dto.request.RequestCreatePurchaseOrderItemDTO;
import com.nexustech.modules.procurement.application.dto.request.RequestUpdatePurchaseOrderItemDTO;
import com.nexustech.modules.procurement.application.dto.response.ResponsePurchaseOrderItemDTO;
import com.nexustech.modules.procurement.domain.enums.PurchaseOrderStatusEnum;
import com.nexustech.shared.exception.ResourceAlreadyExistsException;
import com.nexustech.shared.exception.ResourceNotFoundException;
import com.nexustech.modules.procurement.application.mapper.PurchaseOrderItemMapper;
import com.nexustech.modules.catalog.domain.model.ProductVariant;
import com.nexustech.modules.procurement.domain.model.PurchaseOrder;
import com.nexustech.modules.procurement.domain.model.PurchaseOrderItem;
import com.nexustech.modules.catalog.infrastructure.repository.ProductVariantRepository;
import com.nexustech.modules.procurement.infrastructure.repository.PurchaseOrderItemRepository;
import com.nexustech.modules.procurement.infrastructure.repository.PurchaseOrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PurchaseOrderItemService {

    private final PurchaseOrderItemRepository purchaseOrderItemRepository;
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final ProductVariantRepository productVariantRepository;
    private final PurchaseOrderItemMapper purchaseOrderItemMapper;

    @Transactional
    public ResponsePurchaseOrderItemDTO createPurchaseOrderItem(RequestCreatePurchaseOrderItemDTO request) {
        if (purchaseOrderItemRepository.existsByPurchaseOrderIdAndProductVariantId(
                request.purchaseOrderId(), request.productVariantId())) {
            throw new ResourceAlreadyExistsException(
                    "Variant " + request.productVariantId() + " already exists in purchase order "
                            + request.purchaseOrderId());
        }

        PurchaseOrder purchaseOrder = purchaseOrderRepository.findById(request.purchaseOrderId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Purchase order not found with id: " + request.purchaseOrderId()));

        if (purchaseOrder.getStatus() != PurchaseOrderStatusEnum.DRAFT
                && purchaseOrder.getStatus() != PurchaseOrderStatusEnum.REJECTED) {
            throw new IllegalArgumentException(
                    "Cannot add items to a purchase order with status: " + purchaseOrder.getStatus());
        }

        ProductVariant variant = productVariantRepository.findById(request.productVariantId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product variant not found with id: " + request.productVariantId()));

        PurchaseOrderItem item = purchaseOrderItemMapper.toPurchaseOrderItem(request);
        item.setPurchaseOrder(purchaseOrder);
        item.setProductVariant(variant);

        PurchaseOrderItem saved = purchaseOrderItemRepository.save(item);
        return purchaseOrderItemMapper.toResponsePurchaseOrderItemDTO(saved);
    }

    @Transactional(readOnly = true)
    public List<ResponsePurchaseOrderItemDTO> getItemsByPurchaseOrderId(Long purchaseOrderId) {
        if (!purchaseOrderRepository.existsById(purchaseOrderId)) {
            throw new ResourceNotFoundException("Purchase order not found with id: " + purchaseOrderId);
        }
        return purchaseOrderItemRepository.findByPurchaseOrderId(purchaseOrderId)
                .stream()
                .map(purchaseOrderItemMapper::toResponsePurchaseOrderItemDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ResponsePurchaseOrderItemDTO getPurchaseOrderItemById(Long id) {
        return purchaseOrderItemRepository.findById(id)
                .map(purchaseOrderItemMapper::toResponsePurchaseOrderItemDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Purchase order item not found with id: " + id));
    }

    @Transactional
    public ResponsePurchaseOrderItemDTO updatePurchaseOrderItem(Long id, RequestUpdatePurchaseOrderItemDTO request) {
        PurchaseOrderItem existing = purchaseOrderItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Purchase order item not found with id: " + id));

        PurchaseOrderStatusEnum status = existing.getPurchaseOrder().getStatus();
        if (status != PurchaseOrderStatusEnum.DRAFT && status != PurchaseOrderStatusEnum.REJECTED) {
            throw new IllegalArgumentException(
                    "Cannot update items in a purchase order with status: " + status);
        }

        purchaseOrderItemMapper.updatePurchaseOrderItem(existing, request);
        PurchaseOrderItem updated = purchaseOrderItemRepository.save(existing);
        return purchaseOrderItemMapper.toResponsePurchaseOrderItemDTO(updated);
    }

    @Transactional
    public void deletePurchaseOrderItem(Long id) {
        PurchaseOrderItem existing = purchaseOrderItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Purchase order item not found with id: " + id));

        PurchaseOrderStatusEnum status = existing.getPurchaseOrder().getStatus();
        if (status != PurchaseOrderStatusEnum.DRAFT && status != PurchaseOrderStatusEnum.REJECTED) {
            throw new IllegalArgumentException(
                    "Cannot delete items from a purchase order with status: " + status);
        }

        purchaseOrderItemRepository.delete(existing);
    }
}
