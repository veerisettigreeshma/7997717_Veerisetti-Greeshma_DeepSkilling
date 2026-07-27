package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testFindByName() {
        // 1. Save real users into the in-memory H2 database
        userRepository.save(new User(1L, "Bob"));
        userRepository.save(new User(2L, "Bob"));
        userRepository.save(new User(3L, "Charlie"));

        // 2. Call the custom query method
        List<User> results = userRepository.findByName("Bob");

        // 3. Assert only matching users are returned
        assertEquals(2, results.size());
        assertTrue(results.stream().allMatch(u -> u.getName().equals("Bob")));
    }
}