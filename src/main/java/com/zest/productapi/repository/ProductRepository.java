package com.zest.productapi.repository;

import com.zest.productapi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Product entity.
 * It extends JpaRepository to provide standard methods for 
 * CRUD operations and pagination on the 'products' table.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Standard CRUD methods like save(), findById(), and delete() 
    // are automatically provided by Spring Data JPA.
}