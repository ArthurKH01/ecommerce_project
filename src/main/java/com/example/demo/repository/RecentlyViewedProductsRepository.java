package com.example.demo.repository;

import com.example.demo.model.RecentlyViewedProducts;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecentlyViewedProductsRepository extends JpaRepository<RecentlyViewedProducts,Long> {
    List<RecentlyViewedProducts> findByUserId(Long userId);

    List<RecentlyViewedProducts> findByProductId(Long productId);

    void deleteByUserId(Long userId);

    Optional<RecentlyViewedProducts> findByUserIdAndProductId(Long userId, Long productId);

    List<RecentlyViewedProducts> findTopByUserId(Long userId, Limit limit);
}
