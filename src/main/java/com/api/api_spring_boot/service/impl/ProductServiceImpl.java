package com.api.api_spring_boot.service.impl;

import com.api.api_spring_boot.entity.Product;
import com.api.api_spring_boot.repository.ProductRepository;
import com.api.api_spring_boot.service.ProductService;
import com.api.api_spring_boot.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public Product create(Product product) {
        return repository.save(product);
    }

    @Override
    public List<Product> list() {
        return repository.findAll();
    }

    @Override
    public Product getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    @Override
    public Product update(Long id, Product product) {

        Product existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setStock(product.getStock());

        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found");
        }

        repository.deleteById(id);
    }
}


// package com.api.api_spring_boot.service.impl;

// import com.api.api_spring_boot.dto.ProductResponse;
// import com.api.api_spring_boot.dto.CreateProductRequest;
// import com.api.api_spring_boot.dto.UpdateProductRequest;
// import com.api.api_spring_boot.entity.Product;
// import com.api.api_spring_boot.entity.ProductStatus;
// import com.api.api_spring_boot.exception.ResourceNotFoundException;
// import com.api.api_spring_boot.repository.ProductRepository;
// import com.api.api_spring_boot.service.ProductService;
// import org.springframework.stereotype.Service;
// import org.springframework.transaction.annotation.Transactional;
// import java.time.Instant;
// import java.util.List;

// @Service
// @Transactional
// public class ProductServiceImpl implements ProductService {
//     private final ProductRepository repository;

//     public ProductServiceImpl(ProductRepository repository) {
//         this.repository = repository;
//     }

//     @Override
//     public ProductResponse create(CreateProductRequest request) {
//         Product a = new Product();
//         a.setTitle(request.getTitle());
//         a.setDescription(request.getDescription());
//         a.setStatus(request.getStatus());
//         a.setPriority(request.getPriority());
//         a.setDueDate(request.getDueDate());
//         Product saved = repository.save(a);
//         return toResponse(saved);
//     }

//     @Override
//     @Transactional(readOnly = true)
//     public List<ProductResponse> list() {
//         return repository.findAll().stream().map(this::toResponse).toList();
//     }

//     @Override
//     @Transactional(readOnly = true)
//     public ProductResponse getById(Long id) {
//         Product a = repository.findById(id)
//                 .orElseThrow(() -> new ResourceNotFoundException("Product " + id + " not found"));
//         return toResponse(a);
//     }

//     @Override
//     public ProductResponse update(Long id, UpdateProductRequest request) {
//         Product a = repository.findById(id)
//                 .orElseThrow(() -> new ResourceNotFoundException("Product " + id + " not found"));
//         a.setTitle(request.getTitle());
//         a.setDescription(request.getDescription());
//         if (request.getStatus() != null) {
//             a.setStatus(request.getStatus());
//             if (request.getStatus() != ProductStatus.DONE) {
//                 a.setCompletedAt(null);
//             }
//         }
//         if (request.getPriority() != null) {
//             a.setPriority(request.getPriority());
//         }
//         a.setDueDate(request.getDueDate());
//         return toResponse(repository.save(a));
//     }

//     @Override
//     public void delete(Long id) {
//         if (!repository.existsById(id)) {
//             throw new ResourceNotFoundException("Product " + id + " not found");
//         }
//         repository.deleteById(id);
//     }

//     @Override
//     public ProductResponse markDone(Long id) {
//         Product a = repository.findById(id)
//                 .orElseThrow(() -> new ResourceNotFoundException("Product " + id + " not found"));
//         a.setStatus(ProductStatus.DONE);
//         a.setCompletedAt(Instant.now());
//         return toResponse(repository.save(a));
//     }

//     @Override
//     public ProductResponse changeStatus(Long id, String status) {
//         Product a = repository.findById(id)
//                 .orElseThrow(() -> new ResourceNotFoundException("Product " + id + " not found"));
//         ProductStatus newStatus;
//         try {
//             newStatus = ProductStatus.valueOf(status);
//         } catch (Exception e) {
//             throw new IllegalArgumentException("Invalid status: " + status);
//         }
//         a.setStatus(newStatus);
//         if (newStatus == ProductStatus.DONE) {
//             if (a.getCompletedAt() == null)
//                 a.setCompletedAt(Instant.now());
//         } else {
//             a.setCompletedAt(null);
//         }
//         return toResponse(repository.save(a));
//     }

//     private ProductResponse toResponse(Product a) {
//         ProductResponse r = new ProductResponse();
//         r.setId(a.getId());
//         r.setTitle(a.getTitle());
//         r.setDescription(a.getDescription());
//         r.setStatus(a.getStatus());
//         r.setPriority(a.getPriority());
//         r.setDueDate(a.getDueDate());
//         r.setCompletedAt(a.getCompletedAt());
//         r.setCreatedAt(a.getCreatedAt());
//         r.setUpdatedAt(a.getUpdatedAt());
//         return r;
//     }
// }