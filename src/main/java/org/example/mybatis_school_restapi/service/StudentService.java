package org.example.mybatis_school_restapi.service;

import org.example.mybatis_school_restapi.model.entity.Student;
import java.util.List;

public interface StudentService {
    List<Student> getAllStudents(Integer page, Integer size);

    void deleteStudent(Integer studentId);

    Student getStudentById(Integer studentId);
}
