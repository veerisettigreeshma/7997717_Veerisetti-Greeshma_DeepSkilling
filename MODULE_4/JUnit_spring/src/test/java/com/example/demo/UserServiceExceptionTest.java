package com.example.demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceExceptionTest {

    @Mock
    private UserRepository userRepository;

    @Test
    public void testGetUserById_MissingUser_ReturnsNull() {
        // 1. Simulate repository finding nothing
        when(userRepository.findById(404L)).thenReturn(Optional.empty());

        UserService userService = new UserService(userRepository);

        // 2. Call the method under test
        User result = userService.getUserById(404L);

        // 3. Assert the missing-user case is handled gracefully
        assertNull(result);
    }
}