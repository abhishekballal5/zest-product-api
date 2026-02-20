package com.zest.productapi.controller;

import com.zest.productapi.entity.Product;
import com.zest.productapi.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * REST Controller to manage Product-related operations.
 * Provides endpoints for Creating, Reading, Updating, and Deleting (CRUD) products.
 */
@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    @Autowired
    private ProductService service;

    /**
     * Endpoint to create a new product.
     * @param product The product details provided in the request body.
     * @return The created product with 201 Created status.
     */
    @PostMapping
    public ResponseEntity<Product> saveProduct(@Valid @RequestBody Product product) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createProduct(product));
    }

    /**
     * Endpoint to retrieve all products with pagination support.
     * @param page The page number (default 0).
     * @param size The number of records per page (default 10).
     * @return A list of products.
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(service.getAllProducts(pageable));
    }

    /**
     * Endpoint to get a single product by its ID.
     * @param id The unique ID of the product.
     * @return The product details.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getProductById(id));
    }

    /**
     * Endpoint to update an existing product.
     * @param id The ID of the product to be updated.
     * @param product The updated product details.
     * @return The updated product.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @Valid @RequestBody Product product) {
        return ResponseEntity.ok(service.updateProduct(id, product));
    }

    /**
     * Endpoint to delete a product by its ID.
     * @param id The unique ID of the product.
     * @return 204 No Content status on successful deletion.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}