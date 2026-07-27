package com.example.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ParameterizedLoggingExample {

    private static final Logger logger = LoggerFactory.getLogger(ParameterizedLoggingExample.class);

    public static void main(String[] args) {
        String username = "Alice";
        int loginAttempts = 3;

        // Single parameter
        logger.info("User {} logged in successfully", username);

        // Multiple parameters
        logger.warn("User {} has failed login {} times", username, loginAttempts);

        // Exception logging with a parameter
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            logger.error("Error processing request for user {}", username, e);
        }
    }
}