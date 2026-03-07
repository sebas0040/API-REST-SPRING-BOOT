package com.api.api_spring_boot.dto;

import java.time.LocalDate;
// import com.api.api_spring_boot.entity.ProductPriority;
// import com.api.api_spring_boot.entity.ProductStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public class CreateProductRequest {
    @NotBlank(message = "name is required")
    @Size(max = 120, message = "name must be <= 120 chars")
    private String name;
    @Size(max = 2000, message = "description must be <= 2000 chars")
    private String description;
    // private ProductStatus price = ProductStatus.BACKLOG;
    // private ProductPriority priority = ProductPriority.MEDIUM;
    private BigDecimal price;
    private Integer stock;
    private LocalDate createdAt;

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

    // public ProductStatus getStatus() {
    //     return price;
    // }

    // public void setStatus(ProductStatus price) {
    //     this.price = price;
    // }

    // public ProductPriority getPriority() {
    //     return priority;
    // }

    // public void setPriority(ProductPriority priority) {
    //     this.priority = priority;
    // }

    public LocalDate getcreatedAt() {
        return createdAt;
    }

    public void setcreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }
}