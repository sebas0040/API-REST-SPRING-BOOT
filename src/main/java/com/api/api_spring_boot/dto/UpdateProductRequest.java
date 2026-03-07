package com.api.api_spring_boot.dto;

// import com.api.api_spring_boot.entity.ProductPriority;
// import com.api.api_spring_boot.entity.ProductStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.math.BigDecimal;

public class UpdateProductRequest {
    @NotBlank(message = "title is required")
    @Size(max = 120, message = "title must be <= 120 chars")
    private String title;
    @Size(max = 2000, message = "description must be <= 2000 chars")
    private String description;
    // private ProductStatus status;
    // private ProductPriority priority;

    private BigDecimal price;
    private Integer stock;
    // private LocalDate dueDate;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // public ProductStatus getStatus() {
    //     return status;
    // }

    // public void setStatus(ProductStatus status) {
    //     this.status = status;
    // }

    // public ProductPriority getPriority() {
    //     return priority;
    // }

    // public void setPriority(ProductPriority priority) {
    //     this.priority = priority;
    // }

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
}