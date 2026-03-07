package com.api.api_spring_boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.api.api_spring_boot.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
