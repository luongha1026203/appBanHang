package com.example.appbanhang.model;

import java.util.List;

public class KhuyenMaiModel {
    private boolean success;   // Trạng thái trả về (thành công hay thất bại)
    private String message;    // Thông báo (thông thường là thành công hay thất bại)
    private List<khuyenmai> result;

    public KhuyenMaiModel() {
    }
    public KhuyenMaiModel(boolean success, String message, List<khuyenmai> result) {
        this.success = success;
        this.message = message;
        this.result = result;
    }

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

    public List<khuyenmai> getResult() {
        return result;
    }

    public void setResult(List<khuyenmai> result) {
        this.result = result;
    }
}
