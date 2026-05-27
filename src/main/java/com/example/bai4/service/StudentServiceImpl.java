package com.example.bai4.service;

import com.example.bai4.entity.Student;
import com.example.bai4.exception.StudentNotFoundException;
import com.example.bai4.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
public class StudentServiceImpl implements StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentServiceImpl.class);

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student findById(Long id) {
        // Nếu không có sinh viên thì ném custom exception để ControllerAdvice xử lý.
        return studentRepository.findById(id)
                .orElseThrow(() -> {
                    StudentNotFoundException exception = new StudentNotFoundException(id);
                    logger.warn(exception.getMessage());
                    return exception;
                });
    }

    @Override
    public Student create(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student update(Long id, Student student) {
        Student existingStudent = findById(id);
        existingStudent.setStudentCode(student.getStudentCode());
        existingStudent.setFullName(student.getFullName());
        existingStudent.setMajor(student.getMajor());
        existingStudent.setGpa(student.getGpa());
        return studentRepository.save(existingStudent);
    }

    @Override
    public void delete(Long id) {
        Student existingStudent = findById(id);
        studentRepository.delete(existingStudent);
    }
}


