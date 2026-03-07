package com.example.RestAssessment.controllers;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import com.example.RestAssessment.dto.MaterialResponseDTO;
import com.example.RestAssessment.service.CourseMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.nio.file.Paths;

import java.util.List;

@RestController
@RequestMapping("/api/materials")
public class CourseMaterialController {

    @Autowired
    private CourseMaterialService materialService;


    @PostMapping("/upload")
    public MaterialResponseDTO uploadMaterial(
            @RequestParam String title,
            @RequestParam Long courseId,
            @RequestParam MultipartFile file){

        return materialService.uploadMaterial(title, courseId, file);
    }
    // Get materials by course
    @GetMapping("/course/{courseId}")
    public List<MaterialResponseDTO> getMaterialsByCourse(
            @PathVariable Long courseId){

        return materialService.getMaterialsByCourse(courseId);
    }
    @GetMapping("/{fileName}")
    public ResponseEntity<Resource> downloadFile(@PathVariable String fileName) throws Exception {

        Path path = Paths.get("uploads").resolve(fileName);

        Resource resource = new UrlResource(path.toUri());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }

}