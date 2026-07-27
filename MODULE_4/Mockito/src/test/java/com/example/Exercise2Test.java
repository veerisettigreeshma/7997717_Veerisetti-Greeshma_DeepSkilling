package com.example;

import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

public class Exercise2Test {

    @Test
    public void testVerifyInteraction() {
        // 1. Create a mock object
        ExternalApi mockApi = mock(ExternalApi.class);

        // 2. Call the method under test
        MyService service = new MyService(mockApi);
        service.fetchData();

        // 3. Verify that getData() was called on the mock
        verify(mockApi).getData();
    }
}