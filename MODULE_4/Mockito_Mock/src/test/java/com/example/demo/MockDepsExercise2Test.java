package com.example.demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class MockDepsExercise2Test {

    @Mock
    private UserRepository userRepository;

    @Test
    public void testGetUserById_MocksRepositoryDependency() {
        User mockUser = new User(1L, "Jane Smith");
        when(userRepository.findById(1L)).thenReturn(Optional.of(mockUser));

        UserService userService = new UserService(userRepository);

        User result = userService.getUserById(1L);

        assertNotNull(result);
        assertEquals("Jane Smith", result.getName());

        verify(userRepository).findById(1L);
    }
}