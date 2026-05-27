package com.example.bai4.service;

import com.example.bai4.entity.Student;

import java.util.List;

public interface StudentService {

    List<Student> findAll();

    Student findById(Long id);

    Student create(Student student);

    Student update(Long id, Student student);

    void delete(Long id);
}

