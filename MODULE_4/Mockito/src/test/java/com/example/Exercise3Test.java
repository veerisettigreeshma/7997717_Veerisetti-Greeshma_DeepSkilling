package com.example;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class Exercise3Test {

    @Test
    public void testArgumentMatching() {
        // 1. Create a mock object
        ExternalApi mockApi = mock(ExternalApi.class);
        when(mockApi.getDataById("123")).thenReturn("Data for 123");

        // 2. Call the method with a specific argument
        MyService service = new MyService(mockApi);
        String result = service.fetchDataById("123");

        // 3. Verify the exact argument used
        verify(mockApi).getDataById("123");

        // Using an argument matcher instead of an exact value
        verify(mockApi).getDataById(anyString());

        assertEquals("Data for 123", result);
    }
}