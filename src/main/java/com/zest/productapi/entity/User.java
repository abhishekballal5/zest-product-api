package com.zest.productapi.entity;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/**
 * Entity class representing a User in the system.
 * It implements UserDetails to integrate with Spring Security's authentication mechanism.
 */
@Entity
@Table(name = "users")
public class User implements UserDetails { 

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    private String role; // Stores the user's role (e.g., ADMIN, USER)

    /**
     * Returns the authorities granted to the user.
     * Roles are prefixed with "ROLE_" as per Spring Security convention.
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role));
    }

    // Methods required by UserDetails interface for security checks
    
    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return true; }

    // Standard Getters and Setters
    
    public Long getId() { return id; }
    
    public void setId(Long id) { this.id = id; }
    
    public String getUsername() { return username; }
    
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    
    public void setPassword(String password) { this.password = password; }
    
    public String getRole() { return role; }
    
    public void setRole(String role) { this.role = role; }
}