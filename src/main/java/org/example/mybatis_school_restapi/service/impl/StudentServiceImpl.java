package org.example.mybatis_school_restapi.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.mybatis_school_restapi.model.entity.Student;
import org.example.mybatis_school_restapi.repository.StudentRepository;
import org.example.mybatis_school_restapi.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    public final StudentRepository studentRepository;

    @Override
    public List<Student> getAllStudents(Integer page, Integer size) {
        return studentRepository.findAllStudents(page, size);
    }

    @Override
    public void deleteStudent(Integer studentId) {
        if(studentRepository.findStudentById(studentId) == null) {

        }
        studentRepository.deleteStudent(studentId);
    }

    @Override
    public Student getStudentById(Integer studentId) {
        return studentRepository.findStudentById(studentId);
    }
}
