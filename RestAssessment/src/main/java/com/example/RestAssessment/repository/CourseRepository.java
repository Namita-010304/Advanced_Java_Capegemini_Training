package com.example.RestAssessment.repository;


import com.example.RestAssessment.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CourseRepository extends JpaRepository<Course, Long> {

    Page<Course> findByInstructorId(Long instructorId, Pageable pageable);

}