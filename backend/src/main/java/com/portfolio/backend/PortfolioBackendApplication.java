package com.portfolio.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Portfolio Backend System.
 *
 * @SpringBootApplication is a combination of three annotations:
 * - @Configuration: This class can define Spring beans
 * - @EnableAutoConfiguration: Spring Boot auto-configures based on dependencies
 * - @ComponentScan: Scans this package and sub-packages for Spring components
 */
@SpringBootApplication
public class PortfolioBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(PortfolioBackendApplication.class, args);
        System.out.println("Portfolio Backend is running on http://localhost:8080");
    }

}