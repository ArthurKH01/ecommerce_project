package com.example.demo.controller;

import com.example.demo.dto.OrderDto;
import com.example.demo.model.enums.OrderStatus;
import com.example.demo.service.impl.OrderServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {
    final OrderServiceImpl orderService;

    @PostMapping
    public ResponseEntity<OrderDto> createOrder(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody OrderDto orderDto
    ) {
        String email = userDetails.getUsername();
        OrderDto createdOrder = orderService.createOrder(email, orderDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
    }

    @GetMapping
    public ResponseEntity<OrderDto> getOrderById(
            @AuthenticationPrincipal UserDetails userDetails,
            Long id
    ) {
        String email = userDetails.getUsername();
        OrderDto orderDto = orderService.getUserOrderById(email, id);
        return ResponseEntity.ok().body(orderDto);
    }

    @GetMapping
    public ResponseEntity<List<OrderDto>> getUserOrders(
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        String email = userDetails.getUsername();
        List<OrderDto> orders = orderService.getUserOrders(email);
        return ResponseEntity.ok().body(orders);
    }

    @GetMapping
    public ResponseEntity<List<OrderDto>> getOrdersByStatus(
            @AuthenticationPrincipal UserDetails userDetails,
            OrderStatus orderStatus
    ) {
        String email = userDetails.getUsername();
        List<OrderDto> orders = orderService.getUserOrdersByStatus(email, orderStatus);
        return ResponseEntity.ok().body(orders);
    }

    @GetMapping
    public ResponseEntity<List<OrderDto>> getOrdersByStatus(
            OrderStatus orderStatus
    ) {
        List<OrderDto> orders = orderService.getOrdersByStatus(orderStatus);
        return ResponseEntity.ok().body(orders);
    }

    @GetMapping
    public ResponseEntity<List<OrderDto>> getAllOrders() {
        List<OrderDto> orders = orderService.getAllOrders();
        return ResponseEntity.ok().body(orders);
    }

    @PatchMapping
    public ResponseEntity<OrderDto> updateOrderStatus(
            @AuthenticationPrincipal UserDetails userDetails,
            Long id,
            OrderStatus orderStatus
    ) {
        String email = userDetails.getUsername();
        OrderDto orderDto = orderService.updateOrderStatus(email, id, orderStatus);
        return ResponseEntity.ok().body(orderDto);
    }

    @PatchMapping
    public ResponseEntity<Void> cancelOrder(
            @AuthenticationPrincipal UserDetails userDetails,
            Long id
    ) {
        String email = userDetails.getUsername();
        orderService.cancelOrder(email, id);
        return ResponseEntity.ok().build();
    }
}
