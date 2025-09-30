package com.example.demo.repository;

import com.example.demo.model.Order;
import com.example.demo.model.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);

    List<Order> findByProductId(Long productId);

    List<Order> findByOrderStatus(OrderStatus orderStatus);

    void deleteByUserId(Long userId);

    List<Order> findByUserIdAndOrderStatus(Long userId, OrderStatus orderStatus);
}
