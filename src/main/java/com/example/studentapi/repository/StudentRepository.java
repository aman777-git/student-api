package com.example.studentapi.repository;

import com.example.studentapi.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentRepository {
    Student save(Student student);
    Optional<Student> findById(Integer id);
    List<Student> findAll();
    int update(Student student);
    int deleteById(Integer id);
    boolean existsById(Integer id);
}
