package com.example.demo.repository;

import com.example.demo.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RatingRepository extends JpaRepository<Rating,Long> {
    List<Rating> findByUserId(Long userId);

    List<Rating> findByProductId(Long productId);

    List<Rating> findByRatingBetween(Long ratingAfter, Long ratingBefore);

    Optional<Rating> findByUserIdAndProductId(Long userId, Long productId);

    Double findAverageRatingByProductId(Long productId);
}
