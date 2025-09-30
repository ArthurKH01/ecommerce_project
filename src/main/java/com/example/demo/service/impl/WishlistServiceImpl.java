package com.example.demo.service.impl;

import com.example.demo.dto.WishlistDto;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mappers.WishlistMapper;
import com.example.demo.model.Price;
import com.example.demo.model.Product;
import com.example.demo.model.User;
import com.example.demo.model.Wishlist;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.WishlistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WishlistServiceImpl {
    final UserRepository userRepository;
    final ProductRepository productRepository;
    final WishlistRepository wishlistRepository;
    final WishlistMapper wishlistMapper;

    @Transactional
    public WishlistDto addToWishlist(String email, WishlistDto wishlistDto) {
        User user = getUserByEmail(email);
        Product product = getProductById(wishlistDto);

        Optional<Wishlist> existingItem = wishlistRepository.findByUserIdAndProductId(user.getId(), product.getId());
        if (existingItem.isPresent()) {
            Wishlist wishlist = existingItem.get();
            wishlist.setQuantity(wishlistDto.quantity());
            wishlist.setTotalPrice(calculateTotalPrice(product, wishlistDto.quantity()));

            Wishlist updatedWishlist = wishlistRepository.save(wishlist);
            return wishlistMapper.toDto(updatedWishlist);
        }
        Wishlist wishlist = new Wishlist();
        wishlist.setUser(user);
        wishlist.setProduct(product);
        wishlist.setQuantity(wishlistDto.quantity());
        wishlist.setTotalPrice(calculateTotalPrice(product, wishlistDto.quantity()));

        Wishlist savedWishlist = wishlistRepository.save(wishlist);
        return wishlistMapper.toDto(savedWishlist);
    }

    @Transactional(readOnly = true)
    public WishlistDto getWishlistItemById(String email, Long id) {
        User user = getUserByEmail(email);
        Wishlist wishlist = getWishlistEntityById(id);

        validateWishlist(wishlist, user);
        return wishlistMapper.toDto(wishlist);
    }

    @Transactional(readOnly = true)
    public List<WishlistDto> getUserWislist(String email) {
        User user = getUserByEmail(email);
        List<Wishlist> wishlistItems = wishlistRepository.findByUserId(user.getId());
        return wishlistMapper.toDtoList(wishlistItems);
    }

    @Transactional(readOnly = true)
    public List<WishlistDto> getAllWishlists() {
        return wishlistMapper.toDtoList(wishlistRepository.findAll());
    }

    @Transactional
    public WishlistDto updateWishlistItem(String email, Long id, WishlistDto wishlistDto) {
        User user = getUserByEmail(email);
        Wishlist wishlist = getWishlistEntityById(id);

        validateWishlist(wishlist, user);

        if (wishlist.getProduct().getId().equals(wishlistDto.productId())) {
            throw new IllegalArgumentException("Cannot change product in existing wishlist item");
        }

        Product product = wishlist.getProduct();

        wishlist.setTotalPrice(calculateTotalPrice(product, wishlistDto.quantity()));
        wishlist.setQuantity(wishlistDto.quantity());

        Wishlist updatedWishlist = wishlistRepository.save(wishlist);
        return wishlistMapper.toDto(updatedWishlist);
    }

    @Transactional
    public void removeFromWishlist(String email, Long id) {
        User user = getUserByEmail(email);
        Wishlist wishlist = getWishlistEntityById(id);

        validateWishlist(wishlist, user);

        wishlistRepository.deleteById(id);
    }

    @Transactional
    public void clearUserWishlist(String email) {
        User user = getUserByEmail(email);
        List<Wishlist> wishlistItems = wishlistRepository.findByUserId(user.getId());
        wishlistRepository.deleteAll(wishlistItems);
    }

    @Transactional(readOnly = true)
    public int getWishlistItemsCount(String email) {
        User user = getUserByEmail(email);
        return wishlistRepository.countUserById(user.getId());
    }

    @Transactional(readOnly = true)
    public boolean isProductInWishlist(String email, Long productId) {
        User user = getUserByEmail(email);
        return wishlistRepository.existsByUserIdAndProductId(user.getId(), productId);
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
    }

    private Product getProductById(WishlistDto wishlistDto) {
        return productRepository.findById(wishlistDto.productId())
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id",  wishlistDto.productId()));
    }

    private Wishlist getWishlistEntityById(Long id) {
        return wishlistRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Wishlist", "id", id));
    }

    private double calculateTotalPrice(Product product, Integer quantity) {
        return quantity * product.getPrices()
                .stream()
                .mapToDouble(Price::getAmount)
                .findFirst()
                .orElse(0.0);
    }

    private void validateWishlist(Wishlist wishlist, User user) {
        if (!wishlist.getUser().getId().equals(user.getId())) {
            throw new SecurityException("Wishlist item does not belong to user");
        }
    }
}
