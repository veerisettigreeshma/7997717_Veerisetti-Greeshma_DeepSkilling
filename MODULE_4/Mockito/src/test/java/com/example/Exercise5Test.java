package com.example;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class Exercise5Test {

    @Test
    public void testMultipleReturns() {
        // 1. Create a mock object for the external API
        ExternalApi mockApi = mock(ExternalApi.class);

        // 2. Stub getData() to return different values on consecutive calls
        when(mockApi.getData())
                .thenReturn("First Call Data")
                .thenReturn("Second Call Data")
                .thenReturn("Third Call Data");

        // 3. Use the mock inside the service across multiple calls
        MyService service = new MyService(mockApi);

        String firstResult = service.fetchData();
        String secondResult = service.fetchData();
        String thirdResult = service.fetchData();

        // Any calls beyond the stubbed ones keep returning the last stubbed value
        String fourthResult = service.fetchData();

        // 4. Assertions
        assertEquals("First Call Data", firstResult);
        assertEquals("Second Call Data", secondResult);
        assertEquals("Third Call Data", thirdResult);
        assertEquals("Third Call Data", fourthResult); // stays at last stub

        verify(mockApi, times(4)).getData();
    }
}