package com.example;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class Exercise7Test {

    @Test
    public void testVoidMethodThrowsException() {
        // 1. Create a mock object
        ExternalApi mockApi = mock(ExternalApi.class);

        // 2. Stub the void method to throw an exception
        doThrow(new RuntimeException("Action failed"))
                .when(mockApi).performAction();

        // 3. Call the method and expect the exception to propagate
        MyService service = new MyService(mockApi);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.doAction()
        );

        assertEquals("Action failed", exception.getMessage());

        // 4. Verify the interaction still happened before it threw
        verify(mockApi).performAction();
    }
}