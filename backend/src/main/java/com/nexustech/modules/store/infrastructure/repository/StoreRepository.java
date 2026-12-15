package com.nexustech.modules.store.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.store.domain.enums.StoreTypeEnum;
import com.nexustech.modules.store.domain.model.Store;

public interface StoreRepository extends JpaRepository<Store, Long> {

    List<Store> findByType(StoreTypeEnum type);

    List<Store> findByNameContainingIgnoreCase(String keyword);

    boolean existsByNameIgnoreCase(String name);
}
