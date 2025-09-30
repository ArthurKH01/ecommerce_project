package com.example.demo.controller;

import com.example.demo.dto.RatingDto;
import com.example.demo.service.impl.RatingServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rating")
@RequiredArgsConstructor
public class RatingController {
     final RatingServiceImpl ratingService;

    @PostMapping
    public ResponseEntity<RatingDto> createRating(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody RatingDto ratingDto) {
        String email = userDetails.getUsername();
        RatingDto createdRating = ratingService.createRating(email, ratingDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdRating);
    }

    @GetMapping
    public ResponseEntity<List<RatingDto>> getAllRatings() {
        List<RatingDto> ratings = ratingService.getAllRatings();
        return ResponseEntity.ok(ratings);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RatingDto> getRatingById(
            @PathVariable Long id) {
        RatingDto rating = ratingService.getRatingById(id);
        return ResponseEntity.ok(rating);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<List<RatingDto>> getRatingsByProduct(
            @PathVariable Long id) {
        List<RatingDto> ratings = ratingService.getRatingsByProductId(id);
        return ResponseEntity.ok(ratings);
    }

    @GetMapping("/user")
    public ResponseEntity<List<RatingDto>> getUserRatings(
            @AuthenticationPrincipal UserDetails userDetails) {
        String email = userDetails.getUsername();
        List<RatingDto> ratings = ratingService.getRatingsByUserEmail(email);
        return ResponseEntity.ok(ratings);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RatingDto> updateRating(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id,
            @RequestBody RatingDto ratingDto) {
        String email = userDetails.getUsername();
        RatingDto updatedRating = ratingService.updateRating(email, id, ratingDto);
        return ResponseEntity.ok(updatedRating);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRating(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id) {
        String email = userDetails.getUsername();
        ratingService.deleteRating(email, id);
        return ResponseEntity.noContent().build();
    }
}