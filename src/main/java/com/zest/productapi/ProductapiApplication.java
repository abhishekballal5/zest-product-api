package com.zest.productapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The entry point of the Spring Boot application.
 * This class initializes the application context and starts the embedded server.
 * * @SpringBootApplication annotation enables:
 * 1. @Configuration: Tags the class as a source of bean definitions.
 * 2. @EnableAutoConfiguration: Automatically configures Spring based on jar dependencies.
 * 3. @ComponentScan: Scans for components, configurations, and services in the 'com.zest.productapi' package.
 */
@SpringBootApplication
public class ProductapiApplication {

    /**
     * Main method to launch the application.
     * @param args Command-line arguments passed to the application.
     */
    public static void main(String[] args) {
        SpringApplication.run(ProductapiApplication.class, args);
    }

}