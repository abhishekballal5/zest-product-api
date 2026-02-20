package com.zest.productapi.controller;

import com.zest.productapi.entity.User;
import com.zest.productapi.repository.UserRepository;
import com.zest.productapi.service.JwtService;
import com.zest.productapi.dto.AuthRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for authentication and authorization.
 * Handles user registration and JWT token generation upon successful login.
 */
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Endpoint to register a new user.
     * Encrypts the user's password before saving it to the database.
     * @param user The user details for registration.
     * @return Success message.
     */
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        // Encrypt the plain text password
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User registered successfully!";
    }

    /**
     * Endpoint to authenticate a user and generate a JWT token.
     * @param authRequest Contains username and password.
     * @return A valid JWT token if authentication is successful.
     * @throws RuntimeException if authentication fails.
     */
    @PostMapping("/login")
    public String getToken(@RequestBody AuthRequest authRequest) {
        // Authenticate the user using Spring Security's AuthenticationManager
        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
        );

        // If authenticated, generate and return a JWT token
        if (authenticate.isAuthenticated()) {
            return jwtService.generateToken(authRequest.getUsername());
        } else {
            throw new RuntimeException("Invalid access");
        }
    }
}