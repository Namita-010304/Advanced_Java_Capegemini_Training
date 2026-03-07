package com.example.RestAssessment.dto;


import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserResponseDTO {

    private Long id;

    private String fullName;

    private String email;

    private String role;

    private String profilePicture;

    private LocalDateTime createdAt;
}