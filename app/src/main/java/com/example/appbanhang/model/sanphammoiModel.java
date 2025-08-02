package com.example.appbanhang.model;

import java.util.List;

public class sanphammoiModel {
    private boolean success;   // Trạng thái trả về (thành công hay thất bại)
    private String message;    // Thông báo (thông thường là thành công hay thất bại)
    private List<sanphammoi> result;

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

    public List<sanphammoi> getResult() {
        return result;
    }

    public void setResult(List<sanphammoi> result) {
        this.result = result;
    }
}
