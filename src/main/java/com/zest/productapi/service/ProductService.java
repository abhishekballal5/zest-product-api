package com.zest.productapi.service;

import com.zest.productapi.entity.Product;
import com.zest.productapi.exception.ResourceNotFoundException;
import com.zest.productapi.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service class to handle business logic for Product operations.
 */
@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    /**
     * Creates a new product and sets the creation timestamp.
     * @param product The product entity to be saved.
     * @return The saved product entity.
     */
    public Product createProduct(Product product) {
        product.setCreatedOn(LocalDateTime.now());
        return repository.save(product);
    }

    /**
     * Retrieves a paginated list of all products.
     * @param pageable Pagination and sorting information.
     * @return List of products.
     */
    public List<Product> getAllProducts(Pageable pageable) {
        return repository.findAll(pageable).getContent();
    }

    /**
     * Finds a single product by its unique ID.
     * @param id The ID of the product.
     * @return The found product.
     * @throws ResourceNotFoundException if the product ID does not exist.
     */
    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    /**
     * Updates an existing product's details and sets the modification timestamp.
     * @param id The ID of the product to update.
     * @param details The new product details.
     * @return The updated product entity.
     */
    public Product updateProduct(Long id, Product details) {
        Product existing = getProductById(id);
        
        existing.setProductName(details.getProductName());
        existing.setPrice(details.getPrice());
        existing.setModifiedBy(details.getModifiedBy());
        existing.setModifiedOn(LocalDateTime.now());
        
        return repository.save(existing);
    }

    /**
     * Deletes a product from the database by its ID.
     * @param id The ID of the product to be deleted.
     */
    public void deleteProduct(Long id) {
        Product existing = getProductById(id);
        repository.delete(existing);
    }
}