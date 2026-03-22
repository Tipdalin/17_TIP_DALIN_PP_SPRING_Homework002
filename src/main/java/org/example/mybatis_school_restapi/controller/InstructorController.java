package org.example.mybatis_school_restapi.controller;

import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.javassist.NotFoundException;
import org.example.mybatis_school_restapi.model.dto.request.InstructorRequest;
import org.example.mybatis_school_restapi.model.entity.Instructor;
import org.example.mybatis_school_restapi.model.dto.response.ApiResponse;
import org.example.mybatis_school_restapi.service.InstructorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/instructors")
@RequiredArgsConstructor
public class InstructorController {

    private final InstructorService  instructorService;

    //Get all Instructors
    @GetMapping
    public List<Instructor> getAllInstructors(@RequestParam Integer page, Integer size) {
        return instructorService.getAllInstructors(page, size);
    }

    //Get Instructor by ID
    @GetMapping("/{instructorId}")
    public ResponseEntity getInstructorById(@PathVariable  Integer instructorId) {
        if (instructorService.getInstructorById(instructorId) != null) {
            ApiResponse response = ApiResponse.builder()
                    .timeStamp(LocalDateTime.now())
                    .status(HttpStatus.OK)
                    .message("Get By ID " + instructorId + " Successfully")
                    .payload(instructorService.getInstructorById(instructorId))
                    .build();
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }
       return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(@RequestBody InstructorRequest instructorRequest) {

        Instructor createdInstructor = instructorService.createInstructor(instructorRequest);

        ApiResponse<Instructor> response = new ApiResponse<>(
                LocalDateTime.now(),
                "Instructor created successfully",
                HttpStatus.CREATED,
                createdInstructor
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{instructorId}")
    public ResponseEntity<?> updateInstructor(
            @PathVariable Integer instructorId,
            @RequestBody InstructorRequest instructorRequest) throws NotFoundException {

        instructorService.updateInstructor(instructorId, instructorRequest);

        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder()
                .status(HttpStatus.OK)
                .message("Update Instructor ID " + instructorId + " Successfully")
                .timeStamp(LocalDateTime.now())
                .payload(instructorService.getInstructorById(instructorId))
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{instructorId}")
    public ResponseEntity<?> deleteInstructorById(@PathVariable Integer instructorId)
            throws NotFoundException
    {
        instructorService.deleteAuthor(instructorId);

        ApiResponse<Instructor> response = new ApiResponse<>(
                LocalDateTime.now(),
                "Instructor ID " + instructorId + " Deleted Successfully",
                HttpStatus.OK,
                null
        );
        return ResponseEntity.ok(response);
    }



}
