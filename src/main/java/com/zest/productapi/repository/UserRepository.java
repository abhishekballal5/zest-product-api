package com.zest.productapi.repository;

import com.zest.productapi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Repository interface for User entity.
 * It provides standard CRUD operations and custom query methods for the 'users' table.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    /**
     * Finds a user by their username.
     * Used primarily for authentication purposes during login.
     * @param username The username of the user.
     * @return An Optional containing the User if found, or empty if not.
     */
    Optional<User> findByUsername(String username);
}