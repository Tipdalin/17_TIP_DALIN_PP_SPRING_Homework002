package org.example.mybatis_school_restapi.repository;

import org.apache.ibatis.annotations.*;
import org.example.mybatis_school_restapi.model.dto.request.InstructorRequest;
import org.example.mybatis_school_restapi.model.entity.Instructor;
import java.util.List;

@Mapper
public interface InstructorRepository {




    //Mapping Fields between fields and DB
    @Results( id = "InstructorMapper" , value = {
        @Result(property = "instructorId", column = "instructor_id"),
        @Result(property = "instructorName", column = "instructor_Name")
    })
        //Find All Instructors With Pagination
        @Select("""
        SELECT * FROM instructors
        LIMIT #{size}
        OFFSET (#{page} - 1 ) * #{size}
        """)
        List<Instructor> findAllInstructors(Integer page, Integer size);

    //Find Instructor by ID
    @ResultMap("InstructorMapper")
    @Select("""
            SELECT * FROM instructors
            WHERE instructor_id = #{instructorId}
    """)
    Instructor findInstructorById(Integer instructorId);

    //Create Instructor
   @ResultMap("InstructorMapper")
   @Select("""
    INSERT INTO instructors(instructor_name, email)
    VALUES (#{instructorName}, #{email})
    RETURNING * ;
    """)
    Instructor saveInstructor(InstructorRequest instructorRequest);

   //Update Instructor
   @ResultMap("InstructorMapper")
   @Update("""
    UPDATE instructors
    SET instructor_name = #{instructor.instructorName}, email = #{instructor.email}
    WHERE instructor_id = #{instructorId}
    RETURNING *;
    """)
   void updateInstructor(Integer instructorId, @Param("instructor") InstructorRequest instructorRequest);

   @ResultMap("InstructorMapper")
    @Delete("""
    DELETE FROM instructors
            WHERE instructor_id = #{instructorId}
    """)
    void deleteInstructorById(Integer instructorId);
}
