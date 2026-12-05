package com.example.financetracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Personal Finance Tracker application.
 * 
 * @SpringBootApplication is a convenience annotation that combines:
 * 1. @Configuration: Tags the class as a source of bean definitions.
 * 2. @EnableAutoConfiguration: Tells Spring Boot to automatically configure Spring based on dependencies in classpath.
 * 3. @ComponentScan: Tells Spring to look for other components, configurations, and services in the 'com.example.financetracker' package.
 */
@SpringBootApplication
public class FinanceTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinanceTrackerApplication.class, args);
    }
}
