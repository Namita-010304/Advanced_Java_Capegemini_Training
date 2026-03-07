package com.example.RestAssessment.controllers;

import com.example.RestAssessment.dto.EnrollmentRequestDTO;
import com.example.RestAssessment.dto.EnrollmentResponseDTO;
import com.example.RestAssessment.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    // Enroll student
    @PostMapping
    public EnrollmentResponseDTO enrollStudent(
            @RequestBody EnrollmentRequestDTO dto){

        return enrollmentService.enrollStudent(dto);
    }

    // Get enrollments by student
    @GetMapping("/student/{studentId}")
    public List<EnrollmentResponseDTO> getEnrollmentsByStudent(
            @PathVariable Long studentId){

        return enrollmentService.getEnrollmentsByStudent(studentId);
    }

    // Get enrollments by course
    @GetMapping("/course/{courseId}")
    public List<EnrollmentResponseDTO> getEnrollmentsByCourse(
            @PathVariable Long courseId){

        return enrollmentService.getEnrollmentsByCourse(courseId);
    }

}