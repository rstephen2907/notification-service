package com.example.notification_service;

import com.example.notification_service.model.User;
import com.example.notification_service.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class MongoConnectionTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testMongoConnection() {
        User user = new User(
                "test-id",
                "test@example.com",
                "+911234567890",
                "fcm_token_123",
                true,
                true,
                true
        );

        userRepository.save(user);

        Optional<User> fetched = userRepository.findById("test-id");
        assertTrue(fetched.isPresent());
        System.out.println("Fetched User: " + fetched.get());
    }
}
