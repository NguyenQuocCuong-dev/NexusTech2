package com.nexustech.modules.review.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexustech.modules.review.domain.enums.ReviewStatusEnum;
import com.nexustech.modules.review.domain.model.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByProductId(Long productId);

    List<Review> findByProductIdAndStatus(Long productId, ReviewStatusEnum status);

    List<Review> findByCustomerId(Long customerId);

    List<Review> findByStatus(ReviewStatusEnum status);
}
