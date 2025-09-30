package com.example.demo.controller;

import com.example.demo.dto.CartDto;
import com.example.demo.service.impl.CartServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    final CartServiceImpl cartService;

    @PostMapping
    public ResponseEntity<CartDto> createCart(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody CartDto cartDto
    ) {
        String email = userDetails.getUsername();
        CartDto createdCart = cartService.createCart(email, cartDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCart);
    }

    @GetMapping
    public ResponseEntity<CartDto> getCartItem(
            @AuthenticationPrincipal UserDetails userDetails,
            Long id
    ) {
        CartDto cartItem = cartService.getCartItem(id);
        return ResponseEntity.ok(cartItem);
    }

    @GetMapping
    public ResponseEntity<List<CartDto>> getCartItems(
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        String email = userDetails.getUsername();
        List<CartDto> cartItems = cartService.getCartByUserEmail(email);
        return ResponseEntity.ok(cartItems);
    }

    @GetMapping
    public ResponseEntity<Double> getCartTotal(
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        String email = userDetails.getUsername();
        double total = cartService.getUserCartTotal(email);
        return ResponseEntity.ok(total);
    }

    @PutMapping
    public ResponseEntity<CartDto> updateCart(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody CartDto cartDto
    ) {
        String email = userDetails.getUsername();
        CartDto updatedCart = cartService.updateCart(email, cartDto);
        return ResponseEntity.ok(updatedCart);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteCartItem(
            @AuthenticationPrincipal UserDetails userDetails,
            Long id
    ) {
        cartService.deleteCartItem(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> clearCart(
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        String email = userDetails.getUsername();
        cartService.clearUserCart(email);
        return ResponseEntity.noContent().build();
    }
}
