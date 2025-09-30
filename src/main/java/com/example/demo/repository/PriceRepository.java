package com.example.demo.repository;

import com.example.demo.model.Price;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PriceRepository extends JpaRepository<Price,Long> {
    void deleteByProductId(Long productId);

    List<Price> findByProductId(Long productId);

    List<Price> findByAmountBetween(Double amountAfter, Double amountBefore);
}
