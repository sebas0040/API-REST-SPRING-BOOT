package com.api.api_spring_boot.service;

import com.api.api_spring_boot.entity.Product;
import java.util.List;

public interface ProductService {

    Product create(Product product);

    List<Product> list();

    Product getById(Long id);

    Product update(Long id, Product product);

    void delete(Long id);
}