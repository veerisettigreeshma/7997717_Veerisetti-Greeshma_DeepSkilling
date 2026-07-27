package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorServiceTest {

    @Test
    public void testAdd() {
        // 1. Create the service directly (no dependencies to mock)
        CalculatorService calculatorService = new CalculatorService();

        // 2. Call the method under test
        int result = calculatorService.add(3, 5);

        // 3. Assert the result
        assertEquals(8, result);
    }
}