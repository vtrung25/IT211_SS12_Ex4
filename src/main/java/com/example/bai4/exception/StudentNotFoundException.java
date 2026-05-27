package com.example.bai4.exception;

public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException(Long id) {
        super("Không tìm thấy sinh viên có id = " + id);
    }
}

