package com.example;

import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdvancedExercise2Test {

    @Test
    public void testServiceWithMockRestClient() {
        // 1. Create a mock REST client
        RestClient mockRestClient = mock(RestClient.class);

        // 2. Stub the REST client method
        when(mockRestClient.getResponse()).thenReturn("Mock Response");

        // 3. Verify the service logic using the mocked REST client
        ApiService apiService = new ApiService(mockRestClient);
        String result = apiService.fetchData();

        assertEquals("Fetched Mock Response", result);
    }
}