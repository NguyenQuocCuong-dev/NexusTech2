package com.nexustech.modules.store.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nexustech.modules.store.application.dto.request.RequestCreateStoreDTO;
import com.nexustech.modules.store.application.dto.request.RequestUpdateStoreDTO;
import com.nexustech.modules.store.application.dto.response.ResponseStoreDTO;
import com.nexustech.modules.store.domain.enums.StoreTypeEnum;
import com.nexustech.shared.exception.ResourceNotFoundException;
import com.nexustech.modules.store.application.mapper.StoreMapper;
import com.nexustech.modules.store.domain.model.Store;
import com.nexustech.modules.store.infrastructure.repository.StoreRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StoreService {

    private final StoreRepository storeRepository;
    private final StoreMapper storeMapper;

    @Transactional
    public ResponseStoreDTO createStore(RequestCreateStoreDTO request) {
        Store newStore = storeMapper.toStore(request);
        if (request.type() != null) {
            newStore.setType(request.type());
        }

        Store savedStore = storeRepository.save(newStore);
        return storeMapper.toResponseStoreDTO(savedStore);
    }

    @Transactional(readOnly = true)
    public List<ResponseStoreDTO> getAllStores() {
        return storeRepository.findAll()
                .stream()
                .map(storeMapper::toResponseStoreDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ResponseStoreDTO getStoreById(Long id) {
        return storeRepository.findById(id)
                .map(storeMapper::toResponseStoreDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Store not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<ResponseStoreDTO> getStoresByType(StoreTypeEnum type) {
        return storeRepository.findByType(type)
                .stream()
                .map(storeMapper::toResponseStoreDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ResponseStoreDTO> searchStoresByName(String keyword) {
        return storeRepository.findByNameContainingIgnoreCase(keyword)
                .stream()
                .map(storeMapper::toResponseStoreDTO)
                .toList();
    }

    @Transactional
    public ResponseStoreDTO updateStore(Long id, RequestUpdateStoreDTO request) {
        Store existingStore = storeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Store not found with id: " + id));

        storeMapper.updateStore(existingStore, request);
        if (request.type() != null) {
            existingStore.setType(request.type());
        }

        Store updatedStore = storeRepository.save(existingStore);
        return storeMapper.toResponseStoreDTO(updatedStore);
    }

    @Transactional
    public void deleteStore(Long id) {
        if (!storeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Store not found with id: " + id);
        }
        storeRepository.deleteById(id);
    }
}
