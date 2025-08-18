package com.example.fooddelivery.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileStorageService {


	    @Value("${file.upload-dir}")
	    private String uploadDir;

	    public String save(MultipartFile file) {
	        if (file == null || file.isEmpty()) return null;

	        try {
	            String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
	            Path uploadPath = Paths.get(uploadDir);

	            if (!Files.exists(uploadPath)) {
	                Files.createDirectories(uploadPath);
	            }

	            Path filePath = uploadPath.resolve(filename);
	            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

	            return "/images/" + filename;
	        } catch (IOException e) {
	            throw new RuntimeException("Failed to save file", e);
	        }
	    }
	}
