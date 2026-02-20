package com.zest.productapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * Entity class representing an individual Item associated with a Product.
 * This class establishes a Many-to-One relationship with the Product entity.
 */
@Entity
@Table(name = "item")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Quantity is required")
    @Positive(message = "Quantity must be greater than zero")
    @Column(nullable = false)
    private Integer quantity;

    /**
     * Many-to-One relationship with the Product entity.
     * Uses LAZY fetching for performance optimization.
     * @JsonIgnore is used to prevent infinite recursion during JSON serialization.
     */
    @ManyToOne(fetch = FetchType.LAZY) 
    @JoinColumn(name = "product_id", nullable = false)
    @JsonIgnore 
    private Product product;

    // Default constructor
    public Item() {}

    // Standard Getters and Setters
    
    public Long getId() { return id; }
    
    public void setId(Long id) { this.id = id; }

    public Integer getQuantity() { return quantity; }
    
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Product getProduct() { return product; }
    
    public void setProduct(Product product) { this.product = product; }
}