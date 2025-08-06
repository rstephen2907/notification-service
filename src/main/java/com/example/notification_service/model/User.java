package com.example.notification_service.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
public class User {

    @Id
    private String id;

    private String email;
    private String phone;
    private String fcmToken;

    private boolean emailEnabled;
    private boolean smsEnabled;
    private boolean fcmEnabled;

    public User(String id, String email, String phone, String fcmToken, boolean emailEnabled, boolean smsEnabled, boolean fcmEnabled) {
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.fcmToken = fcmToken;
        this.emailEnabled = emailEnabled;
        this.smsEnabled = smsEnabled;
        this.fcmEnabled = fcmEnabled;
    }

    public User() {
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getFcmToken() {
        return fcmToken;
    }

    public boolean isEmailEnabled() {
        return emailEnabled;
    }

    public boolean isSmsEnabled() {
        return smsEnabled;
    }

    public boolean isFcmEnabled() {
        return fcmEnabled;
    }
}
