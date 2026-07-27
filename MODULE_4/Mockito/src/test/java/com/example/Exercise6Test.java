package com.example;

import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

import org.mockito.InOrder;

public class Exercise6Test {

    @Test
    public void testInteractionOrder() {
        // 1. Create a mock object
        ExternalApi mockApi = mock(ExternalApi.class);

        // 2. Call the methods in a specific order
        MyService service = new MyService(mockApi);
        service.fetchThenAct();

        // 3. Verify the interaction order
        InOrder inOrder = inOrder(mockApi);
        inOrder.verify(mockApi).getData();
        inOrder.verify(mockApi).performAction();
    }
}