package com.zest.productapi.dto;

/**
 * Data Transfer Object (DTO) for capturing authentication requests.
 * This class is used to map the JSON login credentials from the client 
 * during the authentication process.
 */
public class AuthRequest {
    
    private String username;
    private String password;

    // Standard Getters and Setters
    
    /**
     * Gets the username of the user attempting to log in.
     * @return the username.
     */
    public String getUsername() { return username; }
    
    /**
     * Sets the username for the authentication request.
     * @param username the username to set.
     */
    public void setUsername(String username) { this.username = username; }

    /**
     * Gets the password of the user attempting to log in.
     * @return the password.
     */
    public String getPassword() { return password; }
    
    /**
     * Sets the password for the authentication request.
     * @param password the password to set.
     */
    public void setPassword(String password) { this.password = password; }
}