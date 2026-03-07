package com.example.RestAssessment.controllers;

import com.example.RestAssessment.dto.CourseRequestDTO;
import com.example.RestAssessment.dto.CourseResponseDTO;
import com.example.RestAssessment.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/courses")
    public class CourseController {

    @Autowired
    private CourseService courseService;


    // Add Course
    @PostMapping("/instructor/{instructorId}")
    public CourseResponseDTO addCourse(
            @PathVariable Long instructorId,
            @RequestBody CourseRequestDTO dto){

        return courseService.createCourse(instructorId, dto);
    }

    // Update Course
    @PutMapping("/{courseId}")
    public CourseResponseDTO updateCourseById(
            @PathVariable Long courseId,
            @RequestBody CourseRequestDTO dto){

        return courseService.updateCourse(courseId, dto);
    }

    // Delete Course
    @DeleteMapping("/{courseId}")
    public void deleteCourseById(@PathVariable Long courseId){
        courseService.deleteCourse(courseId);
    }

    // Get All Courses (Pagination supported)
    @Operation(summary = "Get all courses with pagination")
    @GetMapping
    public Page<CourseResponseDTO> getAllCourses(Pageable pageable){
        return courseService.getAllCourses(pageable);
    }


    // Get Course By ID
    @GetMapping("/{courseId}")
    public CourseResponseDTO getCourseById(@PathVariable Long courseId){
        return courseService.getCourseById(courseId);
    }

}
