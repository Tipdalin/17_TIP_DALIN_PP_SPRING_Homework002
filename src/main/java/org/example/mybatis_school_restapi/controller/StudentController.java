package org.example.mybatis_school_restapi.controller;

import lombok.RequiredArgsConstructor;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.javassist.NotFoundException;
import org.example.mybatis_school_restapi.model.dto.response.ApiResponse;
import org.example.mybatis_school_restapi.model.entity.Course;
import org.example.mybatis_school_restapi.model.entity.Instructor;
import org.example.mybatis_school_restapi.model.entity.Student;
import org.example.mybatis_school_restapi.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/students")
public class StudentController {

    public final StudentService studentService;


    @GetMapping
    public List<Student> findAllStudents(Integer page, Integer size) {
        return studentService.getAllStudents(page, size);
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<?> findStudentById(@PathVariable("studentId") Integer studentId) {
        if (studentId == null) {

            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        Student student = studentService.getStudentById(studentId);

        if (student == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        ApiResponse<Student> response = new ApiResponse<>(
                LocalDateTime.now(),
                "Student ID " + studentId + " fetched successfully",
                HttpStatus.OK,
                student

        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<?> deleteStudentById(@PathVariable Integer studentId)
            throws NotFoundException
    {
        studentService.deleteStudent(studentId);

        ApiResponse<Student> response = new ApiResponse<>(
                LocalDateTime.now(),
                "Student ID " + studentId + " Deleted Successfully",
                HttpStatus.OK,
                null
        );
        return ResponseEntity.ok(response);
    }
}
