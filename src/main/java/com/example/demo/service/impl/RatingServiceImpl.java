package com.example.demo.service.impl;

import com.example.demo.dto.RatingDto;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mappers.RatingMapper;
import com.example.demo.model.Product;
import com.example.demo.model.Rating;
import com.example.demo.model.User;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.RatingRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl {
    final UserRepository userRepository;
    final ProductRepository productRepository;
    final RatingRepository ratingRepository;
    final RatingMapper ratingMapper;

    @Transactional
    public RatingDto createRating(String email, RatingDto ratingDto) {
        User user = getUserByEmail(email);
        Product product = getProductById(ratingDto);

        Optional<Rating> existingRating = ratingRepository.findByUserIdAndProductId(ratingDto.userId(), ratingDto.productId());
        Rating foundedRating;
        if (existingRating.isPresent()) {
            foundedRating = existingRating.get();
            foundedRating.setRating(ratingDto.rating());
        } else {
            foundedRating = ratingMapper.toEntity(ratingDto);
            foundedRating.setUser(user);
            foundedRating.setProduct(product);
        }
        Rating savedRating = ratingRepository.save(foundedRating);
        return ratingMapper.toDto(savedRating);
    }

    @Transactional(readOnly = true)
    public RatingDto getRatingById(Long id) {
        Rating rating = getRatingEntityById(id);
        return ratingMapper.toDto(rating);
    }

    @Transactional(readOnly = true)
    public List<RatingDto> getRatingsByProductId(Long productId) {
        List<Rating> ratings = ratingRepository.findByProductId(productId);
        return ratingMapper.toDtoList(ratings);
    }

    @Transactional(readOnly = true)
    public List<RatingDto> getRatingsByUserEmail(String email) {
        User user = getUserByEmail(email);
        List<Rating> ratings = ratingRepository.findByUserId(user.getId());
        return ratingMapper.toDtoList(ratings);
    }


    @Transactional(readOnly = true)
    public List<RatingDto> getAllRatings() {
        return ratingMapper.toDtoList(ratingRepository.findAll());
    }

    @Transactional
    public RatingDto updateRating(String email, Long id, RatingDto ratingDto) {
        User user = getUserByEmail(email);
        Product product = getProductById(ratingDto);
        Rating rating = getRatingEntityById(id);

        ratingMapper.updateEntityFromDto(ratingDto, rating);
        rating.setUser(user);
        rating.setProduct(product);

        Rating updatedRating = ratingRepository.save(rating);
        return ratingMapper.toDto(updatedRating);
    }

    @Transactional
    public void deleteRating(String email, Long id) {
        User user = getUserByEmail(email);
        Rating rating = getRatingEntityById(id);
        ratingRepository.deleteById(id);
    }

    private Product getProductById(RatingDto ratingDto) {
        return productRepository.findById(ratingDto.productId())
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", ratingDto.productId()));
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
    }

    private Rating getRatingEntityById(Long id) {
        return ratingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rating", "id", id));
    }
}
