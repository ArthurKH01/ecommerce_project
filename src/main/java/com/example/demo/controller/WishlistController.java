package com.example.demo.controller;

import com.example.demo.dto.WishlistDto;
import com.example.demo.model.Wishlist;
import com.example.demo.service.impl.WishlistServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
public class WishlistController {
    final WishlistServiceImpl wishlistService;

    @PostMapping
    public ResponseEntity<WishlistDto> addToWishlist(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody WishlistDto wishlistDto
    ) {
        String email = userDetails.getUsername();
        WishlistDto createdItem = wishlistService.addToWishlist(email, wishlistDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdItem);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WishlistDto> getWishlistItemById(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id
    ) {
        String email = userDetails.getUsername();
        WishlistDto wishlistItem = wishlistService.getWishlistItemById(email, id);
        return ResponseEntity.status(HttpStatus.OK).body(wishlistItem);
    }

    @GetMapping
    public ResponseEntity<List<WishlistDto>> getUserWishlist(
            @AuthenticationPrincipal UserDetails userDetails
    ){
        String email = userDetails.getUsername();
        List<WishlistDto> wishlistItems = wishlistService.getUserWislist(email);
        return ResponseEntity.status(HttpStatus.OK).body(wishlistItems);
    }

    @GetMapping("/count")
    public ResponseEntity<Integer> getWishlistItemsCount(
            @AuthenticationPrincipal UserDetails userDetails
    ){
        String email = userDetails.getUsername();
        int count = wishlistService.getWishlistItemsCount(email);
        return ResponseEntity.status(HttpStatus.OK).body(count);
    }

    @GetMapping("/check/{productId}")
    public ResponseEntity<Boolean> isProductInWishlist(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long productId
    ){
        String email = userDetails.getUsername();
        boolean isInWishlist = wishlistService.isProductInWishlist(email, productId);
        return ResponseEntity.status(HttpStatus.OK).body(isInWishlist);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WishlistDto> updateWishlistItem(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id,
            @RequestBody WishlistDto wishlistDto
    ){
        String email = userDetails.getUsername();
        WishlistDto updatedItem = wishlistService.updateWishlistItem(email, id, wishlistDto);
        return ResponseEntity.status(HttpStatus.OK).body(updatedItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeFromWishlist(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id
    ){
        String email = userDetails.getUsername();
        wishlistService.removeFromWishlist(email, id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> clearWishlist(
            @AuthenticationPrincipal UserDetails userDetails
    ){
        String email = userDetails.getUsername();
        wishlistService.clearUserWishlist(email);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/all")
    public ResponseEntity<List<WishlistDto>> getAllWishlists() {
        List<WishlistDto> allWishlists = wishlistService.getAllWishlists();
        return ResponseEntity.ok(allWishlists);
    }
}
