package com.example.bai4.exception;

public record ErrorResponse(String error, int status) {
    // Dùng record để trả JSON lỗi gọn và dễ đọc.
}

