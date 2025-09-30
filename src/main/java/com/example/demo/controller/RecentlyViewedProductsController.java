package com.example.demo.controller;

import com.example.demo.dto.RecentlyViewedProductsDto;
import com.example.demo.service.impl.RecentlyViewedProductsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/viewed")
@RequiredArgsConstructor
public class RecentlyViewedProductsController {
    final RecentlyViewedProductsServiceImpl viewedProductsService;

    @PostMapping("/product/{productId}")
    public ResponseEntity<RecentlyViewedProductsDto> addViewedProducts(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long productId
    ) {
        String email = userDetails.getUsername();
        RecentlyViewedProductsDto createdView = viewedProductsService.addProductToViewedHistory(email, productId);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdView);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecentlyViewedProductsDto> getViewedProductById(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id) {
        String email = userDetails.getUsername();
        RecentlyViewedProductsDto viewedProduct = viewedProductsService.getViewedProductsById(email, id);
        return ResponseEntity.ok(viewedProduct);
    }

    @GetMapping
    public ResponseEntity<List<RecentlyViewedProductsDto>> getUserViewedProducts(
            @AuthenticationPrincipal UserDetails userDetails) {
        String email = userDetails.getUsername();
        List<RecentlyViewedProductsDto> viewedProducts = viewedProductsService.getUserViewedProducts(email);
        return ResponseEntity.ok(viewedProducts);
    }

    @GetMapping("/recent")
    public ResponseEntity<List<RecentlyViewedProductsDto>> getRecentViewedProducts(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(defaultValue = "10") int limit) {
        String email = userDetails.getUsername();
        List<RecentlyViewedProductsDto> recentProducts = viewedProductsService.getRecentViewedProducts(email, limit);
        return ResponseEntity.ok(recentProducts);
    }

    @GetMapping("/all")
    public ResponseEntity<List<RecentlyViewedProductsDto>> getAllViewedProducts() {
        List<RecentlyViewedProductsDto> allViewedProducts = viewedProductsService.getAllViewedProducts();
        return ResponseEntity.ok(allViewedProducts);
    }

    @PutMapping("/{id}/update-time")
    public ResponseEntity<RecentlyViewedProductsDto> updateViewTime(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id) {
        String email = userDetails.getUsername();
        RecentlyViewedProductsDto updatedView = viewedProductsService.updateViewTime(email, id);
        return ResponseEntity.ok(updatedView);
    }

    @DeleteMapping("/{viewId}")
    public ResponseEntity<Void> deleteViewedProduct(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long viewId) {
        String email = userDetails.getUsername();
        viewedProductsService.deleteViewedProduct(email, viewId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> clearUserViewedProducts(
            @AuthenticationPrincipal UserDetails userDetails) {
        String email = userDetails.getUsername();
        viewedProductsService.clearUserViewedHistory(email);
        return ResponseEntity.noContent().build();
    }
}
