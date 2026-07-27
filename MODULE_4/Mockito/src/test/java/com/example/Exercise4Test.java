package com.example;

import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

public class Exercise4Test {

    @Test
    public void testVoidMethod() {
        // 1. Create a mock object
        ExternalApi mockApi = mock(ExternalApi.class);

        // 2. Stub the void method to do nothing (default behavior, shown explicitly here)
        doNothing().when(mockApi).performAction();

        // 3. Call the method under test
        MyService service = new MyService(mockApi);
        service.doAction();

        // 4. Verify the interaction happened
        verify(mockApi).performAction();
    }
}