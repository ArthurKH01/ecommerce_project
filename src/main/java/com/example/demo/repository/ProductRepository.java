package com.example.demo.repository;

import com.example.demo.model.Product;
import com.example.demo.model.enums.Gender;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findByGender(Gender gender);

    List<Product> findByProductNameContainsIgnoreCase(String productName);

    List<Product> findByColorContainingIgnoreCase(String color);

    List<Product> findBySizeContainingIgnoreCase(String size);

    List<Product> findByColor(String color);

    List<Product> findBySize(String size);
}
