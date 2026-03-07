package com.api.api_spring_boot.service;

import com.api.api_spring_boot.dto.ProductResponse;
import com.api.api_spring_boot.dto.CreateProductRequest;
import com.api.api_spring_boot.dto.UpdateProductRequest;
import java.util.List;

public interface ProductService {
    ProductResponse create(CreateProductRequest request);

    List<ProductResponse> list();

    ProductResponse getById(Long id);

    ProductResponse update(Long id, UpdateProductRequest request);

    void delete(Long id);

    ProductResponse markDone(Long id);

    ProductResponse changeStatus(Long id, String status);
}