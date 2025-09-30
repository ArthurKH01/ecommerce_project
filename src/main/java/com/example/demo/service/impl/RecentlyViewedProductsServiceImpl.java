package com.example.demo.service.impl;

import com.example.demo.dto.RecentlyViewedProductsDto;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mappers.RecentlyViewedProductsMapper;
import com.example.demo.model.Product;
import com.example.demo.model.RecentlyViewedProducts;
import com.example.demo.model.User;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.RecentlyViewedProductsRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Limit;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RecentlyViewedProductsServiceImpl {
    final UserRepository userRepository;
    final ProductRepository productRepository;
    final RecentlyViewedProductsRepository viewedProductsRepository;
    final RecentlyViewedProductsMapper viewedProductsMapper;

    @Transactional
    public RecentlyViewedProductsDto addProductToViewedHistory(String email, Long productId) {
        User user = getUserByEmail(email);
        Product product = getProductById(productId);
        Optional<RecentlyViewedProducts> existingView = viewedProductsRepository
                .findByUserIdAndProductId(user.getId(), productId);
        RecentlyViewedProducts viewedProducts;
        if (existingView.isPresent()) {
            viewedProducts = existingView.get();
            viewedProducts.setViewedAt(LocalDateTime.now());
        } else {
            viewedProducts = new RecentlyViewedProducts();
            viewedProducts.setUser(user);
            viewedProducts.setProduct(product);
            viewedProducts.setViewedAt(LocalDateTime.now());
        }
        RecentlyViewedProducts savedViewedProducts = viewedProductsRepository.save(viewedProducts);

        return viewedProductsMapper.toDto(savedViewedProducts);
    }

    @Transactional(readOnly = true)
    public List<RecentlyViewedProductsDto> getUserViewedProducts(String email) {
        User user = getUserByEmail(email);
        List<RecentlyViewedProducts> viewedProducts = viewedProductsRepository
                .findByUserId(user.getId());
        return viewedProductsMapper.toDtoList(viewedProducts);
    }

    @Transactional(readOnly = true)
    public RecentlyViewedProductsDto getViewedProductsById(String email, Long id) {
        User user = getUserByEmail(email);
        RecentlyViewedProducts viewedProducts = getViewedProductsEntityById(id);
        validateView(viewedProducts, user);
        return viewedProductsMapper.toDto(viewedProducts);
    }

    @Transactional(readOnly = true)
    public List<RecentlyViewedProductsDto> getRecentViewedProducts(String email, int limit) {
        User user = getUserByEmail(email);
        List<RecentlyViewedProducts> viewedProducts = viewedProductsRepository
                .findTopByUserId(user.getId(), Limit.of(Math.min(limit, 50)));
        return viewedProductsMapper.toDtoList(viewedProducts);
    }

    @Transactional(readOnly = true)
    public List<RecentlyViewedProductsDto> getAllViewedProducts() {
        return viewedProductsMapper.toDtoList(viewedProductsRepository.findAll());
    }

    @Transactional
    public RecentlyViewedProductsDto updateViewTime(String email, Long id) {
        User user = getUserByEmail(email);
        RecentlyViewedProducts viewedProducts = getViewedProductsEntityById(id);

        validateView(viewedProducts, user);
        viewedProducts.setViewedAt(LocalDateTime.now());
        RecentlyViewedProducts updatedView = viewedProductsRepository.save(viewedProducts);

        return viewedProductsMapper.toDto(updatedView);
    }

    @Transactional
    public void deleteViewedProduct(String email, Long id) {
        User user = getUserByEmail(email);
        RecentlyViewedProducts viewedProducts = getViewedProductsEntityById(id);
        validateView(viewedProducts, user);
        viewedProductsRepository.deleteById(id);
    }

    @Transactional
    public void clearUserViewedHistory(String email) {
        User user = getUserByEmail(email);
        List<RecentlyViewedProducts> userViews = viewedProductsRepository.findByUserId(user.getId());
        viewedProductsRepository.deleteAll();
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
    }

    private Product getProductById(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", productId));
    }

    private RecentlyViewedProducts getViewedProductsEntityById(Long id) {
        return viewedProductsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Viewed product", "id",  id));
    }

    private void validateView(RecentlyViewedProducts viewedProducts, User user) {
        if (!viewedProducts.getUser().getId().equals(user.getId())) {
            throw new SecurityException("Viewed product does not belong to user");
        }
    }
}
