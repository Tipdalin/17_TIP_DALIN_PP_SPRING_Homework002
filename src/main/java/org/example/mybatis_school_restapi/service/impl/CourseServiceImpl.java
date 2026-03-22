package org.example.mybatis_school_restapi.service.impl;

import lombok.RequiredArgsConstructor;
import org.apache.ibatis.javassist.NotFoundException;
import org.example.mybatis_school_restapi.model.dto.request.CourseRequest;
import org.example.mybatis_school_restapi.model.entity.Course;
import org.example.mybatis_school_restapi.model.entity.Instructor;
import org.example.mybatis_school_restapi.repository.CourseRepository;
import org.example.mybatis_school_restapi.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final  CourseRepository courseRepository;

    @Override
    public List<Course> getAllCourses(Integer page, Integer size ) {
        return courseRepository.findAllCourses(page,size);
    }

    @Override
    public Course getCourseById(Integer courseId) {
        return courseRepository.findCourseById(courseId);
    }

    @Override
    public Course createCourse(CourseRequest courseRequest) {
        return courseRepository.saveCourse(courseRequest);
    }

    @Override
    public void deleteCourse(Integer courseId) {
        if(courseRepository.findCourseById(courseId) == null) {

        }
        courseRepository.deleteCourse(courseId);
    }

    @Override
    public void updateCourse(Integer courseId, CourseRequest courseRequest) {
        if(courseRepository.findCourseById(courseId) == null) {
            try {
                throw new NotFoundException("Course does not exist");
            } catch (NotFoundException e) {
                throw new RuntimeException(e);
            }
        }
        courseRepository.updateCourseById(courseId, courseRequest);
    }
}
