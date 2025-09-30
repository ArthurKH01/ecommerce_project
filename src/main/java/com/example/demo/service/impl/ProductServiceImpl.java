package com.example.demo.service.impl;

import com.example.demo.dto.ProductDto;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mappers.ProductMapper;
import com.example.demo.model.Product;
import com.example.demo.model.enums.Gender;
import com.example.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl {
    final ProductRepository productRepository;
    final ProductMapper productMapper;

    private static final List<String> VALID_SIZES = Arrays.asList("XS", "S", "M", "L", "XL", "XXL");

    @Transactional
    public ProductDto createProduct(ProductDto productDto) {
        validSize(productDto.size());

        Product product = productMapper.toEntity(productDto);
        return productMapper.toDto(productRepository.save(product));
    }

    @Transactional(readOnly = true)
    public ProductDto getProductById(Long id) {
        Product product = getProductEntityById(id);
        return productMapper.toDto(product);
    }

    @Transactional
    public ProductDto updateProduct(Long id, ProductDto productDto) {
        Product product = getProductEntityById(id);
        if (productDto.size() != null) {
            validSize(productDto.size());
        }
        productMapper.updateEntityFromDto(productDto, product);
        Product updatedProduct = productRepository.save(product);

        return productMapper.toDto(updatedProduct);
    }

    @Transactional(readOnly = true)
    public List<ProductDto> getProductByColor(String color) {
        return productMapper.toDtoList(productRepository.findByColor(color));
    }

    @Transactional(readOnly = true)
    public List<ProductDto> getProductBySize(String size) {
        validSize(size);
        return productMapper.toDtoList(productRepository.findBySize(size));
    }

    @Transactional(readOnly = true)
    public List<ProductDto> getProductByGender(Gender gender) {
        return productMapper.toDtoList(productRepository.findByGender(gender));
    }

    @Transactional(readOnly = true)
    public List<ProductDto> getAllProducts() {
        return productMapper.toDtoList(productRepository.findAll());
    }

    @Transactional
    public void deleteById(Long id) {
        Product product = getProductEntityById(id);
        productRepository.deleteById(id);
    }

    private Product getProductEntityById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));
    }

    private void validSize(String size) {
        if (!VALID_SIZES.contains(size)) {
            throw new IllegalArgumentException("size is not valid");
        }
    }
}
