package com.example.demo.controller;

import com.example.demo.dto.ProductDto;
import com.example.demo.model.enums.Gender;
import com.example.demo.service.impl.ProductServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    final ProductServiceImpl productService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto) {
        ProductDto createdProduct = productService.createProduct(productDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
        ProductDto product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @GetMapping
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        List<ProductDto> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/color/{color}")
    public ResponseEntity<List<ProductDto>> getProductsByColor(@PathVariable String color) {
        List<ProductDto> products = productService.getProductByColor(color);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/size/{size}")
    public ResponseEntity<List<ProductDto>> getProductsBySize(@PathVariable String size) {
        List<ProductDto> products = productService.getProductBySize(size);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/gender/{gender}")
    public ResponseEntity<List<ProductDto>> getProductsByGender(@PathVariable Gender gender) {
        List<ProductDto> products = productService.getProductByGender(gender);
        return ResponseEntity.ok(products);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProduct(
            @PathVariable Long id,
            @RequestBody ProductDto productDto) {
        ProductDto updatedProduct = productService.updateProduct(id, productDto);
        return ResponseEntity.ok(updatedProduct);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}