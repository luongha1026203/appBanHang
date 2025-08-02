package com.example.appbanhang.model;

import java.util.List;

public class loaispModel {
    private boolean success;   // Trạng thái trả về (thành công hay thất bại)
    private String message;    // Thông báo (thông thường là thành công hay thất bại)
    private List<Loaisp> result;  // Danh sách sản phẩm

    // Getter và Setter cho success
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    // Getter và Setter cho message
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    // Getter và Setter cho result (danh sách các sản phẩm)
    public List<Loaisp> getResult() {
        return result;
    }

    public void setResult(List<Loaisp> result) {
        this.result = result;
    }
}
