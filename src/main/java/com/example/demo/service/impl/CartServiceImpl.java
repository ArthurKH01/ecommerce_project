package com.example.demo.service.impl;

import com.example.demo.dto.CartDto;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mappers.CartMapper;
import com.example.demo.model.Cart;
import com.example.demo.model.Price;
import com.example.demo.model.Product;
import com.example.demo.model.User;
import com.example.demo.repository.CartRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl {
    final UserRepository userRepository;
    final ProductRepository productRepository;
    final CartRepository cartRepository;
    final CartMapper cartMapper;

    @Transactional
    public CartDto createCart(String email, CartDto cartDto) {
        User user = getUserByEmail(email);
        Product product = getProductById(cartDto);

        Cart cart = cartMapper.toEntity(cartDto);
        cart.setUser(user);
        cart.setProduct(product);

        calculatePrices(cart, product, cartDto.quantity());

        return cartMapper.toDto(cartRepository.save(cart));
    }

    @Transactional(readOnly = true)
    public CartDto getCartItem(Long id) {
        Cart cart = getCartEntityById(id);
        return cartMapper.toDto(cart);
    }

    @Transactional(readOnly = true)
    public List<CartDto> getCartByUserEmail(String email) {
        User user = getUserByEmail(email);
        List<Cart> carts = cartRepository.findByUserId(user.getId());
        return cartMapper.toDtoList(carts);
    }

    @Transactional(readOnly = true)
    public double getUserCartTotal(String email){
        User user = getUserByEmail(email);
        return grantTotal(user.getId());
    }
    @Transactional
    public CartDto updateCart(String email, CartDto cartDto) {
        User user = getUserByEmail(email);
        Product product = getProductById(cartDto);
        Cart foundedCart = getCartEntityById(cartDto.id());

        if (!foundedCart.getUser().getId().equals(user.getId())) {
            throw new SecurityException("Cart item does not belong to user");
        }

        cartMapper.updateEntityFromDto(cartDto, foundedCart);
        foundedCart.setUser(user);
        foundedCart.setProduct(product);

        calculatePrices(foundedCart, product, cartDto.quantity());
        return cartMapper.toDto(cartRepository.save(foundedCart));
    }

    @Transactional
    public void deleteCartItem(Long id) {
        Cart foundedCart = getCartEntityById(id);
        cartRepository.deleteById(id);
    }

    @Transactional
    public void clearUserCart(String email) {
        User user = getUserByEmail(email);
        List<Cart> carts = cartRepository.findByUserId(user.getId());
        cartRepository.deleteAll(carts);
    }

    private double subTotal(Long userId) {
        List<Cart> carts = cartRepository.findByUserId(userId);
        return carts.stream()
                .mapToDouble(Cart::getTotalPrice)
                .sum();
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
    }

    private Product getProductById(CartDto cartDto) {
        return productRepository.findById(cartDto.productId())
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", cartDto.productId()));
    }

    private Cart getCartEntityById(Long id) {
        return cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart", "id", id));
    }

    private void calculatePrices(Cart cart, Product product, Integer quantity) {
        double addedTimePrice = product.getPrices().stream()
                .mapToDouble(Price::getAmount)
                .findFirst()
                .orElse(0.0);
        double total = quantity * addedTimePrice;
        cart.setAddedTimePrice(addedTimePrice);
        cart.setTotalPrice(total);
    }

    private double grantTotal(Long userId) {
        List<Cart> carts = cartRepository.findByUserId(userId);
        double total = subTotal(userId);
        double totalShipping = carts.stream()
                .mapToDouble(Cart::getShipping)
                .sum();
        return total + totalShipping;
    }
}
