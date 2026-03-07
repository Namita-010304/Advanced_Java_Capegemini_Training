package com.example.RestAssessment.service;


import com.example.RestAssessment.dto.EnrollmentRequestDTO;
import com.example.RestAssessment.dto.EnrollmentResponseDTO;
import com.example.RestAssessment.entity.Course;
import com.example.RestAssessment.entity.Enrollment;
import com.example.RestAssessment.entity.EnrollmentStatus;
import com.example.RestAssessment.entity.User;
import com.example.RestAssessment.repository.CourseRepository;
import com.example.RestAssessment.repository.EnrollmentRepository;
import com.example.RestAssessment.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private ModelMapper modelMapper;

    public EnrollmentResponseDTO enrollStudent(EnrollmentRequestDTO dto){

        User student = userRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Enrollment enrollment = new Enrollment();

        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setStatus(EnrollmentStatus.ACTIVE);
        enrollment.setEnrollmentDate(LocalDateTime.now());
        enrollment.setProgressPercentage(0);

        Enrollment saved = enrollmentRepository.save(enrollment);

        return modelMapper.map(saved, EnrollmentResponseDTO.class);
    }

    public List<EnrollmentResponseDTO> getEnrollmentsByStudent(Long studentId){

        return enrollmentRepository.findByStudentId(studentId)
                .stream()
                .map(e -> modelMapper.map(e, EnrollmentResponseDTO.class))
                .toList();
    }

    public List<EnrollmentResponseDTO> getEnrollmentsByCourse(Long courseId){

        return enrollmentRepository.findByCourseId(courseId)
                .stream()
                .map(e -> modelMapper.map(e, EnrollmentResponseDTO.class))
                .toList();
    }
}