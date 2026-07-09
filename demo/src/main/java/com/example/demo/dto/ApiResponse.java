package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder // Dùng Builder Pattern để khởi tạo object nhanh, sạch hơn
public class ApiResponse<T> {
    private String status;   // Ví dụ: "SUCCESS" hoặc "ERROR"
    private String message;  // Thông báo tổng quan về kết quả
    private T data;          // Dữ liệu trả về chi tiết (Object, List, hoặc Map lỗi)
}