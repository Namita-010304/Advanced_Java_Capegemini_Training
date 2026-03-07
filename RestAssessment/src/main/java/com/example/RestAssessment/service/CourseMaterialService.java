package com.example.RestAssessment.service;

import com.example.RestAssessment.dto.MaterialResponseDTO;
import com.example.RestAssessment.entity.Course;
import com.example.RestAssessment.entity.CourseMaterial;
import com.example.RestAssessment.repository.CourseMaterialRepository;
import com.example.RestAssessment.repository.CourseRepository;
import com.example.RestAssessment.util.FileStorageUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

    @Service
    public class CourseMaterialService {

        @Autowired
        private CourseMaterialRepository materialRepository;

        @Autowired
        private CourseRepository courseRepository;

        @Autowired
        private FileStorageUtil fileStorageUtil;

        @Autowired
        private ModelMapper modelMapper;

        public MaterialResponseDTO uploadMaterial(String title, Long courseId, MultipartFile file){

            Course course = courseRepository.findById(courseId)
                    .orElseThrow(() -> new RuntimeException("Course not found"));

            String fileName = fileStorageUtil.storeFile(file);

            CourseMaterial material = new CourseMaterial();

            material.setTitle(title);
            material.setFileName(fileName);
            material.setFileType(file.getContentType());
            material.setFileUrl("uploads/" + fileName);
            material.setUploadDate(LocalDateTime.now());
            material.setCourse(course);

            CourseMaterial saved = materialRepository.save(material);

            return modelMapper.map(saved, MaterialResponseDTO.class);
        }

        public List<MaterialResponseDTO> getMaterialsByCourse(Long courseId){

            return materialRepository.findByCourseId(courseId)
                    .stream()
                    .map(m -> modelMapper.map(m, MaterialResponseDTO.class))
                    .toList();
        }
    }