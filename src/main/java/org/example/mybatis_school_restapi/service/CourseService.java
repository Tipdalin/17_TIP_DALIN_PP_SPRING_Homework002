package org.example.mybatis_school_restapi.service;

import org.example.mybatis_school_restapi.model.dto.request.CourseRequest;
import org.example.mybatis_school_restapi.model.entity.Course;
import org.example.mybatis_school_restapi.model.entity.Instructor;

import java.util.List;

public interface CourseService {
    List<Course> getAllCourses(Integer page, Integer size);

    Course getCourseById(Integer courseId);

    Course createCourse(CourseRequest courseRequest);

    void deleteCourse(Integer courseId);

    void updateCourse(Integer courseId, CourseRequest courseRequest);
}
