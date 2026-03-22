package org.example.mybatis_school_restapi.controller;

import lombok.RequiredArgsConstructor;
import org.apache.ibatis.javassist.NotFoundException;
import org.example.mybatis_school_restapi.model.dto.request.CourseRequest;
import org.example.mybatis_school_restapi.model.dto.request.InstructorRequest;
import org.example.mybatis_school_restapi.model.dto.response.ApiResponse;
import org.example.mybatis_school_restapi.model.entity.Course;
import org.example.mybatis_school_restapi.model.entity.Instructor;
import org.example.mybatis_school_restapi.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses(@RequestParam Integer page,  Integer size) {

        List<Course> courses = courseService.getAllCourses(page, size);

        ApiResponse<List<Course>> response = new ApiResponse<>(
                LocalDateTime.now(),
                "Get All Courses Successfully",
                HttpStatus.OK,
                courses
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{courseId}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable Integer courseId) {

        if (courseId == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        Course course = courseService.getCourseById(courseId);

        if (course == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        ApiResponse<Course> response = new ApiResponse<>(
                LocalDateTime.now(),
                "Course ID " + courseId + " fetched successfully",
                HttpStatus.OK,
                course
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(@RequestBody CourseRequest courseRequest) {

        Course createdCourse = courseService.createCourse(courseRequest);

        ApiResponse<Course> response = new ApiResponse<>(
                LocalDateTime.now(),
                "Course created successfully",
                HttpStatus.CREATED,
                createdCourse
        );
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/{courseId}")
    public ResponseEntity<ApiResponse<Instructor>> deleteCourse(@PathVariable Integer courseId) {
        if (courseId == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        courseService.deleteCourse(courseId);

        ApiResponse<Instructor> response = new ApiResponse<>(
                LocalDateTime.now(),
                "Instructor ID " + courseId + " Deleted Successfully",
                HttpStatus.OK,
                null
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{courseId}")
    public ResponseEntity<?> updateInstructor(
            @PathVariable Integer courseId,
            @RequestBody CourseRequest courseRequest) throws NotFoundException {

        courseService.updateCourse(courseId, courseRequest);

        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder()
                .status(HttpStatus.OK)
                .message("Update Course ID " + courseId + " Successfully")
                .timeStamp(LocalDateTime.now())
                .payload(courseService.getCourseById(courseId).getInstructor())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
