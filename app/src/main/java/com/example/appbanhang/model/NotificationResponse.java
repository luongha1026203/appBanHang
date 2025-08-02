package com.example.appbanhang.model;

import com.google.gson.annotations.SerializedName;

public class NotificationResponse {
    @SerializedName("name")
    private String name;

    public NotificationResponse() {}

    public NotificationResponse(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
