package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UserIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testGetUser_FullFlow() {
        // 1. Save a real user into the in-memory H2 database
        User savedUser = userRepository.save(new User(1L, "Jane Doe"));

        // 2. Hit the real running endpoint over HTTP
        ResponseEntity<User> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/users/" + savedUser.getId(),
                User.class
        );

        // 3. Assert the full round trip worked
        assertEquals(200, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals("Jane Doe", response.getBody().getName());
    }
}