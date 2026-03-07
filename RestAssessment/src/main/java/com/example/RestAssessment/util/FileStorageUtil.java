package com.example.RestAssessment.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Component
public class FileStorageUtil {

    @Value("${file.upload-dir}")
    private String uploadDir;

    public String storeFile(MultipartFile file){

        try {

            String fileName = file.getOriginalFilename();

            Path filePath = Paths.get(uploadDir + "/" + fileName);

            Files.createDirectories(filePath.getParent());

//            Files.copy(file.getInputStream(), filePath);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            return fileName;

        } catch (IOException e) {

            throw new RuntimeException("File upload failed");

        }

    }
}