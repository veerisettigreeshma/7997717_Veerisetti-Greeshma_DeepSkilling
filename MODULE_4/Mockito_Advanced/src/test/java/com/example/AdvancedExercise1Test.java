package com.example;

import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdvancedExercise1Test {

    @Test
    public void testServiceWithMockRepository() {
        // 1. Create a mock repository
        Repository mockRepository = mock(Repository.class);

        // 2. Stub the repository method
        when(mockRepository.getData()).thenReturn("Mock Data");

        // 3. Verify the service logic using the mocked repository
        Service service = new Service(mockRepository);
        String result = service.processData();

        assertEquals("Processed Mock Data", result);
    }
}