package com.api.api_spring_boot.dto;

import java.time.Instant;
import java.time.LocalDate;
import java.math.BigDecimal;

public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stock;
    // private ProductStatus price;
    // private ProductPriority priority;
    // private LocalDate dueDate;
    // private Instant completedAt;
    private Instant createdAt;
    // private Instant updatedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getname() {
        return name;
    }

    public void setname(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    // public LocalDate getDueDate() {
    //     return dueDate;
    // }

    // public void setDueDate(LocalDate dueDate) {
    //     this.dueDate = dueDate;
    // }

    // public Instant getCompletedAt() {
    //     return completedAt;
    // }

    // public void setCompletedAt(Instant completedAt) {
    //     this.completedAt = completedAt;
    // }

    // public Instant getCreatedAt() {
    //     return createdAt;
    // }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    // public Instant getUpdatedAt() {
    //     return updatedAt;
    // }

    // public void setUpdatedAt(Instant updatedAt) {
    //     this.updatedAt = updatedAt;
    // }
}