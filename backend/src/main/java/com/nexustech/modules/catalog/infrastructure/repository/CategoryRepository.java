package com.nexustech.modules.catalog.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.catalog.domain.enums.CategoryStatusEnum;
import com.nexustech.modules.catalog.domain.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    List<Category> findByParentId(Long parentId);

    List<Category> findByParentIsNull();

    List<Category> findByStatus(CategoryStatusEnum status);

    boolean existsByName(String name);
}
