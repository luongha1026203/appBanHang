package com.example.appbanhang.model;

import java.util.List;

public class donhangmodel {
    private boolean success;   // Trạng thái trả về (thành công hay thất bại)
    private String message;    // Thông báo (thông thường là thành công hay thất bại)
    private List<donhang> result;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<donhang> getResult() {
        return result;
    }

    public void setResult(List<donhang> result) {
        this.result = result;
    }
}
