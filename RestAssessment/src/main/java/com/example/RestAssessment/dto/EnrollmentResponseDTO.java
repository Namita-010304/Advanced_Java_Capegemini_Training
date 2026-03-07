package com.example.RestAssessment.dto;


import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EnrollmentResponseDTO {

    private Long id;

    private String courseTitle;

    private String studentName;

    private String status;

    private int progressPercentage;

    private LocalDateTime enrollmentDate;
}