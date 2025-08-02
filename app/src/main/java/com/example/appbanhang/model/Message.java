package com.example.appbanhang.model;

import android.app.Notification;

public class Message {
    private String token;
    private notification notification;

    public Message(String token, notification notification) {
        this.token = token;
        this.notification = notification;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public notification getNotification() {
        return notification;
    }

    public void setNotification(notification notification) {
        this.notification = notification;
    }
}
