package org.example.mybatis_school_restapi.repository;

import org.apache.ibatis.annotations.*;
import org.example.mybatis_school_restapi.model.entity.Student;

import java.util.List;

@Mapper
public interface StudentRepository {

    @Results(id = "StudentMapper", value = {
            @Result(property = "studentId", column = "student_id", id = true),
            @Result(property = "studentName", column = "student_name"),
            @Result(property = "phoneNumber", column = "phone_number"),
            @Result(property = "courses", column = "student_id",
                    many = @Many(select = "org.example.mybatis_school_restapi.repository.CourseRepository.findCourseById")
            )
    })
    @Select("""
    SELECT * FROM students
    LIMIT #{size}
    OFFSET (#{page} - 1 ) * #{size}
    """)
    List<Student> findAllStudents(Integer page, Integer size);

    @ResultMap("StudentMapper")
    @Delete("""
    DELETE FROM student
                WHERE student_id = #{studentId}
    """)
    void deleteStudent(Integer studentId);

    @ResultMap("StudentMapper")
    @Select("""
            SELECT *
            FROM students
            WHERE student_id = #{studentId}
    """)
    Student findStudentById(Integer studentId);
}
