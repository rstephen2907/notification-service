package com.example.notification_service.service;


import com.example.notification_service.dto.NotificationRequest;
import com.example.notification_service.model.User;
import com.example.notification_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private final UserRepository userRepository;

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    public NotificationService(UserRepository userRepository, KafkaTemplate<String, String> kafkaTemplate) {
        this.userRepository = userRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    // Method to send email notification
    public void sendEmailNotification(NotificationRequest request) {

        List<User> users = userRepository.findAll();

        for (User user : users) {
            String payload = String.format("To: %s | Title: %s | Message: %s",
                    user.getEmail(), request.getTitle(), request.getMessage());

            if (user.isEmailEnabled()) {
                kafkaTemplate.send("email-topic", payload);
            }

            if (user.isSmsEnabled()) {
                kafkaTemplate.send("sms-topic", payload);
            }

            if (user.isFcmEnabled()) {
                kafkaTemplate.send("fcm-topic", payload);
            }
        }
    }
}
