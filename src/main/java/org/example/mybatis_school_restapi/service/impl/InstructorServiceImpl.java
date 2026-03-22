package org.example.mybatis_school_restapi.service.impl;

import lombok.RequiredArgsConstructor;
import org.apache.ibatis.javassist.NotFoundException;
import org.example.mybatis_school_restapi.model.dto.request.InstructorRequest;
import org.example.mybatis_school_restapi.model.entity.Instructor;
import org.example.mybatis_school_restapi.repository.InstructorRepository;
import org.example.mybatis_school_restapi.service.InstructorService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InstructorServiceImpl implements InstructorService {
    public final InstructorRepository instructorRepository;

    @Override
    public List<Instructor> getAllInstructors(Integer page, Integer size) {

        return instructorRepository.findAllInstructors(page, size);
    }

    @Override
    public Instructor getInstructorById(Integer instructorId) {
        return instructorRepository.findInstructorById(instructorId);
    }

    @Override
    public Instructor createInstructor(InstructorRequest instructorRequest) {
        return instructorRepository.saveInstructor(instructorRequest);
    }

    @Override
    public void updateInstructor(Integer instructorId, InstructorRequest instructorRequest){

        if(instructorRepository.findInstructorById(instructorId) == null) {
            try {
                throw new NotFoundException("Instructor does not exist");
            } catch (NotFoundException e) {
                throw new RuntimeException(e);
            }
        }
         instructorRepository.updateInstructor(instructorId, instructorRequest);
    }

    @Override
    public void deleteAuthor(Integer instructorId) {
        if(instructorRepository.findInstructorById(instructorId) == null) {

        }
        instructorRepository.deleteInstructorById(instructorId);

    }

}
