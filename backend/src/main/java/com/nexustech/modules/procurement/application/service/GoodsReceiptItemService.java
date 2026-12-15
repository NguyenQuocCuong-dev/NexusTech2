package com.nexustech.modules.procurement.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nexustech.modules.procurement.application.dto.request.RequestCreateGoodsReceiptItemDTO;
import com.nexustech.modules.procurement.application.dto.request.RequestUpdateGoodsReceiptItemDTO;
import com.nexustech.modules.procurement.application.dto.response.ResponseGoodsReceiptItemDTO;
import com.nexustech.modules.procurement.domain.enums.GoodsReceiptStatusEnum;
import com.nexustech.shared.exception.ResourceAlreadyExistsException;
import com.nexustech.shared.exception.ResourceNotFoundException;
import com.nexustech.modules.procurement.application.mapper.GoodsReceiptItemMapper;
import com.nexustech.modules.procurement.domain.model.GoodsReceipt;
import com.nexustech.modules.procurement.domain.model.GoodsReceiptItem;
import com.nexustech.modules.catalog.domain.model.ProductVariant;
import com.nexustech.modules.procurement.infrastructure.repository.GoodsReceiptItemRepository;
import com.nexustech.modules.procurement.infrastructure.repository.GoodsReceiptRepository;
import com.nexustech.modules.catalog.infrastructure.repository.ProductVariantRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GoodsReceiptItemService {

    private final GoodsReceiptItemRepository goodsReceiptItemRepository;
    private final GoodsReceiptRepository goodsReceiptRepository;
    private final ProductVariantRepository productVariantRepository;
    private final GoodsReceiptItemMapper goodsReceiptItemMapper;

    @Transactional
    public ResponseGoodsReceiptItemDTO createGoodsReceiptItem(RequestCreateGoodsReceiptItemDTO request) {
        if (goodsReceiptItemRepository.existsByGoodsReceiptIdAndProductVariantId(
                request.goodsReceiptId(), request.productVariantId())) {
            throw new ResourceAlreadyExistsException(
                    "Variant " + request.productVariantId() + " already exists in goods receipt "
                            + request.goodsReceiptId());
        }

        GoodsReceipt goodsReceipt = goodsReceiptRepository.findById(request.goodsReceiptId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Goods receipt not found with id: " + request.goodsReceiptId()));

        if (goodsReceipt.getStatus() != GoodsReceiptStatusEnum.PENDING) {
            throw new IllegalArgumentException(
                    "Cannot add items to a goods receipt with status: " + goodsReceipt.getStatus());
        }

        ProductVariant variant = productVariantRepository.findById(request.productVariantId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product variant not found with id: " + request.productVariantId()));

        GoodsReceiptItem item = goodsReceiptItemMapper.toGoodsReceiptItem(request);
        item.setGoodsReceipt(goodsReceipt);
        item.setProductVariant(variant);

        GoodsReceiptItem saved = goodsReceiptItemRepository.save(item);
        return goodsReceiptItemMapper.toResponseGoodsReceiptItemDTO(saved);
    }

    @Transactional(readOnly = true)
    public List<ResponseGoodsReceiptItemDTO> getItemsByGoodsReceiptId(Long goodsReceiptId) {
        if (!goodsReceiptRepository.existsById(goodsReceiptId)) {
            throw new ResourceNotFoundException("Goods receipt not found with id: " + goodsReceiptId);
        }
        return goodsReceiptItemRepository.findByGoodsReceiptId(goodsReceiptId)
                .stream()
                .map(goodsReceiptItemMapper::toResponseGoodsReceiptItemDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ResponseGoodsReceiptItemDTO getGoodsReceiptItemById(Long id) {
        return goodsReceiptItemRepository.findById(id)
                .map(goodsReceiptItemMapper::toResponseGoodsReceiptItemDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Goods receipt item not found with id: " + id));
    }

    @Transactional
    public ResponseGoodsReceiptItemDTO updateGoodsReceiptItem(Long id, RequestUpdateGoodsReceiptItemDTO request) {
        GoodsReceiptItem existing = goodsReceiptItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Goods receipt item not found with id: " + id));

        if (existing.getGoodsReceipt().getStatus() != GoodsReceiptStatusEnum.PENDING) {
            throw new IllegalArgumentException(
                    "Cannot update items in a goods receipt with status: " + existing.getGoodsReceipt().getStatus());
        }

        goodsReceiptItemMapper.updateGoodsReceiptItem(existing, request);
        GoodsReceiptItem updated = goodsReceiptItemRepository.save(existing);
        return goodsReceiptItemMapper.toResponseGoodsReceiptItemDTO(updated);
    }

    @Transactional
    public void deleteGoodsReceiptItem(Long id) {
        GoodsReceiptItem existing = goodsReceiptItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Goods receipt item not found with id: " + id));

        if (existing.getGoodsReceipt().getStatus() != GoodsReceiptStatusEnum.PENDING) {
            throw new IllegalArgumentException(
                    "Cannot delete items from a goods receipt with status: " + existing.getGoodsReceipt().getStatus());
        }

        goodsReceiptItemRepository.delete(existing);
    }
}
