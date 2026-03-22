package org.example.mybatis_school_restapi.repository;

import org.apache.ibatis.annotations.*;
import org.example.mybatis_school_restapi.model.dto.request.CourseRequest;
import org.example.mybatis_school_restapi.model.entity.Course;
import org.example.mybatis_school_restapi.model.entity.Instructor;

import java.util.List;

@Mapper
public interface CourseRepository {

    @Results( id = "CourseMapper" , value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "courseName", column = "course_name"),
            @Result(property = "instructor", column = "instructor_id",
                    one = @One (select = "org.example.mybatis_school_restapi.repository.InstructorRepository.findInstructorById")
            )
    })
    @Select("""
        SELECT * FROM courses
        LIMIT #{size}
        OFFSET (#{page} - 1 ) * #{size}
        """)
    List<Course> findAllCourses(Integer page, Integer size);

    @ResultMap("CourseMapper")
    @Select("""
            SELECT course_id, course_name, description, instructor_id
            FROM courses
            WHERE course_id = #{courseId}
    """)
    Course findCourseById(Integer courseId);

    @ResultMap("CourseMapper")
    @Select("""
    INSERT INTO courses(course_name, description, instructor_id)
    VALUES (#{courseName}, #{description}, #{instructorId})
    RETURNING *;
    """)
    Course saveCourse(CourseRequest courseRequest);

    @ResultMap("CourseMapper")
    @Delete("""
    DELETE FROM courses
            WHERE course_id = #{courseId}
    """)
    void deleteCourse(Integer courseId);

    @ResultMap("CourseMapper")
    @Update("""
    UPDATE courses
    SET course_name = #{course.courseName}, 
        description = #{course.description} , 
        instruction_id = #{course.instructorId}
    WHERE course_id = #{courseId}
    """)
    void updateCourseById(@Param("courseId") Integer courseId, @Param("course") CourseRequest courseRequest);
}
