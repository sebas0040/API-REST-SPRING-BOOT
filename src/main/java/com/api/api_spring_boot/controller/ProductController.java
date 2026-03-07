package com.api.api_spring_boot.controller;

import com.api.api_spring_boot.entity.Product;
import com.api.api_spring_boot.service.ProductService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.create(product);
    }

    @GetMapping
    public List<Product> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product product) {
        return service.update(id, product);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
    // @PatchMapping("/{id}/done")
    // public ProductResponse markDone(@PathVariable Long id) {
    //     return service.markDone(id);
    // }

    // @PatchMapping("/{id}/status")
    // public ProductResponse changeStatus(@PathVariable Long id, @RequestParam String value) {
    //     return service.changeStatus(id, value);
    // }
