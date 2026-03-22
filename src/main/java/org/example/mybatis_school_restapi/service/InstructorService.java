package org.example.mybatis_school_restapi.service;

import org.apache.ibatis.javassist.NotFoundException;
import org.example.mybatis_school_restapi.model.dto.request.InstructorRequest;
import org.example.mybatis_school_restapi.model.entity.Instructor;

import java.util.List;

public interface InstructorService {

    List<Instructor> getAllInstructors(Integer page, Integer size);

    Instructor getInstructorById(Integer instructorId);

    Instructor createInstructor(InstructorRequest instructorRequest);

    void updateInstructor(Integer instructorId, InstructorRequest instructorRequest) throws NotFoundException;

    void deleteAuthor(Integer instructorId);
}
