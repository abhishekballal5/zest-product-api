package com.zest.productapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entity class representing a Product in the system.
 * It uses JPA annotations to map to the 'product' table and Hibernate annotations for auditing.
 */
@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is mandatory")
    @Size(max = 255)
    @Column(name = "name") 
    private String productName;

    @NotNull(message = "Price is required")
    private Double price;

    @NotBlank(message = "Created by field is mandatory")
    @Size(max = 100)
    private String createdBy;

    // Automatically records the timestamp when the product is created
    @CreationTimestamp 
    @Column(updatable = false, nullable = false)
    private LocalDateTime createdOn;

    private String modifiedBy;

    // Automatically records the timestamp when the product is updated
    @UpdateTimestamp 
    private LocalDateTime modifiedOn;

    // One-to-Many relationship with Item entity
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Item> items = new ArrayList<>();

    // Default constructor
    public Product() {}

    // Getters and Setters
    
    public Long getId() { return id; }
    
    public void setId(Long id) { this.id = id; }

    public String getProductName() { return productName; }
    
    public void setProductName(String productName) { this.productName = productName; }

    public Double getPrice() { return price; }
    
    public void setPrice(Double price) { this.price = price; }

    public String getCreatedBy() { return createdBy; }
    
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public LocalDateTime getCreatedOn() { return createdOn; }
    
    public void setCreatedOn(LocalDateTime createdOn) { this.createdOn = createdOn; }

    public String getModifiedBy() { return modifiedBy; }
    
    public void setModifiedBy(String modifiedBy) { this.modifiedBy = modifiedBy; }

    public LocalDateTime getModifiedOn() { return modifiedOn; }
    
    public void setModifiedOn(LocalDateTime modifiedOn) { this.modifiedOn = modifiedOn; }

    public List<Item> getItems() { return items; }

    /**
     * Helper method to sync the bidirectional relationship with Items.
     */
    public void setItems(List<Item> items) {
        this.items = items;
        if (items != null) {
            for (Item item : items) {
                item.setProduct(this);
            }
        }
    }
}