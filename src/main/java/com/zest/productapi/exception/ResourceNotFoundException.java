package com.zest.productapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Custom exception class triggered when a requested resource (like a Product) 
 * is not found in the database.
 * * The @ResponseStatus annotation ensures that Spring Boot returns a 
 * 404 NOT FOUND HTTP status code to the client.
 */
@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a new exception with the specified detail message.
     * @param message the error message explaining which resource was not found.
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}