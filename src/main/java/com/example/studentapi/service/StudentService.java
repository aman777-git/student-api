package com.example.studentapi.service;

import com.example.studentapi.model.Student;
import java.util.List;

public interface StudentService {
    Student create(Student student);
    Student getById(Integer id);
    List<Student> getAll();
    Student update(Integer id, Student student);
    void delete(Integer id);
}
