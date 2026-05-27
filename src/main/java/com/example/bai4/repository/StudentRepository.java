package com.example.bai4.repository;

import com.example.bai4.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // JpaRepository đã có sẵn CRUD cơ bản, không cần viết thêm.
}


